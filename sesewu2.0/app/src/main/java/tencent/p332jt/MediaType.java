package tencent.p332jt;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import tencent.p583s1.outline;

/* renamed from: tencent.jt.y */
/* loaded from: classes.dex */
public final class MediaType {

    /* renamed from: d */
    public static final Pattern f12307d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: e */
    public static final Pattern f12308e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a */
    public final String f12309a;

    /* renamed from: b */
    public final String f12310b;
    @Nullable

    /* renamed from: c */
    public final String f12311c;

    public MediaType(String str, String str2, String str3, @Nullable String str4) {
        this.f12309a = str;
        this.f12310b = str2;
        this.f12311c = str4;
    }

    /* renamed from: b */
    public static MediaType m7569b(String str) {
        Matcher matcher = f12307d.matcher(str);
        if (matcher.lookingAt()) {
            String group = matcher.group(1);
            Locale locale = Locale.US;
            String lowerCase = group.toLowerCase(locale);
            String lowerCase2 = matcher.group(2).toLowerCase(locale);
            String str2 = null;
            Matcher matcher2 = f12308e.matcher(str);
            for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                matcher2.region(end, str.length());
                if (matcher2.lookingAt()) {
                    String group2 = matcher2.group(1);
                    if (group2 != null && group2.equalsIgnoreCase("charset")) {
                        String group3 = matcher2.group(2);
                        if (group3 == null) {
                            group3 = matcher2.group(3);
                        } else if (group3.startsWith("'") && group3.endsWith("'") && group3.length() > 2) {
                            group3 = group3.substring(1, group3.length() - 1);
                        }
                        if (str2 == null || group3.equalsIgnoreCase(str2)) {
                            str2 = group3;
                        } else {
                            throw new IllegalArgumentException(outline.m3654L(outline.m3642X("Multiple charsets defined: \"", str2, "\" and: \"", group3, "\" for: \""), str, '\"'));
                        }
                    }
                } else {
                    StringBuilder T = outline.m3646T("Parameter is not formatted correctly: \"");
                    T.append(str.substring(end));
                    T.append("\" for: \"");
                    T.append(str);
                    T.append('\"');
                    throw new IllegalArgumentException(T.toString());
                }
            }
            return new MediaType(str, lowerCase, lowerCase2, str2);
        }
        throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
    }

    @Nullable
    /* renamed from: c */
    public static MediaType m7568c(String str) {
        try {
            return m7569b(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    public Charset m7570a(@Nullable Charset charset) {
        try {
            String str = this.f12311c;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof MediaType) && ((MediaType) obj).f12309a.equals(this.f12309a);
    }

    public int hashCode() {
        return this.f12309a.hashCode();
    }

    public String toString() {
        return this.f12309a;
    }
}
