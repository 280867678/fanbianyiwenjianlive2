package com.google.android.exoplayer2.mediacodec;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SuppressLint({"InlinedApi"})
@TargetApi(16)
/* loaded from: classes.dex */
public final class MediaCodecUtil {

    /* renamed from: a */
    private static final String f15366a = "MediaCodecUtil";

    /* renamed from: c */
    private static final String f15368c = "OMX.MTK.AUDIO.DECODER.RAW";

    /* renamed from: i */
    private static final String f15374i = "avc1";

    /* renamed from: j */
    private static final String f15375j = "avc2";

    /* renamed from: l */
    private static final String f15377l = "hev1";

    /* renamed from: m */
    private static final String f15378m = "hvc1";

    /* renamed from: b */
    private static final String f15367b = "OMX.google.raw.decoder";

    /* renamed from: d */
    private static final MediaCodecInfo f15369d = MediaCodecInfo.m22565a(f15367b);

    /* renamed from: e */
    private static final Pattern f15370e = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: f */
    private static final HashMap<C2215a, List<MediaCodecInfo>> f15371f = new HashMap<>();

    /* renamed from: n */
    private static int f15379n = -1;

    /* renamed from: g */
    private static final SparseIntArray f15372g = new SparseIntArray();

    /* renamed from: h */
    private static final SparseIntArray f15373h = new SparseIntArray();

    /* renamed from: k */
    private static final Map<String, Integer> f15376k = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$b */
    /* loaded from: classes.dex */
    public interface AbstractC2216b {
        /* renamed from: a */
        int mo22576a();

        /* renamed from: a */
        MediaCodecInfo mo22575a(int i);

        /* renamed from: a */
        boolean mo22574a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: b */
        boolean mo22573b();
    }

    /* renamed from: a */
    private static int m22588a(int i) {
        switch (i) {
            case 1:
                return 25344;
            case 2:
                return 25344;
            case 8:
                return 101376;
            case 16:
                return 101376;
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
                return 414720;
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
                return 2097152;
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
                return 9437184;
            case 65536:
                return 9437184;
            default:
                return -1;
        }
    }

    /* loaded from: classes.dex */
    public static class DecoderQueryException extends Exception {
        private DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    static {
        f15372g.put(66, 1);
        f15372g.put(77, 2);
        f15372g.put(88, 4);
        f15372g.put(100, 8);
        f15373h.put(10, 1);
        f15373h.put(11, 4);
        f15373h.put(12, 8);
        f15373h.put(13, 16);
        f15373h.put(20, 32);
        f15373h.put(21, 64);
        f15373h.put(22, 128);
        f15373h.put(30, 256);
        f15373h.put(31, 512);
        f15373h.put(32, 1024);
        f15373h.put(40, 2048);
        f15373h.put(41, 4096);
        f15373h.put(42, 8192);
        f15373h.put(50, 16384);
        f15373h.put(51, 32768);
        f15373h.put(52, 65536);
        f15376k.put("L30", 1);
        f15376k.put("L60", 4);
        f15376k.put("L63", 16);
        f15376k.put("L90", 64);
        f15376k.put("L93", 256);
        f15376k.put("L120", 1024);
        f15376k.put("L123", 4096);
        f15376k.put("L150", 16384);
        f15376k.put("L153", 65536);
        f15376k.put("L156", 262144);
        f15376k.put("L180", 1048576);
        f15376k.put("L183", 4194304);
        f15376k.put("L186", 16777216);
        f15376k.put("H30", 2);
        f15376k.put("H60", 8);
        f15376k.put("H63", 32);
        f15376k.put("H90", 128);
        f15376k.put("H93", 512);
        f15376k.put("H120", 2048);
        f15376k.put("H123", 8192);
        f15376k.put("H150", 32768);
        f15376k.put("H153", 131072);
        f15376k.put("H156", 524288);
        f15376k.put("H180", 2097152);
        f15376k.put("H183", 8388608);
        f15376k.put("H186", 33554432);
    }

    private MediaCodecUtil() {
    }

    /* renamed from: a */
    public static void m22584a(String str, boolean z) {
        try {
            m22577c(str, z);
        } catch (DecoderQueryException e) {
            Log.e(f15366a, "Codec warming failed", e);
        }
    }

    /* renamed from: a */
    public static MediaCodecInfo m22589a() {
        return f15369d;
    }

    @Nullable
    /* renamed from: b */
    public static MediaCodecInfo m22579b(String str, boolean z) throws DecoderQueryException {
        List<MediaCodecInfo> c = m22577c(str, z);
        if (c.isEmpty()) {
            return null;
        }
        return c.get(0);
    }

    /* renamed from: c */
    public static synchronized List<MediaCodecInfo> m22577c(String str, boolean z) throws DecoderQueryException {
        synchronized (MediaCodecUtil.class) {
            C2215a aVar = new C2215a(str, z);
            List<MediaCodecInfo> list = f15371f.get(aVar);
            if (list != null) {
                return list;
            }
            AbstractC2216b dVar = C2493ab.f18334a >= 21 ? new C2218d(z) : new C2217c();
            ArrayList<MediaCodecInfo> a = m22586a(aVar, dVar, str);
            if (z && a.isEmpty() && 21 <= C2493ab.f18334a && C2493ab.f18334a <= 23) {
                dVar = new C2217c();
                a = m22586a(aVar, dVar, str);
                if (!a.isEmpty()) {
                    Log.w(f15366a, "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + a.get(0).f15386c);
                }
            }
            if (MimeTypes.f18390B.equals(str)) {
                a.addAll(m22586a(new C2215a(MimeTypes.f18389A, aVar.f15381b), dVar, str));
            }
            m22582a(a);
            List<MediaCodecInfo> unmodifiableList = Collections.unmodifiableList(a);
            f15371f.put(aVar, unmodifiableList);
            return unmodifiableList;
        }
    }

    /* renamed from: b */
    public static int m22581b() throws DecoderQueryException {
        if (f15379n == -1) {
            int i = 0;
            MediaCodecInfo b = m22579b(MimeTypes.f18434h, false);
            if (b != null) {
                MediaCodecInfo.CodecProfileLevel[] a = b.m22571a();
                int length = a.length;
                int i2 = 0;
                while (i < length) {
                    i2 = Math.max(m22588a(a[i].level), i2);
                    i++;
                }
                i = Math.max(i2, C2493ab.f18334a >= 21 ? 345600 : 172800);
            }
            f15379n = i;
        }
        return f15379n;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
        if (r3.equals(com.google.android.exoplayer2.mediacodec.MediaCodecUtil.f15377l) != false) goto L_0x003e;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> m22585a(java.lang.String r6) {
        /*
            r0 = 0
            if (r6 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.String r1 = "\\."
            java.lang.String[] r1 = r6.split(r1)
            r2 = 0
            r3 = r1[r2]
            r4 = -1
            int r5 = r3.hashCode()
            switch(r5) {
                case 3006243: goto L_0x0033;
                case 3006244: goto L_0x0029;
                case 3199032: goto L_0x0020;
                case 3214780: goto L_0x0016;
                default: goto L_0x0015;
            }
        L_0x0015:
            goto L_0x003d
        L_0x0016:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x003d
            r2 = 1
            goto L_0x003e
        L_0x0020:
            java.lang.String r5 = "hev1"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x003d
            goto L_0x003e
        L_0x0029:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x003d
            r2 = 3
            goto L_0x003e
        L_0x0033:
            java.lang.String r2 = "avc1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x003d
            r2 = 2
            goto L_0x003e
        L_0x003d:
            r2 = -1
        L_0x003e:
            switch(r2) {
                case 0: goto L_0x0047;
                case 1: goto L_0x0047;
                case 2: goto L_0x0042;
                case 3: goto L_0x0042;
                default: goto L_0x0041;
            }
        L_0x0041:
            return r0
        L_0x0042:
            android.util.Pair r6 = m22578b(r6, r1)
            return r6
        L_0x0047:
            android.util.Pair r6 = m22583a(r6, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.m22585a(java.lang.String):android.util.Pair");
    }

    /* renamed from: a */
    private static ArrayList<MediaCodecInfo> m22586a(C2215a aVar, AbstractC2216b bVar, String str) throws DecoderQueryException {
        Exception e;
        AbstractC2216b bVar2 = bVar;
        try {
            ArrayList<MediaCodecInfo> arrayList = new ArrayList<>();
            String str2 = aVar.f15380a;
            int a = bVar.mo22576a();
            boolean b = bVar.mo22573b();
            int i = 0;
            while (i < a) {
                MediaCodecInfo a2 = bVar2.mo22575a(i);
                String name = a2.getName();
                if (m22587a(a2, name, b, str)) {
                    String[] supportedTypes = a2.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i2 = 0;
                    while (i2 < length) {
                        String str3 = supportedTypes[i2];
                        if (str3.equalsIgnoreCase(str2)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = a2.getCapabilitiesForType(str3);
                                boolean a3 = bVar2.mo22574a(str2, capabilitiesForType);
                                boolean b2 = m22580b(name);
                                if (b) {
                                    a = a;
                                    try {
                                        if (aVar.f15381b != a3) {
                                        }
                                        arrayList.add(MediaCodecInfo.m22562a(name, str2, capabilitiesForType, b2, false));
                                    } catch (Exception e2) {
                                        e = e2;
                                        if (C2493ab.f18334a > 23 || arrayList.isEmpty()) {
                                            Log.e(f15366a, "Failed to query codec " + name + " (" + str3 + ")");
                                            throw e;
                                        }
                                        Log.e(f15366a, "Skipping codec " + name + " (failed to query capabilities)");
                                        i2++;
                                        bVar2 = bVar;
                                    }
                                } else {
                                    a = a;
                                }
                                if (!b && !aVar.f15381b) {
                                    arrayList.add(MediaCodecInfo.m22562a(name, str2, capabilitiesForType, b2, false));
                                } else if (!b && a3) {
                                    arrayList.add(MediaCodecInfo.m22562a(name + ".secure", str2, capabilitiesForType, b2, true));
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
                        bVar2 = bVar;
                    }
                    continue;
                }
                i++;
                bVar2 = bVar;
            }
            return arrayList;
        } catch (Exception e4) {
            throw new DecoderQueryException(e4);
        }
    }

    /* renamed from: a */
    private static boolean m22587a(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        if (C2493ab.f18334a < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (C2493ab.f18334a < 18 && "OMX.SEC.MP3.Decoder".equals(str)) {
            return false;
        }
        if (C2493ab.f18334a < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str) && ("a70".equals(C2493ab.f18335b) || ("Xiaomi".equals(C2493ab.f18336c) && C2493ab.f18335b.startsWith("HM")))) {
            return false;
        }
        if (C2493ab.f18334a == 16 && "OMX.qcom.audio.decoder.mp3".equals(str) && ("dlxu".equals(C2493ab.f18335b) || "protou".equals(C2493ab.f18335b) || "ville".equals(C2493ab.f18335b) || "villeplus".equals(C2493ab.f18335b) || "villec2".equals(C2493ab.f18335b) || C2493ab.f18335b.startsWith("gee") || "C6602".equals(C2493ab.f18335b) || "C6603".equals(C2493ab.f18335b) || "C6606".equals(C2493ab.f18335b) || "C6616".equals(C2493ab.f18335b) || "L36h".equals(C2493ab.f18335b) || "SO-02E".equals(C2493ab.f18335b))) {
            return false;
        }
        if (C2493ab.f18334a == 16 && "OMX.qcom.audio.decoder.aac".equals(str) && ("C1504".equals(C2493ab.f18335b) || "C1505".equals(C2493ab.f18335b) || "C1604".equals(C2493ab.f18335b) || "C1605".equals(C2493ab.f18335b))) {
            return false;
        }
        if (C2493ab.f18334a < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C2493ab.f18336c) && (C2493ab.f18335b.startsWith("zeroflte") || C2493ab.f18335b.startsWith("zerolte") || C2493ab.f18335b.startsWith("zenlte") || "SC-05G".equals(C2493ab.f18335b) || "marinelteatt".equals(C2493ab.f18335b) || "404SC".equals(C2493ab.f18335b) || "SC-04G".equals(C2493ab.f18335b) || "SCV31".equals(C2493ab.f18335b)))) {
            return false;
        }
        if (C2493ab.f18334a <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C2493ab.f18336c) && (C2493ab.f18335b.startsWith("d2") || C2493ab.f18335b.startsWith("serrano") || C2493ab.f18335b.startsWith("jflte") || C2493ab.f18335b.startsWith("santos") || C2493ab.f18335b.startsWith("t0"))) {
            return false;
        }
        if (C2493ab.f18334a > 19 || !C2493ab.f18335b.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(str)) {
            return !MimeTypes.f18390B.equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
        }
        return false;
    }

    /* renamed from: a */
    private static void m22582a(List<MediaCodecInfo> list) {
        if (C2493ab.f18334a < 26) {
            if (list.size() > 1 && f15368c.equals(list.get(0).f15386c)) {
                for (int i = 1; i < list.size(); i++) {
                    MediaCodecInfo aVar = list.get(i);
                    if (f15367b.equals(aVar.f15386c)) {
                        list.remove(i);
                        list.add(0, aVar);
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private static boolean m22580b(String str) {
        return C2493ab.f18334a <= 22 && ("ODROID-XU3".equals(C2493ab.f18337d) || "Nexus 10".equals(C2493ab.f18337d)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str));
    }

    /* renamed from: a */
    private static Pair<Integer, Integer> m22583a(String str, String[] strArr) {
        int i;
        if (strArr.length < 4) {
            Log.w(f15366a, "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        Matcher matcher = f15370e.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.w(f15366a, "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String group = matcher.group(1);
        if ("1".equals(group)) {
            i = 1;
        } else if ("2".equals(group)) {
            i = 2;
        } else {
            Log.w(f15366a, "Unknown HEVC profile string: " + group);
            return null;
        }
        Integer num = f15376k.get(strArr[3]);
        if (num != null) {
            return new Pair<>(Integer.valueOf(i), num);
        }
        Log.w(f15366a, "Unknown HEVC level string: " + matcher.group(1));
        return null;
    }

    /* renamed from: b */
    private static Pair<Integer, Integer> m22578b(String str, String[] strArr) {
        Integer num;
        Integer num2;
        if (strArr.length < 2) {
            Log.w(f15366a, "Ignoring malformed AVC codec string: " + str);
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
                Log.w(f15366a, "Ignoring malformed AVC codec string: " + str);
                return null;
            }
            int i = f15372g.get(num2.intValue(), -1);
            if (i == -1) {
                Log.w(f15366a, "Unknown AVC profile: " + num2);
                return null;
            }
            int i2 = f15373h.get(num.intValue(), -1);
            if (i2 != -1) {
                return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
            }
            Log.w(f15366a, "Unknown AVC level: " + num);
            return null;
        } catch (NumberFormatException unused) {
            Log.w(f15366a, "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$d */
    /* loaded from: classes.dex */
    public static final class C2218d implements AbstractC2216b {

        /* renamed from: a */
        private final int f15382a;

        /* renamed from: b */
        private MediaCodecInfo[] f15383b;

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC2216b
        /* renamed from: b */
        public boolean mo22573b() {
            return true;
        }

        public C2218d(boolean z) {
            this.f15382a = z ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC2216b
        /* renamed from: a */
        public int mo22576a() {
            m22572c();
            return this.f15383b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC2216b
        /* renamed from: a */
        public MediaCodecInfo mo22575a(int i) {
            m22572c();
            return this.f15383b[i];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC2216b
        /* renamed from: a */
        public boolean mo22574a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported("secure-playback");
        }

        /* renamed from: c */
        private void m22572c() {
            if (this.f15383b == null) {
                this.f15383b = new MediaCodecList(this.f15382a).getCodecInfos();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$c */
    /* loaded from: classes.dex */
    public static final class C2217c implements AbstractC2216b {
        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC2216b
        /* renamed from: b */
        public boolean mo22573b() {
            return false;
        }

        private C2217c() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC2216b
        /* renamed from: a */
        public int mo22576a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC2216b
        /* renamed from: a */
        public MediaCodecInfo mo22575a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC2216b
        /* renamed from: a */
        public boolean mo22574a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return MimeTypes.f18434h.equals(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$a */
    /* loaded from: classes.dex */
    public static final class C2215a {

        /* renamed from: a */
        public final String f15380a;

        /* renamed from: b */
        public final boolean f15381b;

        public C2215a(String str, boolean z) {
            this.f15380a = str;
            this.f15381b = z;
        }

        public int hashCode() {
            String str = this.f15380a;
            return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.f15381b ? 1231 : 1237);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != C2215a.class) {
                return false;
            }
            C2215a aVar = (C2215a) obj;
            return TextUtils.equals(this.f15380a, aVar.f15380a) && this.f15381b == aVar.f15381b;
        }
    }
}
