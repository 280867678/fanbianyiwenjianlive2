package a.b.v.k.h;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.o0;
import a.b.v.l.o;
import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.webkit.WebView;
import android.widget.TextView;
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

/* compiled from: LinkifyCompat.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f572a = new String[0];

    /* renamed from: b  reason: collision with root package name */
    private static final Comparator<C0033b> f573b = new a();

    /* compiled from: LinkifyCompat.java */
    /* loaded from: classes.dex */
    static class a implements Comparator<C0033b> {
        a() {
        }

        /* renamed from: a */
        public int compare(C0033b bVar, C0033b bVar2) {
            int i2;
            int i3;
            int i4 = bVar.f576c;
            int i5 = bVar2.f576c;
            if (i4 < i5) {
                return -1;
            }
            if (i4 <= i5 && (i2 = bVar.f577d) >= (i3 = bVar2.f577d)) {
                return i2 > i3 ? -1 : 0;
            }
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LinkifyCompat.java */
    /* renamed from: a.b.v.k.h.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0033b {

        /* renamed from: a  reason: collision with root package name */
        URLSpan f574a;

        /* renamed from: b  reason: collision with root package name */
        String f575b;

        /* renamed from: c  reason: collision with root package name */
        int f576c;

        /* renamed from: d  reason: collision with root package name */
        int f577d;

        C0033b() {
        }
    }

    /* compiled from: LinkifyCompat.java */
    @o0({o0.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface c {
    }

    private b() {
    }

    public static boolean a(@g0 Spannable spannable, int i2) {
        if (a()) {
            return Linkify.addLinks(spannable, i2);
        }
        if (i2 == 0) {
            return false;
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class);
        for (int length = uRLSpanArr.length - 1; length >= 0; length--) {
            spannable.removeSpan(uRLSpanArr[length]);
        }
        if ((i2 & 4) != 0) {
            Linkify.addLinks(spannable, 4);
        }
        ArrayList arrayList = new ArrayList();
        if ((i2 & 1) != 0) {
            a(arrayList, spannable, o.AUTOLINK_WEB_URL, new String[]{"http://", "https://", "rtsp://"}, Linkify.sUrlMatchFilter, (Linkify.TransformFilter) null);
        }
        if ((i2 & 2) != 0) {
            a(arrayList, spannable, o.AUTOLINK_EMAIL_ADDRESS, new String[]{"mailto:"}, (Linkify.MatchFilter) null, (Linkify.TransformFilter) null);
        }
        if ((i2 & 8) != 0) {
            a(arrayList, spannable);
        }
        b(arrayList, spannable);
        if (arrayList.size() == 0) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0033b bVar = (C0033b) it.next();
            if (bVar.f574a == null) {
                a(bVar.f575b, bVar.f576c, bVar.f577d, spannable);
            }
        }
        return true;
    }

    private static void b(ArrayList<C0033b> arrayList, Spannable spannable) {
        int i2;
        int i3 = 0;
        Object[] objArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class);
        for (int i4 = 0; i4 < objArr.length; i4++) {
            C0033b bVar = new C0033b();
            bVar.f574a = objArr[i4];
            bVar.f576c = spannable.getSpanStart(objArr[i4]);
            bVar.f577d = spannable.getSpanEnd(objArr[i4]);
            arrayList.add(bVar);
        }
        Collections.sort(arrayList, f573b);
        int size = arrayList.size();
        while (i3 < size - 1) {
            C0033b bVar2 = arrayList.get(i3);
            int i5 = i3 + 1;
            C0033b bVar3 = arrayList.get(i5);
            int i6 = bVar2.f576c;
            int i7 = bVar3.f576c;
            if (i6 <= i7 && (i2 = bVar2.f577d) > i7) {
                int i8 = bVar3.f577d;
                int i9 = (i8 > i2 && i2 - i6 <= i8 - i7) ? i2 - i6 < i8 - i7 ? i3 : -1 : i5;
                if (i9 != -1) {
                    Object obj = arrayList.get(i9).f574a;
                    if (obj != null) {
                        spannable.removeSpan(obj);
                    }
                    arrayList.remove(i9);
                    size--;
                }
            }
            i3 = i5;
        }
    }

    public static boolean a(@g0 TextView textView, int i2) {
        if (a()) {
            return Linkify.addLinks(textView, i2);
        }
        if (i2 == 0) {
            return false;
        }
        CharSequence text = textView.getText();
        if (!(text instanceof Spannable)) {
            SpannableString valueOf = SpannableString.valueOf(text);
            if (!a(valueOf, i2)) {
                return false;
            }
            a(textView);
            textView.setText(valueOf);
            return true;
        } else if (!a((Spannable) text, i2)) {
            return false;
        } else {
            a(textView);
            return true;
        }
    }

    public static void a(@g0 TextView textView, @g0 Pattern pattern, @h0 String str) {
        if (a()) {
            Linkify.addLinks(textView, pattern, str);
        } else {
            a(textView, pattern, str, (String[]) null, (Linkify.MatchFilter) null, (Linkify.TransformFilter) null);
        }
    }

    public static void a(@g0 TextView textView, @g0 Pattern pattern, @h0 String str, @h0 Linkify.MatchFilter matchFilter, @h0 Linkify.TransformFilter transformFilter) {
        if (a()) {
            Linkify.addLinks(textView, pattern, str, matchFilter, transformFilter);
        } else {
            a(textView, pattern, str, (String[]) null, matchFilter, transformFilter);
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(@g0 TextView textView, @g0 Pattern pattern, @h0 String str, @h0 String[] strArr, @h0 Linkify.MatchFilter matchFilter, @h0 Linkify.TransformFilter transformFilter) {
        if (a()) {
            Linkify.addLinks(textView, pattern, str, strArr, matchFilter, transformFilter);
            return;
        }
        SpannableString valueOf = SpannableString.valueOf(textView.getText());
        if (a(valueOf, pattern, str, strArr, matchFilter, transformFilter)) {
            textView.setText(valueOf);
            a(textView);
        }
    }

    public static boolean a(@g0 Spannable spannable, @g0 Pattern pattern, @h0 String str) {
        if (a()) {
            return Linkify.addLinks(spannable, pattern, str);
        }
        return a(spannable, pattern, str, (String[]) null, (Linkify.MatchFilter) null, (Linkify.TransformFilter) null);
    }

    public static boolean a(@g0 Spannable spannable, @g0 Pattern pattern, @h0 String str, @h0 Linkify.MatchFilter matchFilter, @h0 Linkify.TransformFilter transformFilter) {
        if (a()) {
            return Linkify.addLinks(spannable, pattern, str, matchFilter, transformFilter);
        }
        return a(spannable, pattern, str, (String[]) null, matchFilter, transformFilter);
    }

    @SuppressLint({"NewApi"})
    public static boolean a(@g0 Spannable spannable, @g0 Pattern pattern, @h0 String str, @h0 String[] strArr, @h0 Linkify.MatchFilter matchFilter, @h0 Linkify.TransformFilter transformFilter) {
        if (a()) {
            return Linkify.addLinks(spannable, pattern, str, strArr, matchFilter, transformFilter);
        }
        if (str == null) {
            str = "";
        }
        if (strArr == null || strArr.length < 1) {
            strArr = f572a;
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = str.toLowerCase(Locale.ROOT);
        int i2 = 0;
        while (i2 < strArr.length) {
            String str2 = strArr[i2];
            i2++;
            strArr2[i2] = str2 == null ? "" : str2.toLowerCase(Locale.ROOT);
        }
        Matcher matcher = pattern.matcher(spannable);
        boolean z = false;
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            if (matchFilter != null ? matchFilter.acceptMatch(spannable, start, end) : true) {
                a(a(matcher.group(0), strArr2, matcher, transformFilter), start, end, spannable);
                z = true;
            }
        }
        return z;
    }

    private static boolean a() {
        return Build.VERSION.SDK_INT >= 28;
    }

    private static void a(@g0 TextView textView) {
        MovementMethod movementMethod = textView.getMovementMethod();
        if ((movementMethod == null || !(movementMethod instanceof LinkMovementMethod)) && textView.getLinksClickable()) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    private static String a(@g0 String str, @g0 String[] strArr, Matcher matcher, @h0 Linkify.TransformFilter transformFilter) {
        boolean z;
        if (transformFilter != null) {
            str = transformFilter.transformUrl(matcher, str);
        }
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= strArr.length) {
                z = false;
                break;
            } else if (!str.regionMatches(true, 0, strArr[i2], 0, strArr[i2].length())) {
                i2++;
            } else if (!str.regionMatches(false, 0, strArr[i2], 0, strArr[i2].length())) {
                str = strArr[i2] + str.substring(strArr[i2].length());
            }
        }
        if (z || strArr.length <= 0) {
            return str;
        }
        return strArr[0] + str;
    }

    private static void a(ArrayList<C0033b> arrayList, Spannable spannable, Pattern pattern, String[] strArr, Linkify.MatchFilter matchFilter, Linkify.TransformFilter transformFilter) {
        Matcher matcher = pattern.matcher(spannable);
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            if (matchFilter == null || matchFilter.acceptMatch(spannable, start, end)) {
                C0033b bVar = new C0033b();
                bVar.f575b = a(matcher.group(0), strArr, matcher, transformFilter);
                bVar.f576c = start;
                bVar.f577d = end;
                arrayList.add(bVar);
            }
        }
    }

    private static void a(String str, int i2, int i3, Spannable spannable) {
        spannable.setSpan(new URLSpan(str), i2, i3, 33);
    }

    private static void a(ArrayList<C0033b> arrayList, Spannable spannable) {
        int indexOf;
        String obj = spannable.toString();
        int i2 = 0;
        while (true) {
            try {
                String a2 = a(obj);
                if (a2 != null && (indexOf = obj.indexOf(a2)) >= 0) {
                    C0033b bVar = new C0033b();
                    int length = a2.length() + indexOf;
                    bVar.f576c = indexOf + i2;
                    i2 += length;
                    bVar.f577d = i2;
                    obj = obj.substring(length);
                    try {
                        String encode = URLEncoder.encode(a2, "UTF-8");
                        bVar.f575b = "geo:0,0?q=" + encode;
                        arrayList.add(bVar);
                    } catch (UnsupportedEncodingException unused) {
                    }
                }
                return;
            } catch (UnsupportedOperationException unused2) {
                return;
            }
        }
    }

    private static String a(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            return WebView.findAddress(str);
        }
        return a.b.v.k.h.a.b(str);
    }
}
