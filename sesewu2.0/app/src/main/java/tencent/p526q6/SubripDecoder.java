package tencent.p526q6;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p340k6.Cue;
import tencent.p340k6.SimpleSubtitleDecoder;
import tencent.p340k6.Subtitle;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.q6.a */
/* loaded from: classes.dex */
public final class SubripDecoder extends SimpleSubtitleDecoder {

    /* renamed from: p */
    public static final Pattern f17747p = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: q */
    public static final Pattern f17748q = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: n */
    public final StringBuilder f17749n = new StringBuilder();

    /* renamed from: o */
    public final ArrayList<String> f17750o = new ArrayList<>();

    public SubripDecoder() {
        super("SubripDecoder");
    }

    /* renamed from: k */
    public static float m4714k(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: l */
    public static long m4713l(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = group != null ? Long.parseLong(group) * 60 * 60 * 1000 : 0L;
        String group2 = matcher.group(i + 2);
        Objects.requireNonNull(group2);
        String group3 = matcher.group(i + 3);
        Objects.requireNonNull(group3);
        long parseLong2 = (Long.parseLong(group3) * 1000) + (Long.parseLong(group2) * 60 * 1000) + parseLong;
        String group4 = matcher.group(i + 4);
        if (group4 != null) {
            parseLong2 += Long.parseLong(group4);
        }
        return parseLong2 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // tencent.p340k6.SimpleSubtitleDecoder
    /* renamed from: j */
    public Subtitle mo3397j(byte[] bArr, int i, boolean z) {
        ParsableByteArray b0Var;
        String g;
        int i2;
        ParsableByteArray b0Var2;
        long[] jArr;
        Cue bVar;
        char c;
        char c2;
        SubripDecoder aVar = this;
        ArrayList arrayList = new ArrayList();
        long[] jArr2 = new long[32];
        ParsableByteArray b0Var3 = new ParsableByteArray(bArr, i);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            String g2 = b0Var3.m724g();
            if (g2 != null) {
                if (g2.length() != 0) {
                    try {
                        Integer.parseInt(g2);
                        g = b0Var3.m724g();
                    } catch (NumberFormatException unused) {
                        b0Var = b0Var3;
                        Log.w("SubripDecoder", g2.length() != 0 ? "Skipping invalid index: ".concat(g2) : new String("Skipping invalid index: "));
                    }
                    if (g == null) {
                        Log.w("SubripDecoder", "Unexpected end");
                    } else {
                        Matcher matcher = f17747p.matcher(g);
                        if (matcher.matches()) {
                            long l = m4713l(matcher, 1);
                            if (i4 == jArr2.length) {
                                jArr2 = Arrays.copyOf(jArr2, i4 * 2);
                            }
                            int i5 = i4 + 1;
                            jArr2[i4] = l;
                            long l2 = m4713l(matcher, 6);
                            if (i5 == jArr2.length) {
                                jArr2 = Arrays.copyOf(jArr2, i5 * 2);
                            }
                            int i6 = i5 + 1;
                            jArr2[i5] = l2;
                            aVar.f17749n.setLength(i3);
                            aVar.f17750o.clear();
                            String g3 = b0Var3.m724g();
                            while (!TextUtils.isEmpty(g3)) {
                                if (aVar.f17749n.length() > 0) {
                                    aVar.f17749n.append("<br>");
                                }
                                StringBuilder sb = aVar.f17749n;
                                ArrayList<String> arrayList2 = aVar.f17750o;
                                String trim = g3.trim();
                                StringBuilder sb2 = new StringBuilder(trim);
                                Matcher matcher2 = f17748q.matcher(trim);
                                int i7 = i3;
                                while (matcher2.find()) {
                                    String group = matcher2.group();
                                    arrayList2.add(group);
                                    int start = matcher2.start() - i7;
                                    int length = group.length();
                                    sb2.replace(start, start + length, "");
                                    i7 += length;
                                }
                                sb.append(sb2.toString());
                                g3 = b0Var3.m724g();
                                i3 = 0;
                            }
                            Spanned fromHtml = Html.fromHtml(aVar.f17749n.toString());
                            String str = null;
                            int i8 = 0;
                            while (true) {
                                if (i8 < aVar.f17750o.size()) {
                                    String str2 = aVar.f17750o.get(i8);
                                    if (str2.matches("\\{\\\\an[1-9]\\}")) {
                                        str = str2;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            if (str == null) {
                                bVar = new Cue(fromHtml, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, null);
                                jArr = jArr2;
                                b0Var2 = b0Var3;
                                i2 = i6;
                            } else {
                                jArr = jArr2;
                                b0Var2 = b0Var3;
                                switch (str.hashCode()) {
                                    case -685620710:
                                        if (str.equals("{\\an1}")) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -685620679:
                                        if (str.equals("{\\an2}")) {
                                            c = 6;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -685620648:
                                        if (str.equals("{\\an3}")) {
                                            c = 3;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -685620617:
                                        if (str.equals("{\\an4}")) {
                                            c = 1;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -685620586:
                                        if (str.equals("{\\an5}")) {
                                            c = 7;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -685620555:
                                        if (str.equals("{\\an6}")) {
                                            c = 4;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -685620524:
                                        if (str.equals("{\\an7}")) {
                                            c = 2;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -685620493:
                                        if (str.equals("{\\an8}")) {
                                            c = '\b';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -685620462:
                                        if (str.equals("{\\an9}")) {
                                            c = 5;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    default:
                                        c = 65535;
                                        break;
                                }
                                i2 = i6;
                                int i9 = (c == 0 || c == 1 || c == 2) ? 0 : (c == 3 || c == 4 || c == 5) ? 2 : 1;
                                switch (str.hashCode()) {
                                    case -685620710:
                                        if (str.equals("{\\an1}")) {
                                            c2 = 0;
                                            break;
                                        }
                                        c2 = 65535;
                                        break;
                                    case -685620679:
                                        if (str.equals("{\\an2}")) {
                                            c2 = 1;
                                            break;
                                        }
                                        c2 = 65535;
                                        break;
                                    case -685620648:
                                        if (str.equals("{\\an3}")) {
                                            c2 = 2;
                                            break;
                                        }
                                        c2 = 65535;
                                        break;
                                    case -685620617:
                                        if (str.equals("{\\an4}")) {
                                            c2 = 6;
                                            break;
                                        }
                                        c2 = 65535;
                                        break;
                                    case -685620586:
                                        if (str.equals("{\\an5}")) {
                                            c2 = 7;
                                            break;
                                        }
                                        c2 = 65535;
                                        break;
                                    case -685620555:
                                        if (str.equals("{\\an6}")) {
                                            c2 = '\b';
                                            break;
                                        }
                                        c2 = 65535;
                                        break;
                                    case -685620524:
                                        if (str.equals("{\\an7}")) {
                                            c2 = 3;
                                            break;
                                        }
                                        c2 = 65535;
                                        break;
                                    case -685620493:
                                        if (str.equals("{\\an8}")) {
                                            c2 = 4;
                                            break;
                                        }
                                        c2 = 65535;
                                        break;
                                    case -685620462:
                                        if (str.equals("{\\an9}")) {
                                            c2 = 5;
                                            break;
                                        }
                                        c2 = 65535;
                                        break;
                                    default:
                                        c2 = 65535;
                                        break;
                                }
                                int i10 = (c2 == 0 || c2 == 1 || c2 == 2) ? 2 : (c2 == 3 || c2 == 4 || c2 == 5) ? 0 : 1;
                                bVar = new Cue(fromHtml, null, null, null, m4714k(i10), 0, i10, m4714k(i9), i9, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, null);
                            }
                            arrayList.add(bVar);
                            arrayList.add(Cue.f12563r);
                            aVar = this;
                            jArr2 = jArr;
                            b0Var3 = b0Var2;
                            i4 = i2;
                            i3 = 0;
                        } else {
                            b0Var = b0Var3;
                            Log.w("SubripDecoder", g.length() != 0 ? "Skipping invalid timing: ".concat(g) : new String("Skipping invalid timing: "));
                            aVar = this;
                            b0Var3 = b0Var;
                            i3 = 0;
                        }
                    }
                }
            }
        }
        return new SubripSubtitle((Cue[]) arrayList.toArray(new Cue[i3]), Arrays.copyOf(jArr2, i4));
    }
}
