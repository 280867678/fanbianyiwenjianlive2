package p067e.p068a.p097w;

import java.net.URI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p068a.p073n.p074f.HostRegexToRegionMapping;
import p067e.p068a.p073n.p074f.InternalConfig;

/* renamed from: e.a.w.b */
/* loaded from: classes.dex */
public class AwsHostNameUtils {

    /* renamed from: a */
    public static final Pattern f12081a = Pattern.compile("^(?:.+\\.)?s3[.-]([a-z0-9-]+)$");

    /* renamed from: a */
    public static String m10510a(String str, String str2) {
        if (str != null) {
            String a = m10511a(str);
            if (a != null) {
                return a;
            }
            if (str.endsWith(".amazonaws.com")) {
                return m10508b(str.substring(0, str.length() - 14));
            }
            if (str.endsWith(".amazonaws.com.cn")) {
                return m10508b(str.substring(0, str.length() - 17));
            }
            if (str2 == null) {
                return "us-east-1";
            }
            Matcher matcher = Pattern.compile("^(?:.+\\.)?" + Pattern.quote(str2) + "[.-]([a-z0-9-]+)\\.").matcher(str);
            return matcher.find() ? matcher.group(1) : "us-east-1";
        }
        throw new IllegalArgumentException("hostname cannot be null");
    }

    /* renamed from: b */
    public static String m10508b(String str) {
        Matcher matcher = f12081a.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf == -1) {
            return "us-east-1";
        }
        String substring = str.substring(lastIndexOf + 1);
        return "us-gov".equals(substring) ? "us-gov-west-1" : substring;
    }

    /* renamed from: a */
    public static String m10511a(String str) {
        for (HostRegexToRegionMapping aVar : InternalConfig.C3920a.m10797a().m10806a()) {
            if (str.matches(aVar.m10809a())) {
                return aVar.m10808b();
            }
        }
        return null;
    }

    @Deprecated
    /* renamed from: a */
    public static String m10509a(URI uri) {
        String host = uri.getHost();
        if (host.endsWith(".amazonaws.com")) {
            String substring = host.substring(0, host.indexOf(".amazonaws.com"));
            return (substring.endsWith(".s3") || f12081a.matcher(substring).matches()) ? "s3" : substring.indexOf(46) == -1 ? substring : substring.substring(0, substring.indexOf(46));
        }
        throw new IllegalArgumentException("Cannot parse a service name from an unrecognized endpoint (" + host + ").");
    }
}
