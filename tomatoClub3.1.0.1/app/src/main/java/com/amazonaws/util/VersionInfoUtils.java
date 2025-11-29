package com.amazonaws.util;

import cn.jiguang.net.HttpUtils;
import com.amazonaws.logging.LogFactory;

/* loaded from: classes.dex */
public class VersionInfoUtils {
    private static volatile String a = "2.7.7";
    private static volatile String b = "android";
    private static volatile String c;

    static {
        LogFactory.a(VersionInfoUtils.class);
    }

    public static String a() {
        return b;
    }

    public static String b() {
        if (c == null) {
            synchronized (VersionInfoUtils.class) {
                if (c == null) {
                    d();
                }
            }
        }
        return c;
    }

    public static String c() {
        return a;
    }

    private static void d() {
        c = e();
    }

    static String e() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("aws-sdk-");
        sb.append(StringUtils.a(a()));
        sb.append(HttpUtils.PATHS_SEPARATOR);
        sb.append(c());
        sb.append(" ");
        sb.append(a(System.getProperty("os.name")));
        sb.append(HttpUtils.PATHS_SEPARATOR);
        sb.append(a(System.getProperty("os.version")));
        sb.append(" ");
        sb.append(a(System.getProperty("java.vm.name")));
        sb.append(HttpUtils.PATHS_SEPARATOR);
        sb.append(a(System.getProperty("java.vm.version")));
        sb.append(HttpUtils.PATHS_SEPARATOR);
        sb.append(a(System.getProperty("java.version")));
        String property = System.getProperty("user.language");
        String property2 = System.getProperty("user.region");
        if (!(property == null || property2 == null)) {
            sb.append(" ");
            sb.append(a(property));
            sb.append("_");
            sb.append(a(property2));
        }
        return sb.toString();
    }

    private static String a(String str) {
        return str.replace(' ', '_');
    }
}
