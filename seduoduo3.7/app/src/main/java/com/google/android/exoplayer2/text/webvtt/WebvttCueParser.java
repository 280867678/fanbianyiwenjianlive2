package com.google.android.exoplayer2.text.webvtt;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p013c.p017b.p018a.p019a.p048k.p050b.C0959a;

/* loaded from: classes.dex */
public final class WebvttCueParser {

    /* renamed from: a */
    public static final Pattern f18388a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    public static final Pattern f18389b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    public static final Map<String, Integer> f18390c;

    /* renamed from: d */
    public static final Map<String, Integer> f18391d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Element {

        /* renamed from: a */
        public static final Comparator<Element> f18392a = C0959a.f6881a;

        /* renamed from: b */
        public final StartTag f18393b;

        /* renamed from: c */
        public final int f18394c;

        public Element(StartTag startTag, int i) {
            this.f18393b = startTag;
            this.f18394c = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class StyleMatch implements Comparable<StyleMatch> {

        /* renamed from: a */
        public final int f18399a;

        /* renamed from: b */
        public final WebvttCssStyle f18400b;

        public StyleMatch(int i, WebvttCssStyle webvttCssStyle) {
            this.f18399a = i;
            this.f18400b = webvttCssStyle;
        }

        /* renamed from: a */
        public int compareTo(StyleMatch styleMatch) {
            return Integer.compare(this.f18399a, styleMatch.f18399a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class WebvttCueInfoBuilder {

        /* renamed from: c */
        public CharSequence f18403c;

        /* renamed from: a */
        public long f18401a = 0;

        /* renamed from: b */
        public long f18402b = 0;

        /* renamed from: d */
        public int f18404d = 2;

        /* renamed from: e */
        public float f18405e = -3.4028235E38f;

        /* renamed from: f */
        public int f18406f = 1;

        /* renamed from: g */
        public int f18407g = 0;

        /* renamed from: h */
        public float f18408h = -3.4028235E38f;

        /* renamed from: i */
        public int f18409i = Integer.MIN_VALUE;

        /* renamed from: j */
        public float f18410j = 1.0f;

        /* renamed from: k */
        public int f18411k = Integer.MIN_VALUE;

        /* renamed from: a */
        public static float m26630a(float f, int i) {
            int i2 = (f > (-3.4028235E38f) ? 1 : (f == (-3.4028235E38f) ? 0 : -1));
            if (i2 == 0 || i != 0 || (f >= 0.0f && f <= 1.0f)) {
                return i2 != 0 ? f : i == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        /* renamed from: b */
        public static float m26626b(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* renamed from: c */
        public static int m26625c(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 3) {
                return 2;
            }
            if (i != 4) {
                return i != 5 ? 1 : 2;
            }
            return 0;
        }

        /* renamed from: a */
        public WebvttCueInfo m26631a() {
            return new WebvttCueInfo(m26627b().m26976a(), this.f18401a, this.f18402b);
        }

        /* renamed from: b */
        public Cue.Builder m26627b() {
            float f = this.f18408h;
            if (f == -3.4028235E38f) {
                f = m26626b(this.f18404d);
            }
            int i = this.f18409i;
            if (i == Integer.MIN_VALUE) {
                i = m26625c(this.f18404d);
            }
            Cue.Builder c = new Cue.Builder().m26965b(m26629a(this.f18404d)).m26974a(m26630a(this.f18405e, this.f18406f), this.f18406f).m26973a(this.f18407g).m26968b(f).m26966b(i).m26960d(Math.min(this.f18410j, m26628a(i, f))).m26962c(this.f18411k);
            CharSequence charSequence = this.f18403c;
            if (charSequence != null) {
                c.m26970a(charSequence);
            }
            return c;
        }

        @Nullable
        /* renamed from: a */
        public static Layout.Alignment m26629a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            StringBuilder sb = new StringBuilder(34);
                            sb.append("Unknown textAlignment: ");
                            sb.append(i);
                            Log.m25592d("WebvttCueParser", sb.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* renamed from: a */
        public static float m26628a(int i, float f) {
            if (i == 0) {
                return 1.0f - f;
            }
            if (i == 1) {
                return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
            }
            if (i == 2) {
                return f;
            }
            throw new IllegalStateException(String.valueOf(i));
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f18390c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f18391d = Collections.unmodifiableMap(hashMap2);
    }

    @Nullable
    /* renamed from: a */
    public static WebvttCueInfo m26657a(ParsableByteArray parsableByteArray, List<WebvttCssStyle> list) {
        String l = parsableByteArray.m25492l();
        if (l == null) {
            return null;
        }
        Matcher matcher = f18388a.matcher(l);
        if (matcher.matches()) {
            return m26649a((String) null, matcher, parsableByteArray, list);
        }
        String l2 = parsableByteArray.m25492l();
        if (l2 == null) {
            return null;
        }
        Matcher matcher2 = f18388a.matcher(l2);
        if (matcher2.matches()) {
            return m26649a(l.trim(), matcher2, parsableByteArray, list);
        }
        return null;
    }

    /* renamed from: b */
    public static void m26646b(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            webvttCueInfoBuilder.f18407g = m26642d(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            webvttCueInfoBuilder.f18405e = WebvttParserUtil.m26620a(str);
            webvttCueInfoBuilder.f18406f = 0;
            return;
        }
        webvttCueInfoBuilder.f18405e = Integer.parseInt(str);
        webvttCueInfoBuilder.f18406f = 1;
    }

    /* renamed from: c */
    public static Cue.Builder m26644c(String str) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        m26651a(str, webvttCueInfoBuilder);
        return webvttCueInfoBuilder.m26627b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: d */
    public static int m26642d(String str) {
        char c;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 100571:
                if (str.equals("end")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 0;
        }
        if (c == 1 || c == 2) {
            return 1;
        }
        if (c == 3) {
            return 2;
        }
        String valueOf = String.valueOf(str);
        Log.m25592d("WebvttCueParser", valueOf.length() != 0 ? "Invalid anchor value: ".concat(valueOf) : new String("Invalid anchor value: "));
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    public static int m26641e(String str) {
        char c;
        switch (str.hashCode()) {
            case -1842484672:
                if (str.equals("line-left")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1276788989:
                if (str.equals("line-right")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 100571:
                if (str.equals("end")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0 || c == 1) {
            return 0;
        }
        if (c == 2 || c == 3) {
            return 1;
        }
        if (c == 4 || c == 5) {
            return 2;
        }
        String valueOf = String.valueOf(str);
        Log.m25592d("WebvttCueParser", valueOf.length() != 0 ? "Invalid anchor value: ".concat(valueOf) : new String("Invalid anchor value: "));
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: f */
    public static int m26640f(String str) {
        char c;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 100571:
                if (str.equals("end")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3317767:
                if (str.equals("left")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 108511772:
                if (str.equals("right")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 1;
        }
        if (c == 1) {
            return 4;
        }
        if (c == 2 || c == 3) {
            return 2;
        }
        if (c == 4) {
            return 3;
        }
        if (c == 5) {
            return 5;
        }
        String valueOf = String.valueOf(str);
        Log.m25592d("WebvttCueParser", valueOf.length() != 0 ? "Invalid alignment value: ".concat(valueOf) : new String("Invalid alignment value: "));
        return 2;
    }

    /* renamed from: g */
    public static int m26639g(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != 3462) {
            if (hashCode == 3642 && str.equals("rl")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("lr")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            return 1;
        }
        if (c == 1) {
            return 2;
        }
        String valueOf = String.valueOf(str);
        Log.m25592d("WebvttCueParser", valueOf.length() != 0 ? "Invalid 'vertical' value: ".concat(valueOf) : new String("Invalid 'vertical' value: "));
        return Integer.MIN_VALUE;
    }

    /* renamed from: c */
    public static void m26643c(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            webvttCueInfoBuilder.f18409i = m26641e(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        webvttCueInfoBuilder.f18408h = WebvttParserUtil.m26620a(str);
    }

    /* renamed from: a */
    public static Cue m26656a(CharSequence charSequence) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        webvttCueInfoBuilder.f18403c = charSequence;
        return webvttCueInfoBuilder.m26627b().m26976a();
    }

    /* renamed from: b */
    public static boolean m26647b(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 98) {
            if (str.equals("b")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 99) {
            if (str.equals("c")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 105) {
            if (str.equals("i")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode == 3650) {
            if (str.equals("rt")) {
                c = 5;
            }
            c = 65535;
        } else if (hashCode == 3314158) {
            if (str.equals("lang")) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode == 3511770) {
            if (str.equals("ruby")) {
                c = 4;
            }
            c = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str.equals("v")) {
                c = 7;
            }
            c = 65535;
        } else {
            if (str.equals("u")) {
                c = 6;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: b */
    public static int m26645b(List<WebvttCssStyle> list, @Nullable String str, StartTag startTag) {
        List<StyleMatch> a = m26648a(list, str, startTag);
        for (int i = 0; i < a.size(); i++) {
            WebvttCssStyle webvttCssStyle = a.get(i).f18400b;
            if (webvttCssStyle.m26667g() != -1) {
                return webvttCssStyle.m26667g();
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class StartTag {

        /* renamed from: a */
        public final String f18395a;

        /* renamed from: b */
        public final int f18396b;

        /* renamed from: c */
        public final String f18397c;

        /* renamed from: d */
        public final Set<String> f18398d;

        public StartTag(String str, int i, String str2, Set<String> set) {
            this.f18396b = i;
            this.f18395a = str;
            this.f18397c = str2;
            this.f18398d = set;
        }

        /* renamed from: a */
        public static StartTag m26633a(String str, int i) {
            String str2;
            String trim = str.trim();
            Assertions.m25714a(!trim.isEmpty());
            int indexOf = trim.indexOf(" ");
            if (indexOf == -1) {
                str2 = "";
            } else {
                str2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
            }
            String[] a = Util.m25330a(trim, "\\.");
            String str3 = a[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < a.length; i2++) {
                hashSet.add(a[i2]);
            }
            return new StartTag(str3, i, str2, hashSet);
        }

        /* renamed from: a */
        public static StartTag m26634a() {
            return new StartTag("", 0, "", Collections.emptySet());
        }
    }

    /* renamed from: a */
    public static SpannedString m26650a(@Nullable String str, String str2, List<WebvttCssStyle> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char charAt = str2.charAt(i);
            if (charAt == '&') {
                i++;
                int indexOf = str2.indexOf(59, i);
                int indexOf2 = str2.indexOf(32, i);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    m26653a(str2.substring(i, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
                i++;
            } else {
                int i2 = i + 1;
                if (i2 < str2.length()) {
                    int i3 = 1;
                    boolean z = str2.charAt(i2) == '/';
                    i2 = m26654a(str2, i2);
                    int i4 = i2 - 2;
                    boolean z2 = str2.charAt(i4) == '/';
                    if (z) {
                        i3 = 2;
                    }
                    int i5 = i + i3;
                    if (!z2) {
                        i4 = i2 - 1;
                    }
                    String substring = str2.substring(i5, i4);
                    if (!substring.trim().isEmpty()) {
                        String a = m26655a(substring);
                        if (m26647b(a)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    StartTag startTag = (StartTag) arrayDeque.pop();
                                    m26652a(str, startTag, arrayList, spannableStringBuilder, list);
                                    if (!arrayDeque.isEmpty()) {
                                        arrayList.add(new Element(startTag, spannableStringBuilder.length()));
                                    } else {
                                        arrayList.clear();
                                    }
                                    if (startTag.f18395a.equals(a)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(StartTag.m26633a(substring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = i2;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m26652a(str, (StartTag) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m26652a(str, StartTag.m26634a(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    @Nullable
    /* renamed from: a */
    public static WebvttCueInfo m26649a(@Nullable String str, Matcher matcher, ParsableByteArray parsableByteArray, List<WebvttCssStyle> list) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        try {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            webvttCueInfoBuilder.f18401a = WebvttParserUtil.m26618b(group);
            String group2 = matcher.group(2);
            Assertions.m25717a(group2);
            webvttCueInfoBuilder.f18402b = WebvttParserUtil.m26618b(group2);
            String group3 = matcher.group(3);
            Assertions.m25717a(group3);
            m26651a(group3, webvttCueInfoBuilder);
            StringBuilder sb = new StringBuilder();
            String l = parsableByteArray.m25492l();
            while (!TextUtils.isEmpty(l)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(l.trim());
                l = parsableByteArray.m25492l();
            }
            webvttCueInfoBuilder.f18403c = m26650a(str, sb.toString(), list);
            return webvttCueInfoBuilder.m26631a();
        } catch (NumberFormatException unused) {
            String valueOf = String.valueOf(matcher.group());
            Log.m25592d("WebvttCueParser", valueOf.length() != 0 ? "Skipping cue with bad header: ".concat(valueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    /* renamed from: a */
    public static void m26651a(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        Matcher matcher = f18389b.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            String str2 = group;
            String group2 = matcher.group(2);
            Assertions.m25717a(group2);
            String str3 = group2;
            try {
                if ("line".equals(str2)) {
                    m26646b(str3, webvttCueInfoBuilder);
                } else if ("align".equals(str2)) {
                    webvttCueInfoBuilder.f18404d = m26640f(str3);
                } else if ("position".equals(str2)) {
                    m26643c(str3, webvttCueInfoBuilder);
                } else if ("size".equals(str2)) {
                    webvttCueInfoBuilder.f18410j = WebvttParserUtil.m26620a(str3);
                } else if ("vertical".equals(str2)) {
                    webvttCueInfoBuilder.f18411k = m26639g(str3);
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(str3).length());
                    sb.append("Unknown cue setting ");
                    sb.append(str2);
                    sb.append(":");
                    sb.append(str3);
                    Log.m25592d("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                String valueOf = String.valueOf(matcher.group());
                Log.m25592d("WebvttCueParser", valueOf.length() != 0 ? "Skipping bad cue setting: ".concat(valueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    /* renamed from: a */
    public static int m26654a(String str, int i) {
        int indexOf = str.indexOf(62, i);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    /* renamed from: a */
    public static void m26653a(String str, SpannableStringBuilder spannableStringBuilder) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 3309) {
            if (str.equals("gt")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 3464) {
            if (str.equals("lt")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 96708) {
            if (hashCode == 3374865 && str.equals("nbsp")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals("amp")) {
                c = 3;
            }
            c = 65535;
        }
        if (c == 0) {
            spannableStringBuilder.append('<');
        } else if (c == 1) {
            spannableStringBuilder.append('>');
        } else if (c == 2) {
            spannableStringBuilder.append(' ');
        } else if (c != 3) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33);
            sb.append("ignoring unsupported entity: '&");
            sb.append(str);
            sb.append(";'");
            Log.m25592d("WebvttCueParser", sb.toString());
        } else {
            spannableStringBuilder.append('&');
        }
    }

    /* renamed from: a */
    public static void m26652a(@Nullable String str, StartTag startTag, List<Element> list, SpannableStringBuilder spannableStringBuilder, List<WebvttCssStyle> list2) {
        char c;
        int i = startTag.f18396b;
        int length = spannableStringBuilder.length();
        String str2 = startTag.f18395a;
        int hashCode = str2.hashCode();
        if (hashCode == 0) {
            if (str2.equals("")) {
                c = 7;
            }
            c = 65535;
        } else if (hashCode == 105) {
            if (str2.equals("i")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 3314158) {
            if (str2.equals("lang")) {
                c = 5;
            }
            c = 65535;
        } else if (hashCode == 3511770) {
            if (str2.equals("ruby")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode == 98) {
            if (str2.equals("b")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 99) {
            if (str2.equals("c")) {
                c = 4;
            }
            c = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str2.equals("v")) {
                c = 6;
            }
            c = 65535;
        } else {
            if (str2.equals("u")) {
                c = 3;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case 2:
                m26659a(spannableStringBuilder, str, startTag, list, list2);
                break;
            case 3:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case 4:
                m26658a(spannableStringBuilder, startTag.f18398d, i, length);
                break;
            case 5:
            case 6:
            case 7:
                break;
            default:
                return;
        }
        List<StyleMatch> a = m26648a(list2, str, startTag);
        for (int i2 = 0; i2 < a.size(); i2++) {
            m26660a(spannableStringBuilder, a.get(i2).f18400b, i, length);
        }
    }

    /* renamed from: a */
    public static void m26659a(SpannableStringBuilder spannableStringBuilder, @Nullable String str, StartTag startTag, List<Element> list, List<WebvttCssStyle> list2) {
        int b = m26645b(list2, str, startTag);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, Element.f18392a);
        int i = startTag.f18396b;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if ("rt".equals(((Element) arrayList.get(i3)).f18393b.f18395a)) {
                Element element = (Element) arrayList.get(i3);
                int a = m26661a(m26645b(list2, str, element.f18393b), b, 1);
                int i4 = element.f18393b.f18396b - i2;
                int i5 = element.f18394c - i2;
                CharSequence subSequence = spannableStringBuilder.subSequence(i4, i5);
                spannableStringBuilder.delete(i4, i5);
                spannableStringBuilder.setSpan(new RubySpan(subSequence.toString(), a), i, i4, 33);
                i2 += subSequence.length();
                i = i4;
            }
        }
    }

    /* renamed from: a */
    public static int m26661a(int i, int i2, int i3) {
        if (i != -1) {
            return i;
        }
        if (i2 != -1) {
            return i2;
        }
        if (i3 != -1) {
            return i3;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public static void m26658a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i, int i2) {
        for (String str : set) {
            if (f18390c.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(f18390c.get(str).intValue()), i, i2, 33);
            } else if (f18391d.containsKey(str)) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(f18391d.get(str).intValue()), i, i2, 33);
            }
        }
    }

    /* renamed from: a */
    public static void m26660a(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle webvttCssStyle, int i, int i2) {
        if (webvttCssStyle != null) {
            if (webvttCssStyle.m26666h() != -1) {
                SpanUtil.m26813a(spannableStringBuilder, new StyleSpan(webvttCssStyle.m26666h()), i, i2, 33);
            }
            if (webvttCssStyle.m26663k()) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
            }
            if (webvttCssStyle.m26662l()) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
            }
            if (webvttCssStyle.m26664j()) {
                SpanUtil.m26813a(spannableStringBuilder, new ForegroundColorSpan(webvttCssStyle.m26676c()), i, i2, 33);
            }
            if (webvttCssStyle.m26665i()) {
                SpanUtil.m26813a(spannableStringBuilder, new BackgroundColorSpan(webvttCssStyle.m26687a()), i, i2, 33);
            }
            if (webvttCssStyle.m26672d() != null) {
                SpanUtil.m26813a(spannableStringBuilder, new TypefaceSpan(webvttCssStyle.m26672d()), i, i2, 33);
            }
            int f = webvttCssStyle.m26668f();
            if (f == 1) {
                SpanUtil.m26813a(spannableStringBuilder, new AbsoluteSizeSpan((int) webvttCssStyle.m26669e(), true), i, i2, 33);
            } else if (f == 2) {
                SpanUtil.m26813a(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.m26669e()), i, i2, 33);
            } else if (f == 3) {
                SpanUtil.m26813a(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.m26669e() / 100.0f), i, i2, 33);
            }
            if (webvttCssStyle.m26680b()) {
                spannableStringBuilder.setSpan(new HorizontalTextInVerticalContextSpan(), i, i2, 33);
            }
        }
    }

    /* renamed from: a */
    public static String m26655a(String str) {
        String trim = str.trim();
        Assertions.m25714a(!trim.isEmpty());
        return Util.m25294b(trim, "[ \\.]")[0];
    }

    /* renamed from: a */
    public static List<StyleMatch> m26648a(List<WebvttCssStyle> list, @Nullable String str, StartTag startTag) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            WebvttCssStyle webvttCssStyle = list.get(i);
            int a = webvttCssStyle.m26683a(str, startTag.f18395a, startTag.f18398d, startTag.f18397c);
            if (a > 0) {
                arrayList.add(new StyleMatch(a, webvttCssStyle));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
