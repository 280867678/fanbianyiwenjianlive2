package okhttp3;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class MediaType {

    /* renamed from: a */
    public static final Pattern f41529a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: b */
    public static final Pattern f41530b = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: c */
    public final String f41531c;

    /* renamed from: d */
    public final String f41532d;

    /* renamed from: e */
    public final String f41533e;

    /* renamed from: f */
    public final String f41534f;

    public MediaType(String str, String str2, String str3, String str4) {
        this.f41531c = str;
        this.f41532d = str2;
        this.f41533e = str3;
        this.f41534f = str4;
    }

    /* renamed from: a */
    public static MediaType m3232a(String str) {
        Matcher matcher = f41529a.matcher(str);
        if (matcher.lookingAt()) {
            String lowerCase = matcher.group(1).toLowerCase(Locale.US);
            String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
            String str2 = null;
            Matcher matcher2 = f41530b.matcher(str);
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
            return new MediaType(str, lowerCase, lowerCase2, str2);
        }
        throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
    }

    /* renamed from: b */
    public static MediaType m3229b(String str) {
        try {
            return m3232a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof MediaType) && ((MediaType) obj).f41531c.equals(this.f41531c);
    }

    public int hashCode() {
        return this.f41531c.hashCode();
    }

    public String toString() {
        return this.f41531c;
    }

    /* renamed from: b */
    public String m3230b() {
        return this.f41532d;
    }

    /* renamed from: a */
    public Charset m3233a() {
        return m3231a((Charset) null);
    }

    /* renamed from: a */
    public Charset m3231a(Charset charset) {
        try {
            return this.f41534f != null ? Charset.forName(this.f41534f) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
