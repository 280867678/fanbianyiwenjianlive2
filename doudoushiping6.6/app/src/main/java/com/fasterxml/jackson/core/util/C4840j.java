package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.AbstractC4826l;
import com.fasterxml.jackson.core.Version;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.regex.Pattern;

/* renamed from: com.fasterxml.jackson.core.util.j */
/* loaded from: classes3.dex */
public class C4840j {

    /* renamed from: a */
    private static final Pattern f14494a = Pattern.compile("[-_./;:]");

    protected C4840j() {
    }

    @Deprecated
    /* renamed from: a */
    public Version m53889a() {
        return Version.unknownVersion();
    }

    /* renamed from: a */
    public static Version m53887a(Class<?> cls) {
        Version b = m53882b(cls);
        return b == null ? Version.unknownVersion() : b;
    }

    /* renamed from: b */
    public static Version m53882b(Class<?> cls) {
        Version version;
        Object obj;
        try {
            try {
                version = ((AbstractC4826l) Class.forName(cls.getPackage().getName() + ".PackageVersion", true, cls.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0])).version();
            } catch (Exception unused) {
                throw new IllegalArgumentException("Failed to get Versioned out of " + obj);
            }
        } catch (Exception unused2) {
            version = null;
        }
        return version == null ? Version.unknownVersion() : version;
    }

    @Deprecated
    /* renamed from: a */
    public static Version m53886a(ClassLoader classLoader, String str, String str2) {
        InputStream resourceAsStream = classLoader.getResourceAsStream("META-INF/maven/" + str.replaceAll("\\.", "/") + "/" + str2 + "/pom.properties");
        if (resourceAsStream != null) {
            try {
                Properties properties = new Properties();
                properties.load(resourceAsStream);
                return m53884a(properties.getProperty("version"), properties.getProperty("groupId"), properties.getProperty("artifactId"));
            } catch (IOException unused) {
            } finally {
                m53888a(resourceAsStream);
            }
        }
        return Version.unknownVersion();
    }

    /* renamed from: a */
    public static Version m53884a(String str, String str2, String str3) {
        if (str != null) {
            String trim = str.trim();
            if (trim.length() > 0) {
                String[] split = f14494a.split(trim);
                return new Version(m53885a(split[0]), split.length > 1 ? m53885a(split[1]) : 0, split.length > 2 ? m53885a(split[2]) : 0, split.length > 3 ? split[3] : null, str2, str3);
            }
        }
        return Version.unknownVersion();
    }

    /* renamed from: a */
    protected static int m53885a(String str) {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt > '9' || charAt < '0') {
                break;
            }
            i = (i * 10) + (charAt - '0');
        }
        return i;
    }

    /* renamed from: a */
    private static final void m53888a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: b */
    public static final void m53883b() {
        throw new RuntimeException("Internal error: this code path should never get executed");
    }
}
