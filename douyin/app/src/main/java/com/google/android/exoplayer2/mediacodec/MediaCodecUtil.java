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
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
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

    /* renamed from: a  reason: collision with root package name */
    private static final String f4948a = "MediaCodecUtil";

    /* renamed from: c  reason: collision with root package name */
    private static final String f4950c = "OMX.MTK.AUDIO.DECODER.RAW";
    private static final String i = "avc1";
    private static final String j = "avc2";
    private static final String l = "hev1";
    private static final String m = "hvc1";

    /* renamed from: b  reason: collision with root package name */
    private static final String f4949b = "OMX.google.raw.decoder";

    /* renamed from: d  reason: collision with root package name */
    private static final com.google.android.exoplayer2.mediacodec.a f4951d = com.google.android.exoplayer2.mediacodec.a.d(f4949b);
    private static final Pattern e = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap<b, List<com.google.android.exoplayer2.mediacodec.a>> f = new HashMap<>();
    private static int n = -1;
    private static final SparseIntArray g = new SparseIntArray();
    private static final SparseIntArray h = new SparseIntArray();
    private static final Map<String, Integer> k = new HashMap();

    /* loaded from: classes.dex */
    public static class DecoderQueryException extends Exception {
        private DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f4952a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f4953b;

        public b(String str, boolean z) {
            this.f4952a = str;
            this.f4953b = z;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.f4952a, bVar.f4952a) && this.f4953b == bVar.f4953b;
        }

        public int hashCode() {
            String str = this.f4952a;
            return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.f4953b ? 1231 : 1237);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface c {
        int a();

        MediaCodecInfo a(int i);

        boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d implements c {
        private d() {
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
        public MediaCodecInfo a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return n.h.equals(str);
        }
    }

    static {
        g.put(66, 1);
        g.put(77, 2);
        g.put(88, 4);
        g.put(100, 8);
        h.put(10, 1);
        h.put(11, 4);
        h.put(12, 8);
        h.put(13, 16);
        h.put(20, 32);
        h.put(21, 64);
        h.put(22, 128);
        h.put(30, 256);
        h.put(31, 512);
        h.put(32, 1024);
        h.put(40, 2048);
        h.put(41, 4096);
        h.put(42, 8192);
        h.put(50, 16384);
        h.put(51, 32768);
        h.put(52, 65536);
        k.put("L30", 1);
        k.put("L60", 4);
        k.put("L63", 16);
        k.put("L90", 64);
        k.put("L93", 256);
        k.put("L120", 1024);
        k.put("L123", 4096);
        k.put("L150", 16384);
        k.put("L153", 65536);
        k.put("L156", 262144);
        k.put("L180", 1048576);
        k.put("L183", 4194304);
        k.put("L186", 16777216);
        k.put("H30", 2);
        k.put("H60", 8);
        k.put("H63", 32);
        k.put("H90", 128);
        k.put("H93", 512);
        k.put("H120", 2048);
        k.put("H123", 8192);
        k.put("H150", 32768);
        k.put("H153", 131072);
        k.put("H156", 524288);
        k.put("H180", 2097152);
        k.put("H183", 8388608);
        k.put("H186", 33554432);
    }

    private MediaCodecUtil() {
    }

    private static int a(int i2) {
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

    public static com.google.android.exoplayer2.mediacodec.a a() {
        return f4951d;
    }

    public static synchronized List<com.google.android.exoplayer2.mediacodec.a> b(String str, boolean z) throws DecoderQueryException {
        synchronized (MediaCodecUtil.class) {
            b bVar = new b(str, z);
            List<com.google.android.exoplayer2.mediacodec.a> list = f.get(bVar);
            if (list != null) {
                return list;
            }
            c eVar = b0.f5637a >= 21 ? new e(z) : new d();
            ArrayList<com.google.android.exoplayer2.mediacodec.a> a2 = a(bVar, eVar, str);
            if (z && a2.isEmpty() && 21 <= b0.f5637a && b0.f5637a <= 23) {
                eVar = new d();
                a2 = a(bVar, eVar, str);
                if (!a2.isEmpty()) {
                    Log.w(f4948a, "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + a2.get(0).f4956a);
                }
            }
            if (n.B.equals(str)) {
                a2.addAll(a(new b(n.A, bVar.f4953b), eVar, str));
            }
            a(a2);
            List<com.google.android.exoplayer2.mediacodec.a> unmodifiableList = Collections.unmodifiableList(a2);
            f.put(bVar, unmodifiableList);
            return unmodifiableList;
        }
    }

    public static void c(String str, boolean z) {
        try {
            b(str, z);
        } catch (DecoderQueryException e2) {
            Log.e(f4948a, "Codec warming failed", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    /* loaded from: classes.dex */
    public static final class e implements c {

        /* renamed from: a  reason: collision with root package name */
        private final int f4954a;

        /* renamed from: b  reason: collision with root package name */
        private MediaCodecInfo[] f4955b;

        public e(boolean z) {
            this.f4954a = z ? 1 : 0;
        }

        private void c() {
            if (this.f4955b == null) {
                this.f4955b = new MediaCodecList(this.f4954a).getCodecInfos();
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public int a() {
            c();
            return this.f4955b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean b() {
            return true;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo a(int i) {
            c();
            return this.f4955b[i];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported("secure-playback");
        }
    }

    @Nullable
    public static com.google.android.exoplayer2.mediacodec.a a(String str, boolean z) throws DecoderQueryException {
        List<com.google.android.exoplayer2.mediacodec.a> b2 = b(str, z);
        if (b2.isEmpty()) {
            return null;
        }
        return b2.get(0);
    }

    private static ArrayList<com.google.android.exoplayer2.mediacodec.a> a(b bVar, c cVar, String str) throws DecoderQueryException {
        Exception e2;
        c cVar2 = cVar;
        try {
            ArrayList<com.google.android.exoplayer2.mediacodec.a> arrayList = new ArrayList<>();
            String str2 = bVar.f4952a;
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
                                        if (bVar.f4953b != a4) {
                                        }
                                        arrayList.add(com.google.android.exoplayer2.mediacodec.a.a(name, str2, capabilitiesForType, a5, false));
                                    } catch (Exception e3) {
                                        e2 = e3;
                                        if (b0.f5637a > 23 || arrayList.isEmpty()) {
                                            Log.e(f4948a, "Failed to query codec " + name + " (" + str3 + ")");
                                            throw e2;
                                        }
                                        Log.e(f4948a, "Skipping codec " + name + " (failed to query capabilities)");
                                        i3++;
                                        cVar2 = cVar;
                                    }
                                } else {
                                    a2 = a2;
                                }
                                if (!b2 && !bVar.f4953b) {
                                    arrayList.add(com.google.android.exoplayer2.mediacodec.a.a(name, str2, capabilitiesForType, a5, false));
                                } else if (!b2 && a4) {
                                    arrayList.add(com.google.android.exoplayer2.mediacodec.a.a(name + ".secure", str2, capabilitiesForType, a5, true));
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
        if (n == -1) {
            int i2 = 0;
            com.google.android.exoplayer2.mediacodec.a a2 = a(n.h, false);
            if (a2 != null) {
                MediaCodecInfo.CodecProfileLevel[] b2 = a2.b();
                int length = b2.length;
                int i3 = 0;
                while (i2 < length) {
                    i3 = Math.max(a(b2[i2].level), i3);
                    i2++;
                }
                i2 = Math.max(i3, b0.f5637a >= 21 ? 345600 : 172800);
            }
            n = i2;
        }
        return n;
    }

    private static boolean a(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        if (b0.f5637a < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (b0.f5637a < 18 && "OMX.SEC.MP3.Decoder".equals(str)) {
            return false;
        }
        if (b0.f5637a < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str) && ("a70".equals(b0.f5638b) || ("Xiaomi".equals(b0.f5639c) && b0.f5638b.startsWith("HM")))) {
            return false;
        }
        if (b0.f5637a == 16 && "OMX.qcom.audio.decoder.mp3".equals(str) && ("dlxu".equals(b0.f5638b) || "protou".equals(b0.f5638b) || "ville".equals(b0.f5638b) || "villeplus".equals(b0.f5638b) || "villec2".equals(b0.f5638b) || b0.f5638b.startsWith("gee") || "C6602".equals(b0.f5638b) || "C6603".equals(b0.f5638b) || "C6606".equals(b0.f5638b) || "C6616".equals(b0.f5638b) || "L36h".equals(b0.f5638b) || "SO-02E".equals(b0.f5638b))) {
            return false;
        }
        if (b0.f5637a == 16 && "OMX.qcom.audio.decoder.aac".equals(str) && ("C1504".equals(b0.f5638b) || "C1505".equals(b0.f5638b) || "C1604".equals(b0.f5638b) || "C1605".equals(b0.f5638b))) {
            return false;
        }
        if (b0.f5637a < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(b0.f5639c) && (b0.f5638b.startsWith("zeroflte") || b0.f5638b.startsWith("zerolte") || b0.f5638b.startsWith("zenlte") || "SC-05G".equals(b0.f5638b) || "marinelteatt".equals(b0.f5638b) || "404SC".equals(b0.f5638b) || "SC-04G".equals(b0.f5638b) || "SCV31".equals(b0.f5638b)))) {
            return false;
        }
        if (b0.f5637a <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(b0.f5639c) && (b0.f5638b.startsWith("d2") || b0.f5638b.startsWith("serrano") || b0.f5638b.startsWith("jflte") || b0.f5638b.startsWith("santos") || b0.f5638b.startsWith("t0"))) {
            return false;
        }
        if (b0.f5637a > 19 || !b0.f5638b.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(str)) {
            return !n.B.equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        if (r3.equals(com.google.android.exoplayer2.mediacodec.MediaCodecUtil.l) != false) goto L_0x0041;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> b(java.lang.String r9) {
        /*
            r0 = 0
            if (r9 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.String r1 = "\\."
            java.lang.String[] r1 = r9.split(r1)
            r2 = 0
            r3 = r1[r2]
            r4 = -1
            int r5 = r3.hashCode()
            r6 = 3
            r7 = 2
            r8 = 1
            switch(r5) {
                case 3006243: goto L_0x0036;
                case 3006244: goto L_0x002c;
                case 3199032: goto L_0x0023;
                case 3214780: goto L_0x0019;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x0040
        L_0x0019:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0040
            r2 = 1
            goto L_0x0041
        L_0x0023:
            java.lang.String r5 = "hev1"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0040
            goto L_0x0041
        L_0x002c:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0040
            r2 = 3
            goto L_0x0041
        L_0x0036:
            java.lang.String r2 = "avc1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0040
            r2 = 2
            goto L_0x0041
        L_0x0040:
            r2 = -1
        L_0x0041:
            if (r2 == 0) goto L_0x004f
            if (r2 == r8) goto L_0x004f
            if (r2 == r7) goto L_0x004a
            if (r2 == r6) goto L_0x004a
            return r0
        L_0x004a:
            android.util.Pair r9 = a(r9, r1)
            return r9
        L_0x004f:
            android.util.Pair r9 = b(r9, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.b(java.lang.String):android.util.Pair");
    }

    private static Pair<Integer, Integer> b(String str, String[] strArr) {
        int i2;
        if (strArr.length < 4) {
            Log.w(f4948a, "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        Matcher matcher = e.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.w(f4948a, "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String group = matcher.group(1);
        if ("1".equals(group)) {
            i2 = 1;
        } else if ("2".equals(group)) {
            i2 = 2;
        } else {
            Log.w(f4948a, "Unknown HEVC profile string: " + group);
            return null;
        }
        Integer num = k.get(strArr[3]);
        if (num != null) {
            return new Pair<>(Integer.valueOf(i2), num);
        }
        Log.w(f4948a, "Unknown HEVC level string: " + matcher.group(1));
        return null;
    }

    private static void a(List<com.google.android.exoplayer2.mediacodec.a> list) {
        if (b0.f5637a < 26) {
            if (list.size() > 1 && f4950c.equals(list.get(0).f4956a)) {
                for (int i2 = 1; i2 < list.size(); i2++) {
                    com.google.android.exoplayer2.mediacodec.a aVar = list.get(i2);
                    if (f4949b.equals(aVar.f4956a)) {
                        list.remove(i2);
                        list.add(0, aVar);
                        return;
                    }
                }
            }
        }
    }

    private static boolean a(String str) {
        return b0.f5637a <= 22 && ("ODROID-XU3".equals(b0.f5640d) || "Nexus 10".equals(b0.f5640d)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str));
    }

    private static Pair<Integer, Integer> a(String str, String[] strArr) {
        Integer num;
        Integer num2;
        if (strArr.length < 2) {
            Log.w(f4948a, "Ignoring malformed AVC codec string: " + str);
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
                Log.w(f4948a, "Ignoring malformed AVC codec string: " + str);
                return null;
            }
            int i2 = g.get(num2.intValue(), -1);
            if (i2 == -1) {
                Log.w(f4948a, "Unknown AVC profile: " + num2);
                return null;
            }
            int i3 = h.get(num.intValue(), -1);
            if (i3 != -1) {
                return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i3));
            }
            Log.w(f4948a, "Unknown AVC level: " + num);
            return null;
        } catch (NumberFormatException unused) {
            Log.w(f4948a, "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }
}
