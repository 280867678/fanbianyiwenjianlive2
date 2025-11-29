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
    private static final String f37339a = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

    /* renamed from: b */
    private static final String f37340b = "\"([^\"]*)\"";

    /* renamed from: c */
    private static final Pattern f37341c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: d */
    private static final Pattern f37342d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: e */
    private final String f37343e;

    /* renamed from: f */
    private final String f37344f;

    /* renamed from: g */
    private final String f37345g;
    @Nullable

    /* renamed from: h */
    private final String f37346h;

    private MediaType(String str, String str2, String str3, @Nullable String str4) {
        this.f37343e = str;
        this.f37344f = str2;
        this.f37345g = str3;
        this.f37346h = str4;
    }

    /* renamed from: a */
    public static MediaType m940a(String str) {
        Matcher matcher = f37341c.matcher(str);
        if (matcher.lookingAt()) {
            String lowerCase = matcher.group(1).toLowerCase(Locale.US);
            String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
            String str2 = null;
            Matcher matcher2 = f37342d.matcher(str);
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
        return this.f37344f;
    }

    /* renamed from: b */
    public String m938b() {
        return this.f37345g;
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
            return this.f37346h != null ? Charset.forName(this.f37346h) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public String toString() {
        return this.f37343e;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof MediaType) && ((MediaType) obj).f37343e.equals(this.f37343e);
    }

    public int hashCode() {
        return this.f37343e.hashCode();
    }
}
