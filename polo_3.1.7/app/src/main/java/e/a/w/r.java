package e.a.w;

import com.amazonaws.logging.LogFactory;
import com.slzhibo.library.utils.ConstantUtils;

/* compiled from: VersionInfoUtils.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    public static volatile String f7858a = "2.16.11";

    /* renamed from: b  reason: collision with root package name */
    public static volatile String f7859b = "android";

    /* renamed from: c  reason: collision with root package name */
    public static volatile String f7860c;

    static {
        LogFactory.a(r.class);
    }

    public static String a() {
        return f7859b;
    }

    public static String b() {
        if (f7860c == null) {
            synchronized (r.class) {
                if (f7860c == null) {
                    d();
                }
            }
        }
        return f7860c;
    }

    public static String c() {
        return f7858a;
    }

    public static void d() {
        f7860c = e();
    }

    public static String e() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("aws-sdk-");
        sb.append(m.a(a()));
        sb.append("/");
        sb.append(c());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(a(System.getProperty("os.name")));
        sb.append("/");
        sb.append(a(System.getProperty("os.version")));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(a(System.getProperty("java.vm.name")));
        sb.append("/");
        sb.append(a(System.getProperty("java.vm.version")));
        sb.append("/");
        sb.append(a(System.getProperty("java.version")));
        String property = System.getProperty("user.language");
        String property2 = System.getProperty("user.region");
        if (!(property == null || property2 == null)) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(a(property));
            sb.append("_");
            sb.append(a(property2));
        }
        return sb.toString();
    }

    public static String a(String str) {
        return str.replace(' ', '_');
    }
}
