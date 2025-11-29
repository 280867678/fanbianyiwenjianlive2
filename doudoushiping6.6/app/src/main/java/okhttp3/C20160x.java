package okhttp3;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import kotlin.text.C19749ac;

/* renamed from: okhttp3.x */
/* loaded from: classes3.dex */
public final class C20160x {

    /* renamed from: a */
    private static final String f62293a = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

    /* renamed from: b */
    private static final String f62294b = "\"([^\"]*)\"";

    /* renamed from: c */
    private static final Pattern f62295c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: d */
    private static final Pattern f62296d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: e */
    private final String f62297e;

    /* renamed from: f */
    private final String f62298f;

    /* renamed from: g */
    private final String f62299g;
    @Nullable

    /* renamed from: h */
    private final String f62300h;

    private C20160x(String str, String str2, String str3, @Nullable String str4) {
        this.f62297e = str;
        this.f62298f = str2;
        this.f62299g = str3;
        this.f62300h = str4;
    }

    /* renamed from: a */
    public static C20160x m7625a(String str) {
        Matcher matcher = f62295c.matcher(str);
        if (matcher.lookingAt()) {
            String lowerCase = matcher.group(1).toLowerCase(Locale.US);
            String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
            String str2 = null;
            Matcher matcher2 = f62296d.matcher(str);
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
                            throw new IllegalArgumentException("Multiple charsets defined: \"" + str2 + "\" and: \"" + group2 + "\" for: \"" + str + C19749ac.f60351a);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Parameter is not formatted correctly: \"" + str.substring(end) + "\" for: \"" + str + C19749ac.f60351a);
                }
            }
            return new C20160x(str, lowerCase, lowerCase2, str2);
        }
        throw new IllegalArgumentException("No subtype found for: \"" + str + C19749ac.f60351a);
    }

    @Nullable
    /* renamed from: b */
    public static C20160x m7622b(String str) {
        try {
            return m7625a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String m7626a() {
        return this.f62298f;
    }

    /* renamed from: b */
    public String m7623b() {
        return this.f62299g;
    }

    @Nullable
    /* renamed from: c */
    public Charset m7621c() {
        return m7624a((Charset) null);
    }

    @Nullable
    /* renamed from: a */
    public Charset m7624a(@Nullable Charset charset) {
        try {
            return this.f62300h != null ? Charset.forName(this.f62300h) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public String toString() {
        return this.f62297e;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C20160x) && ((C20160x) obj).f62297e.equals(this.f62297e);
    }

    public int hashCode() {
        return this.f62297e.hashCode();
    }
}
