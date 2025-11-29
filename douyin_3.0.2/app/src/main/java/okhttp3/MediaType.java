package okhttp3;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* renamed from: okhttp3.x */
/* loaded from: classes2.dex */
public final class MediaType {

    /* renamed from: a */
    private static final String f33821a = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

    /* renamed from: b */
    private static final String f33822b = "\"([^\"]*)\"";

    /* renamed from: c */
    private static final Pattern f33823c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: d */
    private static final Pattern f33824d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: e */
    private final String f33825e;

    /* renamed from: f */
    private final String f33826f;

    /* renamed from: g */
    private final String f33827g;
    @Nullable

    /* renamed from: h */
    private final String f33828h;

    private MediaType(String str, String str2, String str3, @Nullable String str4) {
        this.f33825e = str;
        this.f33826f = str2;
        this.f33827g = str3;
        this.f33828h = str4;
    }

    /* renamed from: a */
    public static MediaType m940a(String str) {
        Matcher matcher = f33823c.matcher(str);
        if (matcher.lookingAt()) {
            String lowerCase = matcher.group(1).toLowerCase(Locale.US);
            String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
            String str2 = null;
            Matcher matcher2 = f33824d.matcher(str);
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
                            throw new IllegalArgumentException("Multiple charsets defined: \"" + str2 + "\" and: \"" + group2 + "\" for: \"" + str + Typography.quote);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Parameter is not formatted correctly: \"" + str.substring(end) + "\" for: \"" + str + Typography.quote);
                }
            }
            return new MediaType(str, lowerCase, lowerCase2, str2);
        }
        throw new IllegalArgumentException("No subtype found for: \"" + str + Typography.quote);
    }

    @Nullable
    /* renamed from: b */
    public static MediaType m937b(String str) {
        try {
            return m940a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String m941a() {
        return this.f33826f;
    }

    /* renamed from: b */
    public String m938b() {
        return this.f33827g;
    }

    @Nullable
    /* renamed from: c */
    public Charset m936c() {
        return m939a((Charset) null);
    }

    @Nullable
    /* renamed from: a */
    public Charset m939a(@Nullable Charset charset) {
        try {
            return this.f33828h != null ? Charset.forName(this.f33828h) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public String toString() {
        return this.f33825e;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof MediaType) && ((MediaType) obj).f33825e.equals(this.f33825e);
    }

    public int hashCode() {
        return this.f33825e.hashCode();
    }
}
