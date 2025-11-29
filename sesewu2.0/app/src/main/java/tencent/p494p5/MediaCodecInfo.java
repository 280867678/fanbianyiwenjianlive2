package tencent.p494p5;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p679v4.Format;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p803z4.DecoderReuseEvaluation;

/* renamed from: tencent.p5.t */
/* loaded from: classes.dex */
public final class MediaCodecInfo {

    /* renamed from: a */
    public final String f17011a;

    /* renamed from: b */
    public final String f17012b;

    /* renamed from: c */
    public final String f17013c;

    /* renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f17014d;

    /* renamed from: e */
    public final boolean f17015e;

    /* renamed from: f */
    public final boolean f17016f;

    /* renamed from: g */
    public final boolean f17017g;

    public MediaCodecInfo(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Objects.requireNonNull(str);
        this.f17011a = str;
        this.f17012b = str2;
        this.f17013c = str3;
        this.f17014d = codecCapabilities;
        this.f17015e = z4;
        this.f17016f = z6;
        this.f17017g = MimeTypes.m565m(str2);
    }

    /* renamed from: a */
    public static Point m5016a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C6958m0.m622g(i, widthAlignment) * widthAlignment, C6958m0.m622g(i2, heightAlignment) * heightAlignment);
    }

    /* renamed from: b */
    public static boolean m5015b(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point a = m5016a(videoCapabilities, i, i2);
        int i3 = a.x;
        int i4 = a.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        return videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0076, code lost:
        if ((tencent.p774y6.C6958m0.f26345a >= 21 && r15.isFeatureSupported("secure-playback")) != false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p494p5.MediaCodecInfo m5008i(java.lang.String r12, java.lang.String r13, java.lang.String r14, android.media.MediaCodecInfo.CodecCapabilities r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20) {
        /*
            r1 = r12
            r4 = r15
            tencent.p5.t r11 = new tencent.p5.t
            r0 = 1
            r2 = 0
            if (r19 != 0) goto L4a
            if (r4 == 0) goto L4a
            int r3 = tencent.p774y6.C6958m0.f26345a
            r5 = 19
            if (r3 < r5) goto L1a
            java.lang.String r5 = "adaptive-playback"
            boolean r5 = r15.isFeatureSupported(r5)
            if (r5 == 0) goto L1a
            r5 = r0
            goto L1b
        L1a:
            r5 = r2
        L1b:
            if (r5 == 0) goto L4a
            r5 = 22
            if (r3 > r5) goto L45
            java.lang.String r3 = tencent.p774y6.C6958m0.f26348d
            java.lang.String r5 = "ODROID-XU3"
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L33
            java.lang.String r5 = "Nexus 10"
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L45
        L33:
            java.lang.String r3 = "OMX.Exynos.AVC.Decoder"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L43
            java.lang.String r3 = "OMX.Exynos.AVC.Decoder.secure"
            boolean r3 = r3.equals(r12)
            if (r3 == 0) goto L45
        L43:
            r3 = r0
            goto L46
        L45:
            r3 = r2
        L46:
            if (r3 != 0) goto L4a
            r8 = r0
            goto L4b
        L4a:
            r8 = r2
        L4b:
            r3 = 21
            if (r4 == 0) goto L62
            int r5 = tencent.p774y6.C6958m0.f26345a
            if (r5 < r3) goto L5d
            java.lang.String r5 = "tunneled-playback"
            boolean r5 = r15.isFeatureSupported(r5)
            if (r5 == 0) goto L5d
            r5 = r0
            goto L5e
        L5d:
            r5 = r2
        L5e:
            if (r5 == 0) goto L62
            r9 = r0
            goto L63
        L62:
            r9 = r2
        L63:
            if (r20 != 0) goto L7b
            if (r4 == 0) goto L79
            int r5 = tencent.p774y6.C6958m0.f26345a
            if (r5 < r3) goto L75
            java.lang.String r3 = "secure-playback"
            boolean r3 = r15.isFeatureSupported(r3)
            if (r3 == 0) goto L75
            r3 = r0
            goto L76
        L75:
            r3 = r2
        L76:
            if (r3 == 0) goto L79
            goto L7b
        L79:
            r10 = r2
            goto L7c
        L7b:
            r10 = r0
        L7c:
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p494p5.MediaCodecInfo.m5008i(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean, boolean):tencent.p5.t");
    }

    /* renamed from: c */
    public DecoderReuseEvaluation m5014c(Format y0Var, Format y0Var2) {
        boolean z = false;
        int i = !C6958m0.m628a(y0Var.f22205l, y0Var2.f22205l) ? 8 : 0;
        if (this.f17017g) {
            if (y0Var.f22213t != y0Var2.f22213t) {
                i |= 1024;
            }
            if (!this.f17015e && !(y0Var.f22210q == y0Var2.f22210q && y0Var.f22211r == y0Var2.f22211r)) {
                i |= 512;
            }
            if (!C6958m0.m628a(y0Var.f22217x, y0Var2.f22217x)) {
                i |= 2048;
            }
            String str = this.f17011a;
            if (C6958m0.f26348d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str)) {
                z = true;
            }
            if (z && !y0Var.m2582c(y0Var2)) {
                i |= 2;
            }
            if (i == 0) {
                return new DecoderReuseEvaluation(this.f17011a, y0Var, y0Var2, y0Var.m2582c(y0Var2) ? 3 : 2, 0);
            }
        } else {
            if (y0Var.f22218y != y0Var2.f22218y) {
                i |= RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;
            }
            if (y0Var.f22219z != y0Var2.f22219z) {
                i |= RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST;
            }
            if (y0Var.f22188A != y0Var2.f22188A) {
                i |= 16384;
            }
            if (i == 0 && "audio/mp4a-latm".equals(this.f17012b)) {
                Pair<Integer, Integer> c = MediaCodecUtil.m4979c(y0Var);
                Pair<Integer, Integer> c2 = MediaCodecUtil.m4979c(y0Var2);
                if (!(c == null || c2 == null)) {
                    int intValue = ((Integer) c.first).intValue();
                    int intValue2 = ((Integer) c2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new DecoderReuseEvaluation(this.f17011a, y0Var, y0Var2, 3, 0);
                    }
                }
            }
            if (!y0Var.m2582c(y0Var2)) {
                i |= 32;
            }
            if ("audio/opus".equals(this.f17012b)) {
                i |= 2;
            }
            if (i == 0) {
                return new DecoderReuseEvaluation(this.f17011a, y0Var, y0Var2, 1, 0);
            }
        }
        return new DecoderReuseEvaluation(this.f17011a, y0Var, y0Var2, 0, i);
    }

    /* renamed from: d */
    public MediaCodecInfo.CodecProfileLevel[] m5013d() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17014d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0135 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m5012e(tencent.p679v4.Format r13) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p494p5.MediaCodecInfo.m5012e(tencent.v4.y0):boolean");
    }

    /* renamed from: f */
    public boolean m5011f(Format y0Var) {
        if (this.f17017g) {
            return this.f17015e;
        }
        Pair<Integer, Integer> c = MediaCodecUtil.m4979c(y0Var);
        return c != null && ((Integer) c.first).intValue() == 42;
    }

    /* renamed from: g */
    public boolean m5010g(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17014d;
        if (codecCapabilities == null) {
            m5009h("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m5009h("sizeAndRate.vCaps");
            return false;
        }
        if (!m5015b(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(this.f17011a) || !"mcv5a".equals(C6958m0.f26346b)) && m5015b(videoCapabilities, i2, i, d)) {
                    StringBuilder sb = new StringBuilder(69);
                    sb.append("sizeAndRate.rotated, ");
                    sb.append(i);
                    sb.append("x");
                    sb.append(i2);
                    sb.append("x");
                    sb.append(d);
                    String sb2 = sb.toString();
                    String str = this.f17011a;
                    String str2 = this.f17012b;
                    String str3 = C6958m0.f26349e;
                    StringBuilder R = outline.m3648R(outline.m3657I(str3, outline.m3657I(str2, outline.m3657I(str, outline.m3657I(sb2, 25)))), "AssumedSupport [", sb2, "] [", str);
                    outline.m3602s0(R, ", ", str2, "] [", str3);
                    R.append("]");
                    Log.d("MediaCodecInfo", R.toString());
                }
            }
            StringBuilder sb3 = new StringBuilder(69);
            sb3.append("sizeAndRate.support, ");
            sb3.append(i);
            sb3.append("x");
            sb3.append(i2);
            sb3.append("x");
            sb3.append(d);
            m5009h(sb3.toString());
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final void m5009h(String str) {
        String str2 = this.f17011a;
        String str3 = this.f17012b;
        String str4 = C6958m0.f26349e;
        StringBuilder R = outline.m3648R(outline.m3657I(str4, outline.m3657I(str3, outline.m3657I(str2, outline.m3657I(str, 20)))), "NoSupport [", str, "] [", str2);
        outline.m3602s0(R, ", ", str3, "] [", str4);
        R.append("]");
        Log.d("MediaCodecInfo", R.toString());
    }

    public String toString() {
        return this.f17011a;
    }
}
