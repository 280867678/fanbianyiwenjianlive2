package tencent.p619t6;

import android.graphics.Color;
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
import android.util.Log;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p195fg.KHUtil;
import tencent.p464o6.HorizontalTextInVerticalContextSpan;
import tencent.p464o6.RubySpan;
import tencent.p676v1.C5708a;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.t6.h */
/* loaded from: classes.dex */
public final class WebvttCueParser {

    /* renamed from: a */
    public static final Pattern f20490a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    public static final Pattern f20491b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    public static final Map<String, Integer> f20492c;

    /* renamed from: d */
    public static final Map<String, Integer> f20493d;

    /* compiled from: WebvttCueParser.java */
    /* renamed from: tencent.t6.h$b */
    /* loaded from: classes.dex */
    public static class C5399b {

        /* renamed from: c */
        public static final /* synthetic */ int f20494c = 0;

        /* renamed from: a */
        public final C5400c f20495a;

        /* renamed from: b */
        public final int f20496b;

        public C5399b(C5400c cVar, int i, C5398a aVar) {
            this.f20495a = cVar;
            this.f20496b = i;
        }
    }

    /* compiled from: WebvttCueParser.java */
    /* renamed from: tencent.t6.h$c */
    /* loaded from: classes.dex */
    public static final class C5400c {

        /* renamed from: a */
        public final String f20497a;

        /* renamed from: b */
        public final int f20498b;

        /* renamed from: c */
        public final String f20499c;

        /* renamed from: d */
        public final Set<String> f20500d;

        public C5400c(String str, int i, String str2, Set<String> set) {
            this.f20498b = i;
            this.f20497a = str;
            this.f20499c = str2;
            this.f20500d = set;
        }
    }

    /* compiled from: WebvttCueParser.java */
    /* renamed from: tencent.t6.h$d */
    /* loaded from: classes.dex */
    public static final class C5401d implements Comparable<C5401d> {

        /* renamed from: a */
        public final int f20501a;

        /* renamed from: b */
        public final WebvttCssStyle f20502b;

        public C5401d(int i, WebvttCssStyle fVar) {
            this.f20501a = i;
            this.f20502b = fVar;
        }

        @Override // java.lang.Comparable
        public int compareTo(C5401d dVar) {
            return Integer.compare(this.f20501a, dVar.f20501a);
        }
    }

    /* compiled from: WebvttCueParser.java */
    /* renamed from: tencent.t6.h$e */
    /* loaded from: classes.dex */
    public static final class C5402e {

        /* renamed from: c */
        public CharSequence f20505c;

        /* renamed from: a */
        public long f20503a = 0;

        /* renamed from: b */
        public long f20504b = 0;

        /* renamed from: d */
        public int f20506d = 2;

        /* renamed from: e */
        public float f20507e = -3.4028235E38f;

        /* renamed from: f */
        public int f20508f = 1;

        /* renamed from: g */
        public int f20509g = 0;

        /* renamed from: h */
        public float f20510h = -3.4028235E38f;

        /* renamed from: i */
        public int f20511i = Integer.MIN_VALUE;

        /* renamed from: j */
        public float f20512j = 1.0f;

        /* renamed from: k */
        public int f20513k = Integer.MIN_VALUE;

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
            if (r7 == 0) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00b0  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public tencent.p340k6.Cue.C2844b m3398a() {
            /*
                Method dump skipped, instructions count: 179
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p619t6.WebvttCueParser.C5402e.m3398a():tencent.k6.b$b");
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb((int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, (int) NeuQuant.maxnetpos, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, (int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos)));
        hashMap.put("red", Integer.valueOf(Color.rgb((int) NeuQuant.maxnetpos, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb((int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb((int) NeuQuant.maxnetpos, 0, (int) NeuQuant.maxnetpos)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, (int) NeuQuant.maxnetpos)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f20492c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb((int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, (int) NeuQuant.maxnetpos, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, (int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb((int) NeuQuant.maxnetpos, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb((int) NeuQuant.maxnetpos, (int) NeuQuant.maxnetpos, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb((int) NeuQuant.maxnetpos, 0, (int) NeuQuant.maxnetpos)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, (int) NeuQuant.maxnetpos)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f20493d = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    public static void m3406a(String str, C5400c cVar, List<C5399b> list, SpannableStringBuilder spannableStringBuilder, List<WebvttCssStyle> list2) {
        char c;
        int i = cVar.f20498b;
        int length = spannableStringBuilder.length();
        String str2 = cVar.f20497a;
        str2.hashCode();
        int hashCode = str2.hashCode();
        int i2 = -1;
        if (hashCode == 0) {
            if (str2.equals("")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 105) {
            if (str2.equals(UMCommonContent.f4354aq)) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode == 3314158) {
            if (str2.equals("lang")) {
                c = 6;
            }
            c = 65535;
        } else if (hashCode == 3511770) {
            if (str2.equals("ruby")) {
                c = 7;
            }
            c = 65535;
        } else if (hashCode == 98) {
            if (str2.equals("b")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 99) {
            if (str2.equals(KHUtil.f9281a)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str2.equals("v")) {
                c = 5;
            }
            c = 65535;
        } else {
            if (str2.equals("u")) {
                c = 4;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
            case 5:
            case 6:
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case 2:
                for (String str3 : cVar.f20500d) {
                    Map<String, Integer> map = f20492c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str3).intValue()), i, length, 33);
                    } else {
                        Map<String, Integer> map2 = f20493d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str3).intValue()), i, length, 33);
                        }
                    }
                }
                break;
            case 3:
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case 4:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case 7:
                int c2 = m3404c(list2, str, cVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                int i3 = C5399b.f20494c;
                Collections.sort(arrayList, C5396a.f20464a);
                int i4 = cVar.f20498b;
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList.size()) {
                    if ("rt".equals(((C5399b) arrayList.get(i5)).f20495a.f20497a)) {
                        C5399b bVar = (C5399b) arrayList.get(i5);
                        int c3 = m3404c(list2, str, bVar.f20495a);
                        if (c3 == i2) {
                            c3 = c2 != i2 ? c2 : 1;
                        }
                        int i7 = bVar.f20495a.f20498b - i6;
                        int i8 = bVar.f20496b - i6;
                        CharSequence subSequence = spannableStringBuilder.subSequence(i7, i8);
                        spannableStringBuilder.delete(i7, i8);
                        spannableStringBuilder.setSpan(new RubySpan(subSequence.toString(), c3), i4, i7, 33);
                        i6 = subSequence.length() + i6;
                        i4 = i7;
                    }
                    i5++;
                    i2 = -1;
                }
                break;
            default:
                return;
        }
        List<C5401d> b = m3405b(list2, str, cVar);
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) b;
            if (i9 < arrayList2.size()) {
                WebvttCssStyle fVar = ((C5401d) arrayList2.get(i9)).f20502b;
                if (fVar != null) {
                    if (fVar.m3408a() != -1) {
                        C5708a.m2871s(spannableStringBuilder, new StyleSpan(fVar.m3408a()), i, length, 33);
                    }
                    if (fVar.f20480j == 1) {
                        spannableStringBuilder.setSpan(new StrikethroughSpan(), i, length, 33);
                    }
                    if (fVar.f20481k == 1) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                    }
                    if (fVar.f20477g) {
                        if (fVar.f20477g) {
                            C5708a.m2871s(spannableStringBuilder, new ForegroundColorSpan(fVar.f20476f), i, length, 33);
                        } else {
                            throw new IllegalStateException("Font color not defined");
                        }
                    }
                    if (fVar.f20479i) {
                        if (fVar.f20479i) {
                            C5708a.m2871s(spannableStringBuilder, new BackgroundColorSpan(fVar.f20478h), i, length, 33);
                        } else {
                            throw new IllegalStateException("Background color not defined.");
                        }
                    }
                    if (fVar.f20475e != null) {
                        C5708a.m2871s(spannableStringBuilder, new TypefaceSpan(fVar.f20475e), i, length, 33);
                    }
                    int i10 = fVar.f20484n;
                    if (i10 == 1) {
                        C5708a.m2871s(spannableStringBuilder, new AbsoluteSizeSpan((int) 0.0f, true), i, length, 33);
                    } else if (i10 == 2) {
                        C5708a.m2871s(spannableStringBuilder, new RelativeSizeSpan(0.0f), i, length, 33);
                    } else if (i10 == 3) {
                        C5708a.m2871s(spannableStringBuilder, new RelativeSizeSpan(0.0f), i, length, 33);
                    }
                    if (fVar.f20486p) {
                        spannableStringBuilder.setSpan(new HorizontalTextInVerticalContextSpan(), i, length, 33);
                    }
                }
                i9++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static List<C5401d> m3405b(List<WebvttCssStyle> list, String str, C5400c cVar) {
        int i;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            WebvttCssStyle fVar = list.get(i2);
            String str2 = cVar.f20497a;
            Set<String> set = cVar.f20500d;
            String str3 = cVar.f20499c;
            if (!fVar.f20471a.isEmpty() || !fVar.f20472b.isEmpty() || !fVar.f20473c.isEmpty() || !fVar.f20474d.isEmpty()) {
                int b = WebvttCssStyle.m3407b(WebvttCssStyle.m3407b(WebvttCssStyle.m3407b(0, fVar.f20471a, str, 1073741824), fVar.f20472b, str2, 2), fVar.f20474d, str3, 4);
                i = (b == -1 || !set.containsAll(fVar.f20473c)) ? 0 : b + (fVar.f20473c.size() * 4);
            } else {
                i = TextUtils.isEmpty(str2);
            }
            if (i > 0) {
                arrayList.add(new C5401d(i, fVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public static int m3404c(List<WebvttCssStyle> list, String str, C5400c cVar) {
        List<C5401d> b = m3405b(list, str, cVar);
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) b;
            if (i >= arrayList.size()) {
                return -1;
            }
            int i2 = ((C5401d) arrayList.get(i)).f20502b.f20485o;
            if (i2 != -1) {
                return i2;
            }
            i++;
        }
    }

    /* renamed from: d */
    public static WebvttCueInfo m3403d(String str, Matcher matcher, ParsableByteArray b0Var, List<WebvttCssStyle> list) {
        C5402e eVar = new C5402e();
        try {
            String group = matcher.group(1);
            Objects.requireNonNull(group);
            eVar.f20503a = WebvttParserUtil.m3394c(group);
            String group2 = matcher.group(2);
            Objects.requireNonNull(group2);
            eVar.f20504b = WebvttParserUtil.m3394c(group2);
            String group3 = matcher.group(3);
            Objects.requireNonNull(group3);
            m3402e(group3, eVar);
            StringBuilder sb = new StringBuilder();
            String g = b0Var.m724g();
            while (!TextUtils.isEmpty(g)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(g.trim());
                g = b0Var.m724g();
            }
            eVar.f20505c = m3401f(str, sb.toString(), list);
            return new WebvttCueInfo(eVar.m3398a().m7456a(), eVar.f20503a, eVar.f20504b);
        } catch (NumberFormatException unused) {
            String valueOf = String.valueOf(matcher.group());
            Log.w("WebvttCueParser", valueOf.length() != 0 ? "Skipping cue with bad header: ".concat(valueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    public static void m3402e(String str, C5402e eVar) {
        Matcher matcher = f20491b.matcher(str);
        while (matcher.find()) {
            int i = 1;
            String group = matcher.group(1);
            Objects.requireNonNull(group);
            String group2 = matcher.group(2);
            Objects.requireNonNull(group2);
            try {
                if ("line".equals(group)) {
                    m3400g(group2, eVar);
                } else if ("align".equals(group)) {
                    char c = 65535;
                    switch (group2.hashCode()) {
                        case -1364013995:
                            if (group2.equals("center")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1074341483:
                            if (group2.equals("middle")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 100571:
                            if (group2.equals("end")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 3317767:
                            if (group2.equals("left")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 108511772:
                            if (group2.equals("right")) {
                                c = 4;
                                break;
                            }
                            break;
                        case 109757538:
                            if (group2.equals("start")) {
                                c = 5;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 1:
                            i = 2;
                            break;
                        case 2:
                            i = 3;
                            break;
                        case 3:
                            i = 4;
                            break;
                        case 4:
                            i = 5;
                            break;
                        case 5:
                            break;
                        default:
                            Log.w("WebvttCueParser", group2.length() != 0 ? "Invalid alignment value: ".concat(group2) : new String("Invalid alignment value: "));
                            i = 2;
                            break;
                    }
                    eVar.f20506d = i;
                } else if ("position".equals(group)) {
                    m3399h(group2, eVar);
                } else if ("size".equals(group)) {
                    eVar.f20512j = WebvttParserUtil.m3395b(group2);
                } else if ("vertical".equals(group)) {
                    if (group2.equals("lr")) {
                        i = 2;
                    } else if (!group2.equals("rl")) {
                        Log.w("WebvttCueParser", group2.length() != 0 ? "Invalid 'vertical' value: ".concat(group2) : new String("Invalid 'vertical' value: "));
                        i = Integer.MIN_VALUE;
                    }
                    eVar.f20513k = i;
                } else {
                    StringBuilder sb = new StringBuilder(group.length() + 21 + group2.length());
                    sb.append("Unknown cue setting ");
                    sb.append(group);
                    sb.append(":");
                    sb.append(group2);
                    Log.w("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                String valueOf = String.valueOf(matcher.group());
                Log.w("WebvttCueParser", valueOf.length() != 0 ? "Skipping bad cue setting: ".concat(valueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: f */
    public static SpannedString m3401f(String str, String str2, List<WebvttCssStyle> list) {
        String str3;
        int i;
        int i2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            str3 = "";
            if (i4 < str2.length()) {
                char charAt = str2.charAt(i4);
                if (charAt == '&') {
                    i4++;
                    int indexOf = str2.indexOf(59, i4);
                    int indexOf2 = str2.indexOf(32, i4);
                    char c = 65535;
                    if (indexOf == -1) {
                        indexOf = indexOf2;
                    } else if (indexOf2 != -1) {
                        indexOf = Math.min(indexOf, indexOf2);
                    }
                    if (indexOf != -1) {
                        String substring = str2.substring(i4, indexOf);
                        substring.hashCode();
                        switch (substring.hashCode()) {
                            case 3309:
                                if (substring.equals("gt")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case 3464:
                                if (substring.equals("lt")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 96708:
                                if (substring.equals("amp")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 3374865:
                                if (substring.equals("nbsp")) {
                                    c = 3;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                                spannableStringBuilder.append('>');
                                break;
                            case 1:
                                spannableStringBuilder.append('<');
                                break;
                            case 2:
                                spannableStringBuilder.append('&');
                                break;
                            case 3:
                                spannableStringBuilder.append(' ');
                                break;
                            default:
                                StringBuilder sb = new StringBuilder(substring.length() + 33);
                                sb.append("ignoring unsupported entity: '&");
                                sb.append(substring);
                                sb.append(";'");
                                Log.w("WebvttCueParser", sb.toString());
                                break;
                        }
                        if (indexOf == indexOf2) {
                            spannableStringBuilder.append((CharSequence) " ");
                        }
                        i4 = indexOf + 1;
                    } else {
                        spannableStringBuilder.append(charAt);
                    }
                } else if (charAt != '<') {
                    spannableStringBuilder.append(charAt);
                    i4++;
                } else {
                    int i5 = i4 + 1;
                    if (i5 < str2.length()) {
                        int i6 = str2.charAt(i5) == '/' ? 1 : i3;
                        int indexOf3 = str2.indexOf(62, i5);
                        i5 = indexOf3 == -1 ? str2.length() : indexOf3 + 1;
                        int i7 = i5 - 2;
                        int i8 = str2.charAt(i7) == '/' ? 1 : i3;
                        int i9 = i4 + (i6 != 0 ? 2 : 1);
                        if (i8 == 0) {
                            i7 = i5 - 1;
                        }
                        String substring2 = str2.substring(i9, i7);
                        if (!substring2.trim().isEmpty()) {
                            String trim = substring2.trim();
                            C5817h0.m2460f(!trim.isEmpty());
                            int i10 = C6958m0.f26345a;
                            String str4 = trim.split("[ \\.]", 2)[i3];
                            str4.hashCode();
                            switch (str4.hashCode()) {
                                case 98:
                                    if (str4.equals("b")) {
                                        i = i3;
                                        break;
                                    }
                                    i = -1;
                                    break;
                                case 99:
                                    if (str4.equals(KHUtil.f9281a)) {
                                        i = 1;
                                        break;
                                    }
                                    i = -1;
                                    break;
                                case 105:
                                    if (str4.equals(UMCommonContent.f4354aq)) {
                                        i = 2;
                                        break;
                                    }
                                    i = -1;
                                    break;
                                case 117:
                                    if (str4.equals("u")) {
                                        i = 3;
                                        break;
                                    }
                                    i = -1;
                                    break;
                                case 118:
                                    if (str4.equals("v")) {
                                        i = 4;
                                        break;
                                    }
                                    i = -1;
                                    break;
                                case 3650:
                                    if (str4.equals("rt")) {
                                        i = 5;
                                        break;
                                    }
                                    i = -1;
                                    break;
                                case 3314158:
                                    if (str4.equals("lang")) {
                                        i = 6;
                                        break;
                                    }
                                    i = -1;
                                    break;
                                case 3511770:
                                    if (str4.equals("ruby")) {
                                        i = 7;
                                        break;
                                    }
                                    i = -1;
                                    break;
                                default:
                                    i = -1;
                                    break;
                            }
                            switch (i) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                    i2 = 1;
                                    break;
                                default:
                                    i2 = i3;
                                    break;
                            }
                            if (i2 != 0) {
                                if (i6 != 0) {
                                    while (!arrayDeque.isEmpty()) {
                                        C5400c cVar = (C5400c) arrayDeque.pop();
                                        m3406a(str, cVar, arrayList, spannableStringBuilder, list);
                                        if (!arrayDeque.isEmpty()) {
                                            arrayList.add(new C5399b(cVar, spannableStringBuilder.length(), null));
                                        } else {
                                            arrayList.clear();
                                        }
                                        if (cVar.f20497a.equals(str4)) {
                                        }
                                    }
                                } else if (i8 == 0) {
                                    int length = spannableStringBuilder.length();
                                    String trim2 = substring2.trim();
                                    C5817h0.m2460f(!trim2.isEmpty());
                                    int indexOf4 = trim2.indexOf(" ");
                                    if (indexOf4 != -1) {
                                        str3 = trim2.substring(indexOf4).trim();
                                        trim2 = trim2.substring(i3, indexOf4);
                                    }
                                    String[] R = C6958m0.m635R(trim2, "\\.");
                                    String str5 = R[i3];
                                    HashSet hashSet = new HashSet();
                                    for (int i11 = 1; i11 < R.length; i11++) {
                                        hashSet.add(R[i11]);
                                    }
                                    arrayDeque.push(new C5400c(str5, length, str3, hashSet));
                                }
                            }
                        }
                        i4 = i5;
                    }
                    i4 = i5;
                }
                i3 = 0;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m3406a(str, (C5400c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m3406a(str, new C5400c(str3, 0, str3, Collections.emptySet()), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* renamed from: g */
    public static void m3400g(String str, C5402e eVar) {
        int indexOf = str.indexOf(44);
        char c = 65535;
        if (indexOf != -1) {
            String substring = str.substring(indexOf + 1);
            substring.hashCode();
            int i = 2;
            switch (substring.hashCode()) {
                case -1364013995:
                    if (substring.equals("center")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1074341483:
                    if (substring.equals("middle")) {
                        c = 1;
                        break;
                    }
                    break;
                case 100571:
                    if (substring.equals("end")) {
                        c = 2;
                        break;
                    }
                    break;
                case 109757538:
                    if (substring.equals("start")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    i = 1;
                    break;
                case 2:
                    break;
                case 3:
                    i = 0;
                    break;
                default:
                    Log.w("WebvttCueParser", substring.length() != 0 ? "Invalid anchor value: ".concat(substring) : new String("Invalid anchor value: "));
                    i = Integer.MIN_VALUE;
                    break;
            }
            eVar.f20509g = i;
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            eVar.f20507e = WebvttParserUtil.m3395b(str);
            eVar.f20508f = 0;
            return;
        }
        eVar.f20507e = Integer.parseInt(str);
        eVar.f20508f = 1;
    }

    /* renamed from: h */
    public static void m3399h(String str, C5402e eVar) {
        int indexOf = str.indexOf(44);
        char c = 65535;
        if (indexOf != -1) {
            String substring = str.substring(indexOf + 1);
            substring.hashCode();
            int i = 2;
            switch (substring.hashCode()) {
                case -1842484672:
                    if (substring.equals("line-left")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1364013995:
                    if (substring.equals("center")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1276788989:
                    if (substring.equals("line-right")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1074341483:
                    if (substring.equals("middle")) {
                        c = 3;
                        break;
                    }
                    break;
                case 100571:
                    if (substring.equals("end")) {
                        c = 4;
                        break;
                    }
                    break;
                case 109757538:
                    if (substring.equals("start")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 5:
                    i = 0;
                    break;
                case 1:
                case 3:
                    i = 1;
                    break;
                case 2:
                case 4:
                    break;
                default:
                    Log.w("WebvttCueParser", substring.length() != 0 ? "Invalid anchor value: ".concat(substring) : new String("Invalid anchor value: "));
                    i = Integer.MIN_VALUE;
                    break;
            }
            eVar.f20511i = i;
            str = str.substring(0, indexOf);
        }
        eVar.f20510h = WebvttParserUtil.m3395b(str);
    }
}
