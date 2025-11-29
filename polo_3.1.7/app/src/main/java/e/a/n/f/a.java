package e.a.n.f;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: HostRegexToRegionMapping.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f7632a;

    /* renamed from: b  reason: collision with root package name */
    public final String f7633b;

    public a(String str, String str2) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Invalid HostRegexToRegionMapping configuration: hostNameRegex must be non-empty");
        }
        try {
            Pattern.compile(str);
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("Invalid HostRegexToRegionMapping configuration: regionName must be non-empty");
            }
            this.f7632a = str;
            this.f7633b = str2;
        } catch (PatternSyntaxException e2) {
            throw new IllegalArgumentException("Invalid HostRegexToRegionMapping configuration: hostNameRegex is not a valid regex", e2);
        }
    }

    public String a() {
        return this.f7632a;
    }

    public String b() {
        return this.f7633b;
    }
}
