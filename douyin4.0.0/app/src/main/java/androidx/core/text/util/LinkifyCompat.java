package androidx.core.text.util;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.p032h.PatternsCompat;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class LinkifyCompat {

    /* renamed from: a */
    private static final String[] f5107a = new String[0];

    /* renamed from: b */
    private static final Comparator<C0577a> f5108b = new Comparator<C0577a>() { // from class: androidx.core.text.util.LinkifyCompat.1
        /* renamed from: a */
        public int compare(C0577a aVar, C0577a aVar2) {
            if (aVar.f5111c < aVar2.f5111c) {
                return -1;
            }
            if (aVar.f5111c <= aVar2.f5111c && aVar.f5112d >= aVar2.f5112d) {
                return aVar.f5112d > aVar2.f5112d ? -1 : 0;
            }
            return 1;
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface LinkifyMask {
    }

    /* renamed from: a */
    public static boolean m39143a(@NonNull Spannable spannable, int i) {
        if (m39144a()) {
            return Linkify.addLinks(spannable, i);
        }
        if (i == 0) {
            return false;
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class);
        for (int length = uRLSpanArr.length - 1; length >= 0; length--) {
            spannable.removeSpan(uRLSpanArr[length]);
        }
        if ((i & 4) != 0) {
            Linkify.addLinks(spannable, 4);
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            m39130a(arrayList, spannable, PatternsCompat.f4879e, new String[]{"http://", "https://", "rtsp://"}, Linkify.sUrlMatchFilter, (Linkify.TransformFilter) null);
        }
        if ((i & 2) != 0) {
            m39130a(arrayList, spannable, PatternsCompat.f4880f, new String[]{"mailto:"}, (Linkify.MatchFilter) null, (Linkify.TransformFilter) null);
        }
        if ((i & 8) != 0) {
            m39131a(arrayList, spannable);
        }
        m39129b(arrayList, spannable);
        if (arrayList.size() == 0) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0577a aVar = (C0577a) it.next();
            if (aVar.f5109a == null) {
                m39133a(aVar.f5110b, aVar.f5111c, aVar.f5112d, spannable);
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m39138a(@NonNull TextView textView, int i) {
        if (m39144a()) {
            return Linkify.addLinks(textView, i);
        }
        if (i == 0) {
            return false;
        }
        CharSequence text = textView.getText();
        if (!(text instanceof Spannable)) {
            SpannableString valueOf = SpannableString.valueOf(text);
            if (!m39143a(valueOf, i)) {
                return false;
            }
            m39139a(textView);
            textView.setText(valueOf);
            return true;
        } else if (!m39143a((Spannable) text, i)) {
            return false;
        } else {
            m39139a(textView);
            return true;
        }
    }

    /* renamed from: a */
    public static void m39137a(@NonNull TextView textView, @NonNull Pattern pattern, @Nullable String str) {
        if (m39144a()) {
            Linkify.addLinks(textView, pattern, str);
        } else {
            m39135a(textView, pattern, str, (String[]) null, (Linkify.MatchFilter) null, (Linkify.TransformFilter) null);
        }
    }

    /* renamed from: a */
    public static void m39136a(@NonNull TextView textView, @NonNull Pattern pattern, @Nullable String str, @Nullable Linkify.MatchFilter matchFilter, @Nullable Linkify.TransformFilter transformFilter) {
        if (m39144a()) {
            Linkify.addLinks(textView, pattern, str, matchFilter, transformFilter);
        } else {
            m39135a(textView, pattern, str, (String[]) null, matchFilter, transformFilter);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m39135a(@NonNull TextView textView, @NonNull Pattern pattern, @Nullable String str, @Nullable String[] strArr, @Nullable Linkify.MatchFilter matchFilter, @Nullable Linkify.TransformFilter transformFilter) {
        if (m39144a()) {
            Linkify.addLinks(textView, pattern, str, strArr, matchFilter, transformFilter);
            return;
        }
        SpannableString valueOf = SpannableString.valueOf(textView.getText());
        if (m39140a(valueOf, pattern, str, strArr, matchFilter, transformFilter)) {
            textView.setText(valueOf);
            m39139a(textView);
        }
    }

    /* renamed from: a */
    public static boolean m39142a(@NonNull Spannable spannable, @NonNull Pattern pattern, @Nullable String str) {
        if (m39144a()) {
            return Linkify.addLinks(spannable, pattern, str);
        }
        return m39140a(spannable, pattern, str, (String[]) null, (Linkify.MatchFilter) null, (Linkify.TransformFilter) null);
    }

    /* renamed from: a */
    public static boolean m39141a(@NonNull Spannable spannable, @NonNull Pattern pattern, @Nullable String str, @Nullable Linkify.MatchFilter matchFilter, @Nullable Linkify.TransformFilter transformFilter) {
        if (m39144a()) {
            return Linkify.addLinks(spannable, pattern, str, matchFilter, transformFilter);
        }
        return m39140a(spannable, pattern, str, (String[]) null, matchFilter, transformFilter);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static boolean m39140a(@NonNull Spannable spannable, @NonNull Pattern pattern, @Nullable String str, @Nullable String[] strArr, @Nullable Linkify.MatchFilter matchFilter, @Nullable Linkify.TransformFilter transformFilter) {
        if (m39144a()) {
            return Linkify.addLinks(spannable, pattern, str, strArr, matchFilter, transformFilter);
        }
        if (str == null) {
            str = "";
        }
        if (strArr == null || strArr.length < 1) {
            strArr = f5107a;
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = str.toLowerCase(Locale.ROOT);
        int i = 0;
        while (i < strArr.length) {
            String str2 = strArr[i];
            i++;
            strArr2[i] = str2 == null ? "" : str2.toLowerCase(Locale.ROOT);
        }
        Matcher matcher = pattern.matcher(spannable);
        boolean z = false;
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            if (matchFilter != null ? matchFilter.acceptMatch(spannable, start, end) : true) {
                m39133a(m39132a(matcher.group(0), strArr2, matcher, transformFilter), start, end, spannable);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    private static boolean m39144a() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: a */
    private static void m39139a(@NonNull TextView textView) {
        if (!(textView.getMovementMethod() instanceof LinkMovementMethod) && textView.getLinksClickable()) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    /* renamed from: a */
    private static String m39132a(@NonNull String str, @NonNull String[] strArr, Matcher matcher, @Nullable Linkify.TransformFilter transformFilter) {
        boolean z;
        if (transformFilter != null) {
            str = transformFilter.transformUrl(matcher, str);
        }
        int i = 0;
        while (true) {
            z = true;
            if (i >= strArr.length) {
                z = false;
                break;
            } else if (!str.regionMatches(true, 0, strArr[i], 0, strArr[i].length())) {
                i++;
            } else if (!str.regionMatches(false, 0, strArr[i], 0, strArr[i].length())) {
                str = strArr[i] + str.substring(strArr[i].length());
            }
        }
        if (z || strArr.length <= 0) {
            return str;
        }
        return strArr[0] + str;
    }

    /* renamed from: a */
    private static void m39130a(ArrayList<C0577a> arrayList, Spannable spannable, Pattern pattern, String[] strArr, Linkify.MatchFilter matchFilter, Linkify.TransformFilter transformFilter) {
        Matcher matcher = pattern.matcher(spannable);
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            if (matchFilter == null || matchFilter.acceptMatch(spannable, start, end)) {
                C0577a aVar = new C0577a();
                aVar.f5110b = m39132a(matcher.group(0), strArr, matcher, transformFilter);
                aVar.f5111c = start;
                aVar.f5112d = end;
                arrayList.add(aVar);
            }
        }
    }

    /* renamed from: a */
    private static void m39133a(String str, int i, int i2, Spannable spannable) {
        spannable.setSpan(new URLSpan(str), i, i2, 33);
    }

    /* renamed from: a */
    private static void m39131a(ArrayList<C0577a> arrayList, Spannable spannable) {
        int indexOf;
        String obj = spannable.toString();
        int i = 0;
        while (true) {
            try {
                String a = m39134a(obj);
                if (a != null && (indexOf = obj.indexOf(a)) >= 0) {
                    C0577a aVar = new C0577a();
                    int length = a.length() + indexOf;
                    aVar.f5111c = indexOf + i;
                    i += length;
                    aVar.f5112d = i;
                    obj = obj.substring(length);
                    try {
                        String encode = URLEncoder.encode(a, "UTF-8");
                        aVar.f5110b = "geo:0,0?q=" + encode;
                        arrayList.add(aVar);
                    } catch (UnsupportedEncodingException unused) {
                    }
                }
                return;
            } catch (UnsupportedOperationException unused2) {
                return;
            }
        }
    }

    /* renamed from: a */
    private static String m39134a(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            return WebView.findAddress(str);
        }
        return FindAddress.m39120c(str);
    }

    /* renamed from: b */
    private static void m39129b(ArrayList<C0577a> arrayList, Spannable spannable) {
        int i;
        int i2 = 0;
        Object[] objArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class);
        for (int i3 = 0; i3 < objArr.length; i3++) {
            C0577a aVar = new C0577a();
            aVar.f5109a = objArr[i3];
            aVar.f5111c = spannable.getSpanStart(objArr[i3]);
            aVar.f5112d = spannable.getSpanEnd(objArr[i3]);
            arrayList.add(aVar);
        }
        Collections.sort(arrayList, f5108b);
        int size = arrayList.size();
        while (i2 < size - 1) {
            C0577a aVar2 = arrayList.get(i2);
            int i4 = i2 + 1;
            C0577a aVar3 = arrayList.get(i4);
            if (aVar2.f5111c <= aVar3.f5111c && aVar2.f5112d > aVar3.f5111c) {
                if (aVar3.f5112d <= aVar2.f5112d) {
                    i = i4;
                } else if (aVar2.f5112d - aVar2.f5111c > aVar3.f5112d - aVar3.f5111c) {
                    i = i4;
                } else {
                    i = aVar2.f5112d - aVar2.f5111c < aVar3.f5112d - aVar3.f5111c ? i2 : -1;
                }
                if (i != -1) {
                    Object obj = arrayList.get(i).f5109a;
                    if (obj != null) {
                        spannable.removeSpan(obj);
                    }
                    arrayList.remove(i);
                    size--;
                }
            }
            i2 = i4;
        }
    }

    private LinkifyCompat() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.text.util.LinkifyCompat$a */
    /* loaded from: classes.dex */
    public static class C0577a {

        /* renamed from: a */
        URLSpan f5109a;

        /* renamed from: b */
        String f5110b;

        /* renamed from: c */
        int f5111c;

        /* renamed from: d */
        int f5112d;

        C0577a() {
        }
    }
}
