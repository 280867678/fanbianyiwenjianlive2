package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.tomatolive.library.utils.ConstantUtils;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;

/* loaded from: classes2.dex */
public class VersionInfoUtils {

    /* renamed from: a */
    private static final int f9212a = 128;

    /* renamed from: b */
    private static volatile String f9213b = "2.16.11";

    /* renamed from: c */
    private static volatile String f9214c = "android";

    /* renamed from: d */
    private static volatile String f9215d;

    /* renamed from: e */
    private static final Log f9216e = LogFactory.m65837a(VersionInfoUtils.class);

    /* renamed from: a */
    public static String m61844a() {
        return f9213b;
    }

    /* renamed from: b */
    public static String m61842b() {
        return f9214c;
    }

    /* renamed from: c */
    public static String m61841c() {
        if (f9215d == null) {
            synchronized (VersionInfoUtils.class) {
                if (f9215d == null) {
                    m61839e();
                }
            }
        }
        return f9215d;
    }

    /* renamed from: e */
    private static void m61839e() {
        f9215d = m61840d();
    }

    /* renamed from: d */
    static String m61840d() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("aws-sdk-");
        sb.append(StringUtils.m61888d(m61842b()));
        sb.append("/");
        sb.append(m61844a());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(m61843a(System.getProperty("os.name")));
        sb.append("/");
        sb.append(m61843a(System.getProperty("os.version")));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(m61843a(System.getProperty("java.vm.name")));
        sb.append("/");
        sb.append(m61843a(System.getProperty("java.vm.version")));
        sb.append("/");
        sb.append(m61843a(System.getProperty("java.version")));
        String property = System.getProperty("user.language");
        String property2 = System.getProperty("user.region");
        if (!(property == null || property2 == null)) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(m61843a(property));
            sb.append(AbstractC17582d.f55805a);
            sb.append(m61843a(property2));
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static String m61843a(String str) {
        return str.replace(' ', '_');
    }
}
