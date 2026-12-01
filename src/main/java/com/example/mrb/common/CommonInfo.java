package com.example.mrb.common;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Exposes the version of mrb-common that is actually on the classpath. */
public final class CommonInfo {
    private CommonInfo() {}

    public static String version() {
        try (InputStream in = CommonInfo.class.getResourceAsStream("version.properties")) {
            Properties p = new Properties();
            if (in != null) p.load(in);
            return p.getProperty("version", "unknown");
        } catch (IOException e) {
            return "unknown";
        }
    }
}
