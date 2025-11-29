package p067e.p068a.p097w;

import com.amazonaws.logging.LogFactory;
import com.slzhibo.library.utils.ConstantUtils;

/* renamed from: e.a.w.r */
/* loaded from: classes.dex */
public class VersionInfoUtils {

    /* renamed from: a */
    public static volatile String f12100a = "2.16.11";

    /* renamed from: b */
    public static volatile String f12101b = "android";

    /* renamed from: c */
    public static volatile String f12102c;

    static {
        LogFactory.m21444a(VersionInfoUtils.class);
    }

    /* renamed from: a */
    public static String m10446a() {
        return f12101b;
    }

    /* renamed from: b */
    public static String m10444b() {
        if (f12102c == null) {
            synchronized (VersionInfoUtils.class) {
                if (f12102c == null) {
                    m10442d();
                }
            }
        }
        return f12102c;
    }

    /* renamed from: c */
    public static String m10443c() {
        return f12100a;
    }

    /* renamed from: d */
    public static void m10442d() {
        f12102c = m10441e();
    }

    /* renamed from: e */
    public static String m10441e() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("aws-sdk-");
        sb.append(StringUtils.m10466a(m10446a()));
        sb.append("/");
        sb.append(m10443c());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(m10445a(System.getProperty("os.name")));
        sb.append("/");
        sb.append(m10445a(System.getProperty("os.version")));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(m10445a(System.getProperty("java.vm.name")));
        sb.append("/");
        sb.append(m10445a(System.getProperty("java.vm.version")));
        sb.append("/");
        sb.append(m10445a(System.getProperty("java.version")));
        String property = System.getProperty("user.language");
        String property2 = System.getProperty("user.region");
        if (!(property == null || property2 == null)) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(m10445a(property));
            sb.append("_");
            sb.append(m10445a(property2));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m10445a(String str) {
        return str.replace(' ', '_');
    }
}
