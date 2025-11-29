package p067e.p068a.p073n.p074f;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: e.a.n.f.a */
/* loaded from: classes.dex */
public class HostRegexToRegionMapping {

    /* renamed from: a */
    public final String f11852a;

    /* renamed from: b */
    public final String f11853b;

    public HostRegexToRegionMapping(String str, String str2) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Invalid HostRegexToRegionMapping configuration: hostNameRegex must be non-empty");
        }
        try {
            Pattern.compile(str);
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("Invalid HostRegexToRegionMapping configuration: regionName must be non-empty");
            }
            this.f11852a = str;
            this.f11853b = str2;
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("Invalid HostRegexToRegionMapping configuration: hostNameRegex is not a valid regex", e);
        }
    }

    /* renamed from: a */
    public String m10809a() {
        return this.f11852a;
    }

    /* renamed from: b */
    public String m10808b() {
        return this.f11853b;
    }
}
