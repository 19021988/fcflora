package flora;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {
	
	private static final Properties PROPS = new Properties();
	private static final String CONFIG_FILE = "config.properties";
	
	static {
		try (InputStream in = Config.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
			if (in == null) {
				throw new IllegalStateException("Missing " + CONFIG_FILE + " on classpath");
			}
			PROPS.load(in);
		} catch (IOException e) {
			throw new RuntimeException("Failed to load " + CONFIG_FILE, e);
		}
	}
	
	private Config() {}
	
	/** Read a property with env-var override: CONFIG_X_Y overrides config.x.y */
	public static String get(String key) {
		String envKey = key.toUpperCase().replace('.', '_');
		String envVal = System.getenv(envKey);
		if (envVal != null && !envVal.isBlank()) {
			return envVal;
		}
		String value = PROPS.getProperty(key);
		if (value == null) {
			throw new IllegalStateException("Missing config key: " + key);
		}
		return value.trim();
	}
	
	public static String get(String key, String defaultValue) {
		String envKey = key.toUpperCase().replace('.', '_');
		String envVal = System.getenv(envKey);
		if (envVal != null && !envVal.isBlank()) return envVal;
		return PROPS.getProperty(key, defaultValue).trim();
	}
	
	public static boolean getBoolean(String key, boolean defaultValue) {
		return Boolean.parseBoolean(get(key, String.valueOf(defaultValue)));
	}
	
	/** Resolve URL for the active environment */
	public static String baseUrl() {
		String env = get("env", "prod");
		return get(env + ".url", get("base.url"));
	}
}
