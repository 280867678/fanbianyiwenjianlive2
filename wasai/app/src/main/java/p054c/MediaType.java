package p054c;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* renamed from: c.v */
/* loaded from: classes.dex */
public final class MediaType {

    /* renamed from: a */
    private static final Pattern f5091a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: b */
    private static final Pattern f5092b = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: c */
    private final String f5093c;

    /* renamed from: d */
    private final String f5094d;

    /* renamed from: e */
    private final String f5095e;
    @Nullable

    /* renamed from: f */
    private final String f5096f;

    private MediaType(String str, String str2, String str3, @Nullable String str4) {
        this.f5093c = str;
        this.f5094d = str2;
        this.f5095e = str3;
        this.f5096f = str4;
    }

    @Nullable
    /* renamed from: a */
    public static MediaType m20969a(String str) {
        Matcher matcher = f5091a.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String lowerCase = matcher.group(1).toLowerCase(Locale.US);
        String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
        Matcher matcher2 = f5092b.matcher(str);
        String str2 = null;
        for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String group = matcher2.group(1);
            if (group != null && group.equalsIgnoreCase("charset")) {
                String group2 = matcher2.group(2);
                if (group2 == null) {
                    group2 = matcher2.group(3);
                } else if (group2.startsWith("'") && group2.endsWith("'") && group2.length() > 2) {
                    group2 = group2.substring(1, group2.length() - 1);
                }
                if (!(str2 == null || group2.equalsIgnoreCase(str2))) {
                    return null;
                }
                str2 = group2;
            }
        }
        return new MediaType(str, lowerCase, lowerCase2, str2);
    }

    /* renamed from: a */
    public String m20970a() {
        return this.f5094d;
    }

    @Nullable
    /* renamed from: b */
    public Charset m20967b() {
        return m20968a((Charset) null);
    }

    @Nullable
    /* renamed from: a */
    public Charset m20968a(@Nullable Charset charset) {
        try {
            return this.f5096f != null ? Charset.forName(this.f5096f) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public String toString() {
        return this.f5093c;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof MediaType) && ((MediaType) obj).f5093c.equals(this.f5093c);
    }

    public int hashCode() {
        return this.f5093c.hashCode();
    }
}
