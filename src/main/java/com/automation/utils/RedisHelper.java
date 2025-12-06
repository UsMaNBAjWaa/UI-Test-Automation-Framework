package com.automation.utils;

import com.automation.config.ConfigManager;
import redis.clients.jedis.Jedis;

public class RedisHelper {
    
    // Save with specific key
    public static void save(String key, String value) {
        String host = ConfigManager.get("redis.host");
        int port = Integer.parseInt(ConfigManager.get("redis.port"));
        
        try (Jedis jedis = new Jedis(host, port)) {
            jedis.set(key, value);
            jedis.expire(key, 3600); // Expire in 1 hour
            System.out.println("✅ Saved to Redis: " + key + "=" + value);
        } catch (Exception e) {
            // For demo if Redis isn't running
            System.out.println("📝 (Demo) Would save to Redis: " + key + "=" + value);
        }
    }
    
    // Get with specific key
    public static String get(String key) {
        String host = ConfigManager.get("redis.host");
        int port = Integer.parseInt(ConfigManager.get("redis.port"));
        
        try (Jedis jedis = new Jedis(host, port)) {
            String value = jedis.get(key);
            System.out.println("✅ Retrieved from Redis: " + key + "=" + value);
            return value;
        } catch (Exception e) {
            // For demo, return mock data
            System.out.println("📝 (Demo) Would get from Redis key: " + key);
            return "demo_value_for_" + key;
        }
    }
    
    // Original methods (for backward compatibility)
    public static void saveToken(String token) {
        save("auth_token", token);
    }
    
    public static String getToken() {
        return get("auth_token");
    }
}