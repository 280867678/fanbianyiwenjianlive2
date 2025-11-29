package com.google.android.exoplayer2.mediacodec;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SuppressLint({"InlinedApi"})
@TargetApi(16)
/* loaded from: classes.dex */
public final class MediaCodecUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f2422a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b  reason: collision with root package name */
    public static final f f2423b = new f();

    /* renamed from: c  reason: collision with root package name */
    public static final HashMap<b, List<e.j.a.a.n0.a>> f2424c = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    public static int f2429h = -1;

    /* renamed from: d  reason: collision with root package name */
    public static final SparseIntArray f2425d = new SparseIntArray();

    /* renamed from: e  reason: collision with root package name */
    public static final SparseIntArray f2426e = new SparseIntArray();

    /* renamed from: f  reason: collision with root package name */
    public static final Map<String, Integer> f2427f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public static final SparseIntArray f2428g = new SparseIntArray();

    /* loaded from: classes.dex */
    public static class DecoderQueryException extends Exception {
        public DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f2430a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f2431b;

        public b(String str, boolean z) {
            this.f2430a = str;
            this.f2431b = z;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.f2430a, bVar.f2430a) && this.f2431b == bVar.f2431b;
        }

        public int hashCode() {
            String str = this.f2430a;
            return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.f2431b ? 1231 : 1237);
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        int a();

        MediaCodecInfo a(int i2);

        boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean b();
    }

    /* loaded from: classes.dex */
    public static final class d implements c {
        public d() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public int a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean b() {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo a(int i2) {
            return MediaCodecList.getCodecInfoAt(i2);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "video/avc".equals(str);
        }
    }

    /* loaded from: classes.dex */
    public static final class f implements Comparator<e.j.a.a.n0.a> {
        public f() {
        }

        /* renamed from: a */
        public int compare(e.j.a.a.n0.a aVar, e.j.a.a.n0.a aVar2) {
            return a(aVar) - a(aVar2);
        }

        public static int a(e.j.a.a.n0.a aVar) {
            String str = aVar.f9788a;
            if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                return -1;
            }
            return (i0.f10860a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : 1;
        }
    }

    static {
        f2425d.put(66, 1);
        f2425d.put(77, 2);
        f2425d.put(88, 4);
        f2425d.put(100, 8);
        f2425d.put(110, 16);
        f2425d.put(122, 32);
        f2425d.put(244, 64);
        f2426e.put(10, 1);
        f2426e.put(11, 4);
        f2426e.put(12, 8);
        f2426e.put(13, 16);
        f2426e.put(20, 32);
        f2426e.put(21, 64);
        f2426e.put(22, 128);
        f2426e.put(30, 256);
        f2426e.put(31, 512);
        f2426e.put(32, 1024);
        f2426e.put(40, 2048);
        f2426e.put(41, 4096);
        f2426e.put(42, 8192);
        f2426e.put(50, 16384);
        f2426e.put(51, 32768);
        f2426e.put(52, 65536);
        f2427f.put("L30", 1);
        f2427f.put("L60", 4);
        f2427f.put("L63", 16);
        f2427f.put("L90", 64);
        f2427f.put("L93", 256);
        f2427f.put("L120", 1024);
        f2427f.put("L123", 4096);
        f2427f.put("L150", 16384);
        f2427f.put("L153", 65536);
        f2427f.put("L156", 262144);
        f2427f.put("L180", 1048576);
        f2427f.put("L183", 4194304);
        f2427f.put("L186", 16777216);
        f2427f.put("H30", 2);
        f2427f.put("H60", 8);
        f2427f.put("H63", 32);
        f2427f.put("H90", 128);
        f2427f.put("H93", 512);
        f2427f.put("H120", 2048);
        f2427f.put("H123", 8192);
        f2427f.put("H150", 32768);
        f2427f.put("H153", 131072);
        f2427f.put("H156", 524288);
        f2427f.put("H180", 2097152);
        f2427f.put("H183", 8388608);
        f2427f.put("H186", 33554432);
        f2428g.put(1, 1);
        f2428g.put(2, 2);
        f2428g.put(3, 3);
        f2428g.put(4, 4);
        f2428g.put(5, 5);
        f2428g.put(6, 6);
        f2428g.put(17, 17);
        f2428g.put(20, 20);
        f2428g.put(23, 23);
        f2428g.put(29, 29);
        f2428g.put(39, 39);
        f2428g.put(42, 42);
    }

    public static int a(int i2) {
        if (i2 == 1 || i2 == 2) {
            return 25344;
        }
        switch (i2) {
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
    public static e.j.a.a.n0.a a() throws DecoderQueryException {
        e.j.a.a.n0.a a2 = a("audio/raw", false);
        if (a2 == null) {
            return null;
        }
        return e.j.a.a.n0.a.d(a2.f9788a);
    }

    public static synchronized List<e.j.a.a.n0.a> b(String str, boolean z) throws DecoderQueryException {
        synchronized (MediaCodecUtil.class) {
            b bVar = new b(str, z);
            List<e.j.a.a.n0.a> list = f2424c.get(bVar);
            if (list != null) {
                return list;
            }
            c eVar = i0.f10860a >= 21 ? new e(z) : new d();
            ArrayList<e.j.a.a.n0.a> a2 = a(bVar, eVar, str);
            if (z && a2.isEmpty() && 21 <= i0.f10860a && i0.f10860a <= 23) {
                eVar = new d();
                a2 = a(bVar, eVar, str);
                if (!a2.isEmpty()) {
                    o.d("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + a2.get(0).f9788a);
                }
            }
            if ("audio/eac3-joc".equals(str)) {
                a2.addAll(a(new b("audio/eac3", bVar.f2431b), eVar, str));
            }
            a(str, a2);
            List<e.j.a.a.n0.a> unmodifiableList = Collections.unmodifiableList(a2);
            f2424c.put(bVar, unmodifiableList);
            return unmodifiableList;
        }
    }

    public static Pair<Integer, Integer> c(String str, String[] strArr) {
        int i2;
        if (strArr.length < 4) {
            o.d("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        Matcher matcher = f2422a.matcher(strArr[1]);
        if (!matcher.matches()) {
            o.d("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String group = matcher.group(1);
        if ("1".equals(group)) {
            i2 = 1;
        } else if ("2".equals(group)) {
            i2 = 2;
        } else {
            o.d("MediaCodecUtil", "Unknown HEVC profile string: " + group);
            return null;
        }
        Integer num = f2427f.get(strArr[3]);
        if (num != null) {
            return new Pair<>(Integer.valueOf(i2), num);
        }
        o.d("MediaCodecUtil", "Unknown HEVC level string: " + matcher.group(1));
        return null;
    }

    @TargetApi(21)
    /* loaded from: classes.dex */
    public static final class e implements c {

        /* renamed from: a  reason: collision with root package name */
        public final int f2432a;

        /* renamed from: b  reason: collision with root package name */
        public MediaCodecInfo[] f2433b;

        public e(boolean z) {
            this.f2432a = z ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public int a() {
            c();
            return this.f2433b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean b() {
            return true;
        }

        public final void c() {
            if (this.f2433b == null) {
                this.f2433b = new MediaCodecList(this.f2432a).getCodecInfos();
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo a(int i2) {
            c();
            return this.f2433b[i2];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported("secure-playback");
        }
    }

    @Nullable
    public static e.j.a.a.n0.a a(String str, boolean z) throws DecoderQueryException {
        List<e.j.a.a.n0.a> b2 = b(str, z);
        if (b2.isEmpty()) {
            return null;
        }
        return b2.get(0);
    }

    public static ArrayList<e.j.a.a.n0.a> a(b bVar, c cVar, String str) throws DecoderQueryException {
        Exception e2;
        c cVar2 = cVar;
        try {
            ArrayList<e.j.a.a.n0.a> arrayList = new ArrayList<>();
            String str2 = bVar.f2430a;
            int a2 = cVar.a();
            boolean b2 = cVar.b();
            int i2 = 0;
            while (i2 < a2) {
                MediaCodecInfo a3 = cVar2.a(i2);
                String name = a3.getName();
                if (a(a3, name, b2, str)) {
                    String[] supportedTypes = a3.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i3 = 0;
                    while (i3 < length) {
                        String str3 = supportedTypes[i3];
                        if (str3.equalsIgnoreCase(str2)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = a3.getCapabilitiesForType(str3);
                                boolean a4 = cVar2.a(str2, capabilitiesForType);
                                boolean a5 = a(name);
                                if (b2) {
                                    a2 = a2;
                                    try {
                                        if (bVar.f2431b != a4) {
                                        }
                                        arrayList.add(e.j.a.a.n0.a.a(name, str2, capabilitiesForType, a5, false));
                                    } catch (Exception e3) {
                                        e2 = e3;
                                        if (i0.f10860a > 23 || arrayList.isEmpty()) {
                                            o.b("MediaCodecUtil", "Failed to query codec " + name + " (" + str3 + ")");
                                            throw e2;
                                        }
                                        o.b("MediaCodecUtil", "Skipping codec " + name + " (failed to query capabilities)");
                                        i3++;
                                        cVar2 = cVar;
                                    }
                                } else {
                                    a2 = a2;
                                }
                                if (!b2 && !bVar.f2431b) {
                                    arrayList.add(e.j.a.a.n0.a.a(name, str2, capabilitiesForType, a5, false));
                                } else if (!b2 && a4) {
                                    arrayList.add(e.j.a.a.n0.a.a(name + ".secure", str2, capabilitiesForType, a5, true));
                                    return arrayList;
                                }
                            } catch (Exception e4) {
                                e2 = e4;
                                a2 = a2;
                            }
                        } else {
                            a2 = a2;
                        }
                        i3++;
                        cVar2 = cVar;
                    }
                    continue;
                }
                i2++;
                cVar2 = cVar;
            }
            return arrayList;
        } catch (Exception e5) {
            throw new DecoderQueryException(e5);
        }
    }

    public static int b() throws DecoderQueryException {
        if (f2429h == -1) {
            int i2 = 0;
            e.j.a.a.n0.a a2 = a("video/avc", false);
            if (a2 != null) {
                MediaCodecInfo.CodecProfileLevel[] a3 = a2.a();
                int length = a3.length;
                int i3 = 0;
                while (i2 < length) {
                    i3 = Math.max(a(a3[i2].level), i3);
                    i2++;
                }
                i2 = Math.max(i3, i0.f10860a >= 21 ? 345600 : 172800);
            }
            f2429h = i2;
        }
        return f2429h;
    }

    public static boolean a(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        if (i0.f10860a < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i0.f10860a < 18 && "OMX.SEC.MP3.Decoder".equals(str)) {
            return false;
        }
        if ("OMX.SEC.mp3.dec".equals(str) && (i0.f10863d.startsWith("GT-I9152") || i0.f10863d.startsWith("GT-I9515") || i0.f10863d.startsWith("GT-P5220") || i0.f10863d.startsWith("GT-S7580") || i0.f10863d.startsWith("SM-G350") || i0.f10863d.startsWith("SM-G386") || i0.f10863d.startsWith("SM-T231") || i0.f10863d.startsWith("SM-T530"))) {
            return false;
        }
        if ("OMX.brcm.audio.mp3.decoder".equals(str) && (i0.f10863d.startsWith("GT-I9152") || i0.f10863d.startsWith("GT-S7580") || i0.f10863d.startsWith("SM-G350"))) {
            return false;
        }
        if (i0.f10860a < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str) && ("a70".equals(i0.f10861b) || ("Xiaomi".equals(i0.f10862c) && i0.f10861b.startsWith("HM")))) {
            return false;
        }
        if (i0.f10860a == 16 && "OMX.qcom.audio.decoder.mp3".equals(str) && ("dlxu".equals(i0.f10861b) || "protou".equals(i0.f10861b) || "ville".equals(i0.f10861b) || "villeplus".equals(i0.f10861b) || "villec2".equals(i0.f10861b) || i0.f10861b.startsWith("gee") || "C6602".equals(i0.f10861b) || "C6603".equals(i0.f10861b) || "C6606".equals(i0.f10861b) || "C6616".equals(i0.f10861b) || "L36h".equals(i0.f10861b) || "SO-02E".equals(i0.f10861b))) {
            return false;
        }
        if (i0.f10860a == 16 && "OMX.qcom.audio.decoder.aac".equals(str) && ("C1504".equals(i0.f10861b) || "C1505".equals(i0.f10861b) || "C1604".equals(i0.f10861b) || "C1605".equals(i0.f10861b))) {
            return false;
        }
        if (i0.f10860a < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(i0.f10862c) && (i0.f10861b.startsWith("zeroflte") || i0.f10861b.startsWith("zerolte") || i0.f10861b.startsWith("zenlte") || "SC-05G".equals(i0.f10861b) || "marinelteatt".equals(i0.f10861b) || "404SC".equals(i0.f10861b) || "SC-04G".equals(i0.f10861b) || "SCV31".equals(i0.f10861b)))) {
            return false;
        }
        if (i0.f10860a <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(i0.f10862c) && (i0.f10861b.startsWith("d2") || i0.f10861b.startsWith("serrano") || i0.f10861b.startsWith("jflte") || i0.f10861b.startsWith("santos") || i0.f10861b.startsWith("t0"))) {
            return false;
        }
        if (i0.f10860a > 19 || !i0.f10861b.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(str)) {
            return !"audio/eac3-joc".equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        if (r3.equals("hev1") != false) goto L_0x004c;
     */
    @android.support.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> b(java.lang.String r10) {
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
            android.util.Pair r10 = a(r10, r1)
            return r10
        L_0x005c:
            android.util.Pair r10 = b(r10, r1)
            return r10
        L_0x0061:
            android.util.Pair r10 = c(r10, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.b(java.lang.String):android.util.Pair");
    }

    public static Pair<Integer, Integer> b(String str, String[] strArr) {
        Integer num;
        Integer num2;
        if (strArr.length < 2) {
            o.d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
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
                o.d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                return null;
            }
            int i2 = f2425d.get(num2.intValue(), -1);
            if (i2 == -1) {
                o.d("MediaCodecUtil", "Unknown AVC profile: " + num2);
                return null;
            }
            int i3 = f2426e.get(num.intValue(), -1);
            if (i3 != -1) {
                return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i3));
            }
            o.d("MediaCodecUtil", "Unknown AVC level: " + num);
            return null;
        } catch (NumberFormatException unused) {
            o.d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    public static void a(String str, List<e.j.a.a.n0.a> list) {
        if ("audio/raw".equals(str)) {
            Collections.sort(list, f2423b);
        }
    }

    public static boolean a(String str) {
        return i0.f10860a <= 22 && ("ODROID-XU3".equals(i0.f10863d) || "Nexus 10".equals(i0.f10863d)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str));
    }

    @Nullable
    public static Pair<Integer, Integer> a(String str, String[] strArr) {
        if (strArr.length != 3) {
            o.d("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(r.a(Integer.parseInt(strArr[1], 16)))) {
                int i2 = f2428g.get(Integer.parseInt(strArr[2]), -1);
                if (i2 != -1) {
                    return new Pair<>(Integer.valueOf(i2), 0);
                }
            }
        } catch (NumberFormatException unused) {
            o.d("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }
}
