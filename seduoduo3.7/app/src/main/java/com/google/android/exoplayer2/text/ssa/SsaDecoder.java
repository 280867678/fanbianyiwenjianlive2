package com.google.android.exoplayer2.text.ssa;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.ssa.SsaStyle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class SsaDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public static final Pattern f18240o = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: p */
    public final boolean f18241p;
    @Nullable

    /* renamed from: q */
    public final SsaDialogueFormat f18242q;

    /* renamed from: r */
    public Map<String, SsaStyle> f18243r;

    /* renamed from: s */
    public float f18244s;

    /* renamed from: t */
    public float f18245t;

    public SsaDecoder() {
        this(null);
    }

    /* renamed from: b */
    public static float m26806b(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* renamed from: c */
    public static Map<String, SsaStyle> m26803c(ParsableByteArray parsableByteArray) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SsaStyle.Format format = null;
        while (true) {
            String l = parsableByteArray.m25492l();
            if (l == null || (parsableByteArray.m25516a() != 0 && parsableByteArray.m25498g() == 91)) {
                break;
            } else if (l.startsWith("Format:")) {
                format = SsaStyle.Format.m26792a(l);
            } else if (l.startsWith("Style:")) {
                if (format == null) {
                    String valueOf = String.valueOf(l);
                    Log.m25592d("SsaDecoder", valueOf.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(valueOf) : new String("Skipping 'Style:' line before 'Format:' line: "));
                } else {
                    SsaStyle a = SsaStyle.m26797a(l, format);
                    if (a != null) {
                        linkedHashMap.put(a.f18251a, a);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: d */
    public static int m26802d(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                Log.m25592d("SsaDecoder", sb.toString());
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    @Nullable
    /* renamed from: e */
    public static Layout.Alignment m26801e(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                Log.m25592d("SsaDecoder", sb.toString());
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo26623a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i);
        if (!this.f18241p) {
            m26811a(parsableByteArray);
        }
        m26810a(parsableByteArray, arrayList, arrayList2);
        return new SsaSubtitle(arrayList, arrayList2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
        if (r2.equals("playresx") != false) goto L18;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m26805b(com.google.android.exoplayer2.util.ParsableByteArray r7) {
        /*
            r6 = this;
        L0:
            java.lang.String r0 = r7.m25492l()
            if (r0 == 0) goto L69
            int r1 = r7.m25516a()
            if (r1 == 0) goto L14
            int r1 = r7.m25498g()
            r2 = 91
            if (r1 == r2) goto L69
        L14:
            java.lang.String r1 = ":"
            java.lang.String[] r0 = r0.split(r1)
            int r1 = r0.length
            r2 = 2
            if (r1 == r2) goto L1f
            goto L0
        L1f:
            r1 = 0
            r2 = r0[r1]
            java.lang.String r2 = r2.trim()
            java.lang.String r2 = com.google.common.base.Ascii.m19140a(r2)
            r3 = -1
            int r4 = r2.hashCode()
            r5 = 1
            switch(r4) {
                case 1879649548: goto L3e;
                case 1879649549: goto L34;
                default: goto L33;
            }
        L33:
            goto L47
        L34:
            java.lang.String r1 = "playresy"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L47
            r1 = 1
            goto L48
        L3e:
            java.lang.String r4 = "playresx"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L47
            goto L48
        L47:
            r1 = -1
        L48:
            if (r1 == 0) goto L5c
            if (r1 == r5) goto L4d
            goto L0
        L4d:
            r0 = r0[r5]     // Catch: java.lang.NumberFormatException -> L5a
            java.lang.String r0 = r0.trim()     // Catch: java.lang.NumberFormatException -> L5a
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.NumberFormatException -> L5a
            r6.f18245t = r0     // Catch: java.lang.NumberFormatException -> L5a
            goto L0
        L5a:
            goto L0
        L5c:
            r0 = r0[r5]     // Catch: java.lang.NumberFormatException -> L5a
            java.lang.String r0 = r0.trim()     // Catch: java.lang.NumberFormatException -> L5a
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.NumberFormatException -> L5a
            r6.f18244s = r0     // Catch: java.lang.NumberFormatException -> L5a
            goto L0
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ssa.SsaDecoder.m26805b(com.google.android.exoplayer2.util.ParsableByteArray):void");
    }

    public SsaDecoder(@Nullable List<byte[]> list) {
        super("SsaDecoder");
        this.f18244s = -3.4028235E38f;
        this.f18245t = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.f18241p = false;
            this.f18242q = null;
            return;
        }
        this.f18241p = true;
        String a = Util.m25320a(list.get(0));
        Assertions.m25714a(a.startsWith("Format:"));
        SsaDialogueFormat a2 = SsaDialogueFormat.m26800a(a);
        Assertions.m25717a(a2);
        this.f18242q = a2;
        m26811a(new ParsableByteArray(list.get(1)));
    }

    /* renamed from: a */
    public final void m26811a(ParsableByteArray parsableByteArray) {
        while (true) {
            String l = parsableByteArray.m25492l();
            if (l == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(l)) {
                m26805b(parsableByteArray);
            } else if ("[V4+ Styles]".equalsIgnoreCase(l)) {
                this.f18243r = m26803c(parsableByteArray);
            } else if ("[V4 Styles]".equalsIgnoreCase(l)) {
                Log.m25593c("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(l)) {
                return;
            }
        }
    }

    /* renamed from: c */
    public static int m26804c(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i);
                Log.m25592d("SsaDecoder", sb.toString());
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    /* renamed from: a */
    public final void m26810a(ParsableByteArray parsableByteArray, List<List<Cue>> list, List<Long> list2) {
        SsaDialogueFormat ssaDialogueFormat = this.f18241p ? this.f18242q : null;
        while (true) {
            String l = parsableByteArray.m25492l();
            if (l == null) {
                return;
            }
            if (l.startsWith("Format:")) {
                ssaDialogueFormat = SsaDialogueFormat.m26800a(l);
            } else if (l.startsWith("Dialogue:")) {
                if (ssaDialogueFormat == null) {
                    String valueOf = String.valueOf(l);
                    Log.m25592d("SsaDecoder", valueOf.length() != 0 ? "Skipping dialogue line before complete format: ".concat(valueOf) : new String("Skipping dialogue line before complete format: "));
                } else {
                    m26808a(l, ssaDialogueFormat, list, list2);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m26808a(String str, SsaDialogueFormat ssaDialogueFormat, List<List<Cue>> list, List<Long> list2) {
        int i;
        Assertions.m25714a(str.startsWith("Dialogue:"));
        String[] split = str.substring(9).split(",", ssaDialogueFormat.f18250e);
        if (split.length != ssaDialogueFormat.f18250e) {
            String valueOf = String.valueOf(str);
            Log.m25592d("SsaDecoder", valueOf.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(valueOf) : new String("Skipping dialogue line with fewer columns than format: "));
            return;
        }
        long a = m26809a(split[ssaDialogueFormat.f18246a]);
        if (a == -9223372036854775807L) {
            String valueOf2 = String.valueOf(str);
            Log.m25592d("SsaDecoder", valueOf2.length() != 0 ? "Skipping invalid timing: ".concat(valueOf2) : new String("Skipping invalid timing: "));
            return;
        }
        long a2 = m26809a(split[ssaDialogueFormat.f18247b]);
        if (a2 == -9223372036854775807L) {
            String valueOf3 = String.valueOf(str);
            Log.m25592d("SsaDecoder", valueOf3.length() != 0 ? "Skipping invalid timing: ".concat(valueOf3) : new String("Skipping invalid timing: "));
            return;
        }
        Map<String, SsaStyle> map = this.f18243r;
        SsaStyle ssaStyle = (map == null || (i = ssaDialogueFormat.f18248c) == -1) ? null : map.get(split[i].trim());
        String str2 = split[ssaDialogueFormat.f18249d];
        Cue a3 = m26807a(SsaStyle.Overrides.m26788d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), ssaStyle, SsaStyle.Overrides.m26790b(str2), this.f18244s, this.f18245t);
        int a4 = m26812a(a2, list2, list);
        for (int a5 = m26812a(a, list2, list); a5 < a4; a5++) {
            list.get(a5).add(a3);
        }
    }

    /* renamed from: a */
    public static long m26809a(String str) {
        Matcher matcher = f18240o.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        Util.m25335a(group);
        String group2 = matcher.group(2);
        Util.m25335a(group2);
        String group3 = matcher.group(3);
        Util.m25335a(group3);
        String group4 = matcher.group(4);
        Util.m25335a(group4);
        return (Long.parseLong(group) * 60 * 60 * 1000000) + (Long.parseLong(group2) * 60 * 1000000) + (Long.parseLong(group3) * 1000000) + (Long.parseLong(group4) * 10000);
    }

    /* renamed from: a */
    public static Cue m26807a(String str, @Nullable SsaStyle ssaStyle, SsaStyle.Overrides overrides, float f, float f2) {
        SpannableString spannableString = new SpannableString(str);
        Cue.Builder a = new Cue.Builder().m26970a(spannableString);
        if (ssaStyle != null) {
            Integer num = ssaStyle.f18253c;
            if (num != null) {
                spannableString.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = ssaStyle.f18254d;
            if (!(f3 == -3.4028235E38f || f2 == -3.4028235E38f)) {
                a.m26967b(f3 / f2, 1);
            }
            if (ssaStyle.f18255e && ssaStyle.f18256f) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (ssaStyle.f18255e) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (ssaStyle.f18256f) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f18257g) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f18258h) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i = overrides.f18272e;
        if (i == -1) {
            i = ssaStyle != null ? ssaStyle.f18252b : -1;
        }
        a.m26965b(m26801e(i)).m26966b(m26802d(i)).m26973a(m26804c(i));
        PointF pointF = overrides.f18273f;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            a.m26968b(m26806b(a.m26961d()));
            a.m26974a(m26806b(a.m26964c()), 0);
        } else {
            a.m26968b(pointF.x / f);
            a.m26974a(overrides.f18273f.y / f2, 0);
        }
        return a.m26976a();
    }

    /* renamed from: a */
    public static int m26812a(long j, List<Long> list, List<List<Cue>> list2) {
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
}
