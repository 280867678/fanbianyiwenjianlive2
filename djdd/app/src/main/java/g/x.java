package g;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* compiled from: MediaType.java */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: e  reason: collision with root package name */
    private static final String f12409e = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

    /* renamed from: f  reason: collision with root package name */
    private static final String f12410f = "\"([^\"]*)\"";

    /* renamed from: g  reason: collision with root package name */
    private static final Pattern f12411g = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: h  reason: collision with root package name */
    private static final Pattern f12412h = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a  reason: collision with root package name */
    private final String f12413a;

    /* renamed from: b  reason: collision with root package name */
    private final String f12414b;

    /* renamed from: c  reason: collision with root package name */
    private final String f12415c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f12416d;

    private x(String str, String str2, String str3, @Nullable String str4) {
        this.f12413a = str;
        this.f12414b = str2;
        this.f12415c = str3;
        this.f12416d = str4;
    }

    public static x a(String str) {
        Matcher matcher = f12411g.matcher(str);
        if (matcher.lookingAt()) {
            String lowerCase = matcher.group(1).toLowerCase(Locale.US);
            String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
            String str2 = null;
            Matcher matcher2 = f12412h.matcher(str);
            for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                matcher2.region(end, str.length());
                if (matcher2.lookingAt()) {
                    String group = matcher2.group(1);
                    if (group != null && group.equalsIgnoreCase("charset")) {
                        String group2 = matcher2.group(2);
                        if (group2 == null) {
                            group2 = matcher2.group(3);
                        } else if (group2.startsWith("'") && group2.endsWith("'") && group2.length() > 2) {
                            group2 = group2.substring(1, group2.length() - 1);
                        }
                        if (str2 == null || group2.equalsIgnoreCase(str2)) {
                            str2 = group2;
                        } else {
                            throw new IllegalArgumentException("Multiple charsets defined: \"" + str2 + "\" and: \"" + group2 + "\" for: \"" + str + '\"');
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Parameter is not formatted correctly: \"" + str.substring(end) + "\" for: \"" + str + '\"');
                }
            }
            return new x(str, lowerCase, lowerCase2, str2);
        }
        throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
    }

    @Nullable
    public static x b(String str) {
        try {
            return a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public String c() {
        return this.f12414b;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof x) && ((x) obj).f12413a.equals(this.f12413a);
    }

    public int hashCode() {
        return this.f12413a.hashCode();
    }

    public String toString() {
        return this.f12413a;
    }

    public String b() {
        return this.f12415c;
    }

    @Nullable
    public Charset a() {
        return a((Charset) null);
    }

    @Nullable
    public Charset a(@Nullable Charset charset) {
        try {
            return this.f12416d != null ? Charset.forName(this.f12416d) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
