package com.google.android.exoplayer2.mediacodec;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

@SuppressLint({"InlinedApi"})
@TargetApi(16)
/* loaded from: classes.dex */
public final class MediaCodecUtil {

    /* renamed from: a */
    public static final Pattern f3409a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b */
    public static final C1450f f3410b = new C1450f();

    /* renamed from: c */
    public static final HashMap<C1446b, List<MediaCodecInfo>> f3411c = new HashMap<>();

    /* renamed from: h */
    public static int f3416h = -1;

    /* renamed from: d */
    public static final SparseIntArray f3412d = new SparseIntArray();

    /* renamed from: e */
    public static final SparseIntArray f3413e = new SparseIntArray();

    /* renamed from: f */
    public static final Map<String, Integer> f3414f = new HashMap();

    /* renamed from: g */
    public static final SparseIntArray f3415g = new SparseIntArray();

    /* loaded from: classes.dex */
    public static class DecoderQueryException extends Exception {
        public DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$b */
    /* loaded from: classes.dex */
    public static final class C1446b {

        /* renamed from: a */
        public final String f3417a;

        /* renamed from: b */
        public final boolean f3418b;

        public C1446b(String str, boolean z) {
            this.f3417a = str;
            this.f3418b = z;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != C1446b.class) {
                return false;
            }
            C1446b bVar = (C1446b) obj;
            return TextUtils.equals(this.f3417a, bVar.f3417a) && this.f3418b == bVar.f3418b;
        }

        public int hashCode() {
            String str = this.f3417a;
            return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.f3418b ? 1231 : 1237);
        }
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$c */
    /* loaded from: classes.dex */
    public interface AbstractC1447c {
        /* renamed from: a */
        int mo19129a();

        /* renamed from: a */
        android.media.MediaCodecInfo mo19128a(int i);

        /* renamed from: a */
        boolean mo19127a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: b */
        boolean mo19126b();
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$d */
    /* loaded from: classes.dex */
    public static final class C1448d implements AbstractC1447c {
        public C1448d() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC1447c
        /* renamed from: a */
        public int mo19129a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC1447c
        /* renamed from: b */
        public boolean mo19126b() {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC1447c
        /* renamed from: a */
        public android.media.MediaCodecInfo mo19128a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC1447c
        /* renamed from: a */
        public boolean mo19127a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "video/avc".equals(str);
        }
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$f */
    /* loaded from: classes.dex */
    public static final class C1450f implements Comparator<p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo> {
        public C1450f() {
        }

        /* renamed from: a */
        public int compare(p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo aVar, p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo aVar2) {
            return m19124a(aVar) - m19124a(aVar2);
        }

        /* renamed from: a */
        public static int m19124a(p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo aVar) {
            String str = aVar.f14808a;
            if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                return -1;
            }
            return (C4643i0.f16423a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : 1;
        }
    }

    static {
        f3412d.put(66, 1);
        f3412d.put(77, 2);
        f3412d.put(88, 4);
        f3412d.put(100, 8);
        f3412d.put(110, 16);
        f3412d.put(122, 32);
        f3412d.put(244, 64);
        f3413e.put(10, 1);
        f3413e.put(11, 4);
        f3413e.put(12, 8);
        f3413e.put(13, 16);
        f3413e.put(20, 32);
        f3413e.put(21, 64);
        f3413e.put(22, 128);
        f3413e.put(30, 256);
        f3413e.put(31, 512);
        f3413e.put(32, 1024);
        f3413e.put(40, 2048);
        f3413e.put(41, 4096);
        f3413e.put(42, 8192);
        f3413e.put(50, 16384);
        f3413e.put(51, 32768);
        f3413e.put(52, 65536);
        f3414f.put("L30", 1);
        f3414f.put("L60", 4);
        f3414f.put("L63", 16);
        f3414f.put("L90", 64);
        f3414f.put("L93", 256);
        f3414f.put("L120", 1024);
        f3414f.put("L123", 4096);
        f3414f.put("L150", 16384);
        f3414f.put("L153", 65536);
        f3414f.put("L156", 262144);
        f3414f.put("L180", 1048576);
        f3414f.put("L183", 4194304);
        f3414f.put("L186", 16777216);
        f3414f.put("H30", 2);
        f3414f.put("H60", 8);
        f3414f.put("H63", 32);
        f3414f.put("H90", 128);
        f3414f.put("H93", 512);
        f3414f.put("H120", 2048);
        f3414f.put("H123", 8192);
        f3414f.put("H150", 32768);
        f3414f.put("H153", 131072);
        f3414f.put("H156", 524288);
        f3414f.put("H180", 2097152);
        f3414f.put("H183", 8388608);
        f3414f.put("H186", 33554432);
        f3415g.put(1, 1);
        f3415g.put(2, 2);
        f3415g.put(3, 3);
        f3415g.put(4, 4);
        f3415g.put(5, 5);
        f3415g.put(6, 6);
        f3415g.put(17, 17);
        f3415g.put(20, 20);
        f3415g.put(23, 23);
        f3415g.put(29, 29);
        f3415g.put(39, 39);
        f3415g.put(42, 42);
    }

    /* renamed from: a */
    public static int m19141a(int i) {
        if (i == 1 || i == 2) {
            return 25344;
        }
        switch (i) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            default:
                return -1;
        }
    }

    @Nullable
    /* renamed from: a */
    public static p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo m19142a() throws DecoderQueryException {
        p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo a = m19136a("audio/raw", false);
        if (a == null) {
            return null;
        }
        return p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo.m7769d(a.f14808a);
    }

    /* renamed from: b */
    public static synchronized List<p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo> m19132b(String str, boolean z) throws DecoderQueryException {
        synchronized (MediaCodecUtil.class) {
            C1446b bVar = new C1446b(str, z);
            List<p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo> list = f3411c.get(bVar);
            if (list != null) {
                return list;
            }
            AbstractC1447c eVar = C4643i0.f16423a >= 21 ? new C1449e(z) : new C1448d();
            ArrayList<p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo> a = m19139a(bVar, eVar, str);
            if (z && a.isEmpty() && 21 <= C4643i0.f16423a && C4643i0.f16423a <= 23) {
                eVar = new C1448d();
                a = m19139a(bVar, eVar, str);
                if (!a.isEmpty()) {
                    C4646o.m6182d("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + a.get(0).f14808a);
                }
            }
            if ("audio/eac3-joc".equals(str)) {
                a.addAll(m19139a(new C1446b("audio/eac3", bVar.f3418b), eVar, str));
            }
            m19137a(str, a);
            List<p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo> unmodifiableList = Collections.unmodifiableList(a);
            f3411c.put(bVar, unmodifiableList);
            return unmodifiableList;
        }
    }

    /* renamed from: c */
    public static Pair<Integer, Integer> m19130c(String str, String[] strArr) {
        int i;
        if (strArr.length < 4) {
            C4646o.m6182d("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        Matcher matcher = f3409a.matcher(strArr[1]);
        if (!matcher.matches()) {
            C4646o.m6182d("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String group = matcher.group(1);
        if ("1".equals(group)) {
            i = 1;
        } else if ("2".equals(group)) {
            i = 2;
        } else {
            C4646o.m6182d("MediaCodecUtil", "Unknown HEVC profile string: " + group);
            return null;
        }
        Integer num = f3414f.get(strArr[3]);
        if (num != null) {
            return new Pair<>(Integer.valueOf(i), num);
        }
        C4646o.m6182d("MediaCodecUtil", "Unknown HEVC level string: " + matcher.group(1));
        return null;
    }

    @TargetApi(21)
    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$e */
    /* loaded from: classes.dex */
    public static final class C1449e implements AbstractC1447c {

        /* renamed from: a */
        public final int f3419a;

        /* renamed from: b */
        public android.media.MediaCodecInfo[] f3420b;

        public C1449e(boolean z) {
            this.f3419a = z ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC1447c
        /* renamed from: a */
        public int mo19129a() {
            m19125c();
            return this.f3420b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC1447c
        /* renamed from: b */
        public boolean mo19126b() {
            return true;
        }

        /* renamed from: c */
        public final void m19125c() {
            if (this.f3420b == null) {
                this.f3420b = new MediaCodecList(this.f3419a).getCodecInfos();
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC1447c
        /* renamed from: a */
        public android.media.MediaCodecInfo mo19128a(int i) {
            m19125c();
            return this.f3420b[i];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC1447c
        /* renamed from: a */
        public boolean mo19127a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported("secure-playback");
        }
    }

    @Nullable
    /* renamed from: a */
    public static p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo m19136a(String str, boolean z) throws DecoderQueryException {
        List<p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo> b = m19132b(str, z);
        if (b.isEmpty()) {
            return null;
        }
        return b.get(0);
    }

    /* renamed from: a */
    public static ArrayList<p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo> m19139a(C1446b bVar, AbstractC1447c cVar, String str) throws DecoderQueryException {
        Exception e;
        AbstractC1447c cVar2 = cVar;
        try {
            ArrayList<p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo> arrayList = new ArrayList<>();
            String str2 = bVar.f3417a;
            int a = cVar.mo19129a();
            boolean b = cVar.mo19126b();
            int i = 0;
            while (i < a) {
                android.media.MediaCodecInfo a2 = cVar2.mo19128a(i);
                String name = a2.getName();
                if (m19140a(a2, name, b, str)) {
                    String[] supportedTypes = a2.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i2 = 0;
                    while (i2 < length) {
                        String str3 = supportedTypes[i2];
                        if (str3.equalsIgnoreCase(str2)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = a2.getCapabilitiesForType(str3);
                                boolean a3 = cVar2.mo19127a(str2, capabilitiesForType);
                                boolean a4 = m19138a(name);
                                if (b) {
                                    a = a;
                                    try {
                                        if (bVar.f3418b != a3) {
                                        }
                                        arrayList.add(p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo.m7777a(name, str2, capabilitiesForType, a4, false));
                                    } catch (Exception e2) {
                                        e = e2;
                                        if (C4643i0.f16423a > 23 || arrayList.isEmpty()) {
                                            C4646o.m6185b("MediaCodecUtil", "Failed to query codec " + name + " (" + str3 + ")");
                                            throw e;
                                        }
                                        C4646o.m6185b("MediaCodecUtil", "Skipping codec " + name + " (failed to query capabilities)");
                                        i2++;
                                        cVar2 = cVar;
                                    }
                                } else {
                                    a = a;
                                }
                                if (!b && !bVar.f3418b) {
                                    arrayList.add(p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo.m7777a(name, str2, capabilitiesForType, a4, false));
                                } else if (!b && a3) {
                                    arrayList.add(p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo.m7777a(name + ".secure", str2, capabilitiesForType, a4, true));
                                    return arrayList;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                a = a;
                            }
                        } else {
                            a = a;
                        }
                        i2++;
                        cVar2 = cVar;
                    }
                    continue;
                }
                i++;
                cVar2 = cVar;
            }
            return arrayList;
        } catch (Exception e4) {
            throw new DecoderQueryException(e4);
        }
    }

    /* renamed from: b */
    public static int m19134b() throws DecoderQueryException {
        if (f3416h == -1) {
            int i = 0;
            p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo a = m19136a("video/avc", false);
            if (a != null) {
                MediaCodecInfo.CodecProfileLevel[] a2 = a.m7787a();
                int length = a2.length;
                int i2 = 0;
                while (i < length) {
                    i2 = Math.max(m19141a(a2[i].level), i2);
                    i++;
                }
                i = Math.max(i2, C4643i0.f16423a >= 21 ? 345600 : 172800);
            }
            f3416h = i;
        }
        return f3416h;
    }

    /* renamed from: a */
    public static boolean m19140a(android.media.MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        if (C4643i0.f16423a < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (C4643i0.f16423a < 18 && "OMX.SEC.MP3.Decoder".equals(str)) {
            return false;
        }
        if ("OMX.SEC.mp3.dec".equals(str) && (C4643i0.f16426d.startsWith("GT-I9152") || C4643i0.f16426d.startsWith("GT-I9515") || C4643i0.f16426d.startsWith("GT-P5220") || C4643i0.f16426d.startsWith("GT-S7580") || C4643i0.f16426d.startsWith("SM-G350") || C4643i0.f16426d.startsWith("SM-G386") || C4643i0.f16426d.startsWith("SM-T231") || C4643i0.f16426d.startsWith("SM-T530"))) {
            return false;
        }
        if ("OMX.brcm.audio.mp3.decoder".equals(str) && (C4643i0.f16426d.startsWith("GT-I9152") || C4643i0.f16426d.startsWith("GT-S7580") || C4643i0.f16426d.startsWith("SM-G350"))) {
            return false;
        }
        if (C4643i0.f16423a < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str) && ("a70".equals(C4643i0.f16424b) || ("Xiaomi".equals(C4643i0.f16425c) && C4643i0.f16424b.startsWith("HM")))) {
            return false;
        }
        if (C4643i0.f16423a == 16 && "OMX.qcom.audio.decoder.mp3".equals(str) && ("dlxu".equals(C4643i0.f16424b) || "protou".equals(C4643i0.f16424b) || "ville".equals(C4643i0.f16424b) || "villeplus".equals(C4643i0.f16424b) || "villec2".equals(C4643i0.f16424b) || C4643i0.f16424b.startsWith("gee") || "C6602".equals(C4643i0.f16424b) || "C6603".equals(C4643i0.f16424b) || "C6606".equals(C4643i0.f16424b) || "C6616".equals(C4643i0.f16424b) || "L36h".equals(C4643i0.f16424b) || "SO-02E".equals(C4643i0.f16424b))) {
            return false;
        }
        if (C4643i0.f16423a == 16 && "OMX.qcom.audio.decoder.aac".equals(str) && ("C1504".equals(C4643i0.f16424b) || "C1505".equals(C4643i0.f16424b) || "C1604".equals(C4643i0.f16424b) || "C1605".equals(C4643i0.f16424b))) {
            return false;
        }
        if (C4643i0.f16423a < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C4643i0.f16425c) && (C4643i0.f16424b.startsWith("zeroflte") || C4643i0.f16424b.startsWith("zerolte") || C4643i0.f16424b.startsWith("zenlte") || "SC-05G".equals(C4643i0.f16424b) || "marinelteatt".equals(C4643i0.f16424b) || "404SC".equals(C4643i0.f16424b) || "SC-04G".equals(C4643i0.f16424b) || "SCV31".equals(C4643i0.f16424b)))) {
            return false;
        }
        if (C4643i0.f16423a <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C4643i0.f16425c) && (C4643i0.f16424b.startsWith("d2") || C4643i0.f16424b.startsWith("serrano") || C4643i0.f16424b.startsWith("jflte") || C4643i0.f16424b.startsWith("santos") || C4643i0.f16424b.startsWith("t0"))) {
            return false;
        }
        if (C4643i0.f16423a > 19 || !C4643i0.f16424b.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(str)) {
            return !"audio/eac3-joc".equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        if (r3.equals("hev1") != false) goto L_0x004c;
     */
    @android.support.annotation.Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> m19133b(java.lang.String r10) {
        /*
            r0 = 0
            if (r10 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.String r1 = "\\."
            java.lang.String[] r1 = r10.split(r1)
            r2 = 0
            r3 = r1[r2]
            r4 = -1
            int r5 = r3.hashCode()
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            switch(r5) {
                case 3006243: goto L_0x0041;
                case 3006244: goto L_0x0037;
                case 3199032: goto L_0x002e;
                case 3214780: goto L_0x0024;
                case 3356560: goto L_0x001a;
                default: goto L_0x0019;
            }
        L_0x0019:
            goto L_0x004b
        L_0x001a:
            java.lang.String r2 = "mp4a"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x004b
            r2 = 4
            goto L_0x004c
        L_0x0024:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x004b
            r2 = 1
            goto L_0x004c
        L_0x002e:
            java.lang.String r5 = "hev1"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x004b
            goto L_0x004c
        L_0x0037:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x004b
            r2 = 3
            goto L_0x004c
        L_0x0041:
            java.lang.String r2 = "avc1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x004b
            r2 = 2
            goto L_0x004c
        L_0x004b:
            r2 = -1
        L_0x004c:
            if (r2 == 0) goto L_0x0061
            if (r2 == r9) goto L_0x0061
            if (r2 == r8) goto L_0x005c
            if (r2 == r7) goto L_0x005c
            if (r2 == r6) goto L_0x0057
            return r0
        L_0x0057:
            android.util.Pair r10 = m19135a(r10, r1)
            return r10
        L_0x005c:
            android.util.Pair r10 = m19131b(r10, r1)
            return r10
        L_0x0061:
            android.util.Pair r10 = m19130c(r10, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.m19133b(java.lang.String):android.util.Pair");
    }

    /* renamed from: b */
    public static Pair<Integer, Integer> m19131b(String str, String[] strArr) {
        Integer num;
        Integer num2;
        if (strArr.length < 2) {
            C4646o.m6182d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                num2 = Integer.valueOf(Integer.parseInt(strArr[1].substring(0, 2), 16));
                num = Integer.valueOf(Integer.parseInt(strArr[1].substring(4), 16));
            } else if (strArr.length >= 3) {
                num2 = Integer.valueOf(Integer.parseInt(strArr[1]));
                num = Integer.valueOf(Integer.parseInt(strArr[2]));
            } else {
                C4646o.m6182d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                return null;
            }
            int i = f3412d.get(num2.intValue(), -1);
            if (i == -1) {
                C4646o.m6182d("MediaCodecUtil", "Unknown AVC profile: " + num2);
                return null;
            }
            int i2 = f3413e.get(num.intValue(), -1);
            if (i2 != -1) {
                return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
            }
            C4646o.m6182d("MediaCodecUtil", "Unknown AVC level: " + num);
            return null;
        } catch (NumberFormatException unused) {
            C4646o.m6182d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* renamed from: a */
    public static void m19137a(String str, List<p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo> list) {
        if ("audio/raw".equals(str)) {
            Collections.sort(list, f3410b);
        }
    }

    /* renamed from: a */
    public static boolean m19138a(String str) {
        return C4643i0.f16423a <= 22 && ("ODROID-XU3".equals(C4643i0.f16426d) || "Nexus 10".equals(C4643i0.f16426d)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str));
    }

    @Nullable
    /* renamed from: a */
    public static Pair<Integer, Integer> m19135a(String str, String[] strArr) {
        if (strArr.length != 3) {
            C4646o.m6182d("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(MimeTypes.m6174a(Integer.parseInt(strArr[1], 16)))) {
                int i = f3415g.get(Integer.parseInt(strArr[2]), -1);
                if (i != -1) {
                    return new Pair<>(Integer.valueOf(i), 0);
                }
            }
        } catch (NumberFormatException unused) {
            C4646o.m6182d("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }
}
