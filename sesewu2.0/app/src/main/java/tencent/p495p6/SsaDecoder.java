package tencent.p495p6;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p340k6.Cue;
import tencent.p340k6.SimpleSubtitleDecoder;
import tencent.p340k6.Subtitle;
import tencent.p495p6.SsaStyle;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.p6.a */
/* loaded from: classes.dex */
public final class SsaDecoder extends SimpleSubtitleDecoder {

    /* renamed from: s */
    public static final Pattern f17104s = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: n */
    public final boolean f17105n;

    /* renamed from: o */
    public final SsaDialogueFormat f17106o;

    /* renamed from: p */
    public Map<String, SsaStyle> f17107p;

    /* renamed from: q */
    public float f17108q = -3.4028235E38f;

    /* renamed from: r */
    public float f17109r = -3.4028235E38f;

    public SsaDecoder(List<byte[]> list) {
        super("SsaDecoder");
        if (list == null || list.isEmpty()) {
            this.f17105n = false;
            this.f17106o = null;
            return;
        }
        this.f17105n = true;
        String o = C6958m0.m614o(list.get(0));
        C5817h0.m2460f(o.startsWith("Format:"));
        SsaDialogueFormat a = SsaDialogueFormat.m4946a(o);
        Objects.requireNonNull(a);
        this.f17106o = a;
        m4948m(new ParsableByteArray(list.get(1)));
    }

    /* renamed from: k */
    public static int m4950k(long j, List<Long> list, List<List<Cue>> list2) {
        int i;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            } else if (list.get(size).longValue() == j) {
                return size;
            } else {
                if (list.get(size).longValue() < j) {
                    i = size + 1;
                    break;
                }
                size--;
            }
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList(list2.get(i - 1)));
        return i;
    }

    /* renamed from: l */
    public static float m4949l(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* renamed from: n */
    public static long m4947n(String str) {
        Matcher matcher = f17104s.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        int i = C6958m0.f26345a;
        long parseLong = (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(group) * 60 * 60 * 1000000);
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + parseLong;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // tencent.p340k6.SimpleSubtitleDecoder
    /* renamed from: j */
    public Subtitle mo3397j(byte[] bArr, int i, boolean z) {
        ParsableByteArray b0Var;
        SsaDialogueFormat bVar;
        float f;
        int i2;
        int i3;
        Layout.Alignment alignment;
        int i4;
        int i5;
        float f2;
        float f3;
        int i6;
        int i7;
        float f4;
        float f5;
        int i8;
        int i9;
        int i10;
        int i11;
        SsaDecoder aVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ParsableByteArray b0Var2 = new ParsableByteArray(bArr, i);
        if (!aVar.f17105n) {
            aVar.m4948m(b0Var2);
        }
        SsaDialogueFormat bVar2 = aVar.f17105n ? aVar.f17106o : null;
        while (true) {
            String g = b0Var2.m724g();
            if (g == null) {
                return new SsaSubtitle(arrayList, arrayList2);
            }
            if (g.startsWith("Format:")) {
                bVar2 = SsaDialogueFormat.m4946a(g);
            } else {
                if (g.startsWith("Dialogue:")) {
                    if (bVar2 == null) {
                        Log.w("SsaDecoder", g.length() != 0 ? "Skipping dialogue line before complete format: ".concat(g) : new String("Skipping dialogue line before complete format: "));
                    } else {
                        C5817h0.m2460f(g.startsWith("Dialogue:"));
                        String[] split = g.substring(9).split(",", bVar2.f17114e);
                        if (split.length != bVar2.f17114e) {
                            Log.w("SsaDecoder", g.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(g) : new String("Skipping dialogue line with fewer columns than format: "));
                        } else {
                            long n = m4947n(split[bVar2.f17110a]);
                            if (n == -9223372036854775807L) {
                                Log.w("SsaDecoder", g.length() != 0 ? "Skipping invalid timing: ".concat(g) : new String("Skipping invalid timing: "));
                            } else {
                                long n2 = m4947n(split[bVar2.f17111b]);
                                if (n2 == -9223372036854775807L) {
                                    Log.w("SsaDecoder", g.length() != 0 ? "Skipping invalid timing: ".concat(g) : new String("Skipping invalid timing: "));
                                } else {
                                    Map<String, SsaStyle> map = aVar.f17107p;
                                    int i12 = -1;
                                    SsaStyle cVar = (map == null || (i11 = bVar2.f17112c) == -1) ? null : map.get(split[i11].trim());
                                    String str = split[bVar2.f17113d];
                                    Matcher matcher = SsaStyle.C4298b.f17132c.matcher(str);
                                    PointF pointF = null;
                                    while (true) {
                                        b0Var = b0Var2;
                                        if (matcher.find()) {
                                            String group = matcher.group(1);
                                            Objects.requireNonNull(group);
                                            try {
                                                PointF a = SsaStyle.C4298b.m4942a(group);
                                                if (a != null) {
                                                    pointF = a;
                                                }
                                            } catch (RuntimeException unused) {
                                            }
                                            try {
                                                Matcher matcher2 = SsaStyle.C4298b.f17135f.matcher(group);
                                                if (matcher2.find()) {
                                                    String group2 = matcher2.group(1);
                                                    Objects.requireNonNull(group2);
                                                    i10 = SsaStyle.m4945a(group2);
                                                } else {
                                                    i10 = -1;
                                                }
                                                if (i10 != -1) {
                                                    i12 = i10;
                                                }
                                            } catch (RuntimeException unused2) {
                                            }
                                            b0Var2 = b0Var;
                                        } else {
                                            SsaStyle.C4298b bVar3 = new SsaStyle.C4298b(i12, pointF);
                                            String replace = SsaStyle.C4298b.f17132c.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                            float f6 = aVar.f17108q;
                                            float f7 = aVar.f17109r;
                                            SpannableString spannableString = new SpannableString(replace);
                                            if (cVar != null) {
                                                if (cVar.f17117c != null) {
                                                    bVar = bVar2;
                                                    spannableString.setSpan(new ForegroundColorSpan(cVar.f17117c.intValue()), 0, spannableString.length(), 33);
                                                } else {
                                                    bVar = bVar2;
                                                }
                                                float f8 = cVar.f17118d;
                                                if (f8 == -3.4028235E38f || f7 == -3.4028235E38f) {
                                                    f4 = -3.4028235E38f;
                                                    i7 = Integer.MIN_VALUE;
                                                } else {
                                                    f4 = f8 / f7;
                                                    i7 = 1;
                                                }
                                                boolean z2 = cVar.f17119e;
                                                if (!z2 || !cVar.f17120f) {
                                                    f5 = f4;
                                                    i8 = i7;
                                                    i9 = 33;
                                                    i3 = 0;
                                                    if (z2) {
                                                        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                                    } else if (cVar.f17120f) {
                                                        spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                    }
                                                } else {
                                                    f5 = f4;
                                                    i9 = 33;
                                                    i8 = i7;
                                                    i3 = 0;
                                                    spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                                }
                                                if (cVar.f17121g) {
                                                    spannableString.setSpan(new UnderlineSpan(), i3, spannableString.length(), i9);
                                                }
                                                if (cVar.f17122h) {
                                                    spannableString.setSpan(new StrikethroughSpan(), i3, spannableString.length(), i9);
                                                }
                                                f = f5;
                                                i2 = i8;
                                            } else {
                                                bVar = bVar2;
                                                i3 = 0;
                                                f = -3.4028235E38f;
                                                i2 = Integer.MIN_VALUE;
                                            }
                                            int i13 = bVar3.f17136a;
                                            if (i13 == -1) {
                                                i13 = cVar != null ? cVar.f17116b : -1;
                                            }
                                            switch (i13) {
                                                case 0:
                                                default:
                                                    Log.w("SsaDecoder", outline.m3609p(30, "Unknown alignment: ", i13));
                                                case -1:
                                                    alignment = null;
                                                    break;
                                                case 1:
                                                case 4:
                                                case 7:
                                                    alignment = Layout.Alignment.ALIGN_NORMAL;
                                                    break;
                                                case 2:
                                                case 5:
                                                case 8:
                                                    alignment = Layout.Alignment.ALIGN_CENTER;
                                                    break;
                                                case 3:
                                                case 6:
                                                case 9:
                                                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                    break;
                                            }
                                            Layout.Alignment alignment2 = alignment;
                                            switch (i13) {
                                                case -1:
                                                    i4 = Integer.MIN_VALUE;
                                                    break;
                                                case 0:
                                                default:
                                                    Log.w("SsaDecoder", outline.m3609p(30, "Unknown alignment: ", i13));
                                                    i4 = Integer.MIN_VALUE;
                                                    break;
                                                case 1:
                                                case 4:
                                                case 7:
                                                    i4 = i3;
                                                    break;
                                                case 2:
                                                case 5:
                                                case 8:
                                                    i3 = 1;
                                                    i4 = i3;
                                                    break;
                                                case 3:
                                                case 6:
                                                case 9:
                                                    i3 = 2;
                                                    i4 = i3;
                                                    break;
                                            }
                                            switch (i13) {
                                                case 0:
                                                default:
                                                    Log.w("SsaDecoder", outline.m3609p(30, "Unknown alignment: ", i13));
                                                case -1:
                                                    i5 = Integer.MIN_VALUE;
                                                    break;
                                                case 1:
                                                case 2:
                                                case 3:
                                                    i6 = 2;
                                                    i5 = i6;
                                                    break;
                                                case 4:
                                                case 5:
                                                case 6:
                                                    i6 = 1;
                                                    i5 = i6;
                                                    break;
                                                case 7:
                                                case 8:
                                                case 9:
                                                    i6 = 0;
                                                    i5 = i6;
                                                    break;
                                            }
                                            PointF pointF2 = bVar3.f17137b;
                                            if (pointF2 == null || f7 == -3.4028235E38f || f6 == -3.4028235E38f) {
                                                f2 = m4949l(i4);
                                                f3 = m4949l(i5);
                                            } else {
                                                f2 = pointF2.x / f6;
                                                f3 = pointF2.y / f7;
                                            }
                                            Cue bVar4 = new Cue(spannableString, alignment2, null, null, f3, 0, i5, f2, i4, i2, f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, null);
                                            int k = m4950k(n2, arrayList2, arrayList);
                                            for (int k2 = m4950k(n, arrayList2, arrayList); k2 < k; k2++) {
                                                ((List) arrayList.get(k2)).add(bVar4);
                                            }
                                            aVar = this;
                                            bVar2 = bVar;
                                            b0Var2 = b0Var;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                b0Var = b0Var2;
                bVar = bVar2;
                aVar = this;
                bVar2 = bVar;
                b0Var2 = b0Var;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0216 A[Catch: RuntimeException -> 0x0260, TryCatch #2 {RuntimeException -> 0x0260, blocks: (B:86:0x01a9, B:88:0x01b7, B:90:0x01c6, B:92:0x01ca, B:94:0x01d9, B:96:0x01e0, B:97:0x01e6, B:101:0x01ef, B:103:0x0212, B:105:0x0216, B:107:0x0222, B:109:0x0228, B:111:0x0234, B:113:0x023a, B:115:0x0246, B:117:0x024c, B:119:0x0258), top: B:138:0x01a9, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0228 A[Catch: RuntimeException -> 0x0260, TryCatch #2 {RuntimeException -> 0x0260, blocks: (B:86:0x01a9, B:88:0x01b7, B:90:0x01c6, B:92:0x01ca, B:94:0x01d9, B:96:0x01e0, B:97:0x01e6, B:101:0x01ef, B:103:0x0212, B:105:0x0216, B:107:0x0222, B:109:0x0228, B:111:0x0234, B:113:0x023a, B:115:0x0246, B:117:0x024c, B:119:0x0258), top: B:138:0x01a9, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x023a A[Catch: RuntimeException -> 0x0260, TryCatch #2 {RuntimeException -> 0x0260, blocks: (B:86:0x01a9, B:88:0x01b7, B:90:0x01c6, B:92:0x01ca, B:94:0x01d9, B:96:0x01e0, B:97:0x01e6, B:101:0x01ef, B:103:0x0212, B:105:0x0216, B:107:0x0222, B:109:0x0228, B:111:0x0234, B:113:0x023a, B:115:0x0246, B:117:0x024c, B:119:0x0258), top: B:138:0x01a9, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x024c A[Catch: RuntimeException -> 0x0260, TryCatch #2 {RuntimeException -> 0x0260, blocks: (B:86:0x01a9, B:88:0x01b7, B:90:0x01c6, B:92:0x01ca, B:94:0x01d9, B:96:0x01e0, B:97:0x01e6, B:101:0x01ef, B:103:0x0212, B:105:0x0216, B:107:0x0222, B:109:0x0228, B:111:0x0234, B:113:0x023a, B:115:0x0246, B:117:0x024c, B:119:0x0258), top: B:138:0x01a9, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0015 A[SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4948m(tencent.p774y6.ParsableByteArray r26) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p495p6.SsaDecoder.m4948m(tencent.y6.b0):void");
    }
}
