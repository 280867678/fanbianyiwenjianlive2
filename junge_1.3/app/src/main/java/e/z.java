package e;

import b.a.a.a.a;
import d.j.b.c;
import d.j.b.d;
import d.m.e;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f3420c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f3421d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: e  reason: collision with root package name */
    public static final z f3422e = null;

    /* renamed from: a  reason: collision with root package name */
    public final String f3423a;

    /* renamed from: b  reason: collision with root package name */
    public final String[] f3424b;

    public z(String str, String str2, String str3, String[] strArr, c cVar) {
        this.f3423a = str;
        this.f3424b = strArr;
    }

    public static final z a(String str) {
        d.d(str, "$this$toMediaType");
        Matcher matcher = f3420c.matcher(str);
        if (matcher.lookingAt()) {
            String group = matcher.group(1);
            d.c(group, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            d.c(locale, "Locale.US");
            String lowerCase = group.toLowerCase(locale);
            d.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String group2 = matcher.group(2);
            d.c(group2, "typeSubtype.group(2)");
            d.c(locale, "Locale.US");
            String lowerCase2 = group2.toLowerCase(locale);
            d.c(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = f3421d.matcher(str);
            for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                matcher2.region(end, str.length());
                if (matcher2.lookingAt()) {
                    String group3 = matcher2.group(1);
                    if (group3 != null) {
                        String group4 = matcher2.group(2);
                        if (group4 == null) {
                            group4 = matcher2.group(3);
                        } else if (e.v(group4, "'", false, 2) && e.c(group4, "'", false, 2) && group4.length() > 2) {
                            group4 = group4.substring(1, group4.length() - 1);
                            d.c(group4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        }
                        arrayList.add(group3);
                        arrayList.add(group4);
                    }
                } else {
                    StringBuilder i = a.i("Parameter is not formatted correctly: \"");
                    String substring = str.substring(end);
                    d.c(substring, "(this as java.lang.String).substring(startIndex)");
                    i.append(substring);
                    i.append("\" for: \"");
                    i.append(str);
                    i.append('\"');
                    throw new IllegalArgumentException(i.toString().toString());
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return new z(str, lowerCase, lowerCase2, (String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
    }

    public boolean equals(Object obj) {
        return (obj instanceof z) && d.a(((z) obj).f3423a, this.f3423a);
    }

    public int hashCode() {
        return this.f3423a.hashCode();
    }

    public String toString() {
        return this.f3423a;
    }
}
