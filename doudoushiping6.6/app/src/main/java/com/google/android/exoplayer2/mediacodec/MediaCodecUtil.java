package com.google.android.exoplayer2.mediacodec;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SuppressLint({"InlinedApi"})
@TargetApi(16)
/* loaded from: classes4.dex */
public final class MediaCodecUtil {

    /* renamed from: a */
    private static final String f19519a = "MediaCodecUtil";

    /* renamed from: c */
    private static final String f19521c = "OMX.MTK.AUDIO.DECODER.RAW";

    /* renamed from: i */
    private static final String f19527i = "avc1";

    /* renamed from: j */
    private static final String f19528j = "avc2";

    /* renamed from: l */
    private static final String f19530l = "hev1";

    /* renamed from: m */
    private static final String f19531m = "hvc1";

    /* renamed from: b */
    private static final String f19520b = "OMX.google.raw.decoder";

    /* renamed from: d */
    private static final C6262a f19522d = C6262a.m49966a(f19520b);

    /* renamed from: e */
    private static final Pattern f19523e = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: f */
    private static final HashMap<C6258a, List<C6262a>> f19524f = new HashMap<>();

    /* renamed from: n */
    private static int f19532n = -1;

    /* renamed from: g */
    private static final SparseIntArray f19525g = new SparseIntArray();

    /* renamed from: h */
    private static final SparseIntArray f19526h = new SparseIntArray();

    /* renamed from: k */
    private static final Map<String, Integer> f19529k = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6259b {
        /* renamed from: a */
        int mo49977a();

        /* renamed from: a */
        MediaCodecInfo mo49976a(int i);

        /* renamed from: a */
        boolean mo49975a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: b */
        boolean mo49974b();
    }

    /* renamed from: a */
    private static int m49989a(int i) {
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

    /* loaded from: classes4.dex */
    public static class DecoderQueryException extends Exception {
        private DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    static {
        f19525g.put(66, 1);
        f19525g.put(77, 2);
        f19525g.put(88, 4);
        f19525g.put(100, 8);
        f19526h.put(10, 1);
        f19526h.put(11, 4);
        f19526h.put(12, 8);
        f19526h.put(13, 16);
        f19526h.put(20, 32);
        f19526h.put(21, 64);
        f19526h.put(22, 128);
        f19526h.put(30, 256);
        f19526h.put(31, 512);
        f19526h.put(32, 1024);
        f19526h.put(40, 2048);
        f19526h.put(41, 4096);
        f19526h.put(42, 8192);
        f19526h.put(50, 16384);
        f19526h.put(51, 32768);
        f19526h.put(52, 65536);
        f19529k.put("L30", 1);
        f19529k.put("L60", 4);
        f19529k.put("L63", 16);
        f19529k.put("L90", 64);
        f19529k.put("L93", 256);
        f19529k.put("L120", 1024);
        f19529k.put("L123", 4096);
        f19529k.put("L150", 16384);
        f19529k.put("L153", 65536);
        f19529k.put("L156", 262144);
        f19529k.put("L180", 1048576);
        f19529k.put("L183", 4194304);
        f19529k.put("L186", 16777216);
        f19529k.put("H30", 2);
        f19529k.put("H60", 8);
        f19529k.put("H63", 32);
        f19529k.put("H90", 128);
        f19529k.put("H93", 512);
        f19529k.put("H120", 2048);
        f19529k.put("H123", 8192);
        f19529k.put("H150", 32768);
        f19529k.put("H153", 131072);
        f19529k.put("H156", 524288);
        f19529k.put("H180", 2097152);
        f19529k.put("H183", 8388608);
        f19529k.put("H186", 33554432);
    }

    private MediaCodecUtil() {
    }

    /* renamed from: a */
    public static void m49985a(String str, boolean z) {
        try {
            m49978c(str, z);
        } catch (DecoderQueryException e) {
            Log.e(f19519a, "Codec warming failed", e);
        }
    }

    /* renamed from: a */
    public static C6262a m49990a() {
        return f19522d;
    }

    @AbstractC0209ag
    /* renamed from: b */
    public static C6262a m49980b(String str, boolean z) throws DecoderQueryException {
        List<C6262a> c = m49978c(str, z);
        if (c.isEmpty()) {
            return null;
        }
        return c.get(0);
    }

    /* renamed from: c */
    public static synchronized List<C6262a> m49978c(String str, boolean z) throws DecoderQueryException {
        synchronized (MediaCodecUtil.class) {
            C6258a aVar = new C6258a(str, z);
            List<C6262a> list = f19524f.get(aVar);
            if (list != null) {
                return list;
            }
            AbstractC6259b dVar = C6812ad.f22479a >= 21 ? new C6261d(z) : new C6260c();
            ArrayList<C6262a> a = m49987a(aVar, dVar, str);
            if (z && a.isEmpty() && 21 <= C6812ad.f22479a && C6812ad.f22479a <= 23) {
                dVar = new C6260c();
                a = m49987a(aVar, dVar, str);
                if (!a.isEmpty()) {
                    Log.w(f19519a, "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + a.get(0).f19539c);
                }
            }
            if (C6828n.f22535B.equals(str)) {
                a.addAll(m49987a(new C6258a(C6828n.f22534A, aVar.f19534b), dVar, str));
            }
            m49983a(a);
            List<C6262a> unmodifiableList = Collections.unmodifiableList(a);
            f19524f.put(aVar, unmodifiableList);
            return unmodifiableList;
        }
    }

    /* renamed from: b */
    public static int m49982b() throws DecoderQueryException {
        if (f19532n == -1) {
            int i = 0;
            C6262a b = m49980b("video/avc", false);
            if (b != null) {
                MediaCodecInfo.CodecProfileLevel[] a = b.m49972a();
                int length = a.length;
                int i2 = 0;
                while (i < length) {
                    i2 = Math.max(m49989a(a[i].level), i2);
                    i++;
                }
                i = Math.max(i2, C6812ad.f22479a >= 21 ? 345600 : 172800);
            }
            f19532n = i;
        }
        return f19532n;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        if (r3.equals("hev1") != false) goto L19;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> m49986a(java.lang.String r9) {
        /*
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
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
                case 3006243: goto L36;
                case 3006244: goto L2c;
                case 3199032: goto L23;
                case 3214780: goto L19;
                default: goto L18;
            }
        L18:
            goto L40
        L19:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L40
            r2 = 1
            goto L41
        L23:
            java.lang.String r5 = "hev1"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L40
            goto L41
        L2c:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L40
            r2 = 3
            goto L41
        L36:
            java.lang.String r2 = "avc1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L40
            r2 = 2
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L4f
            if (r2 == r8) goto L4f
            if (r2 == r7) goto L4a
            if (r2 == r6) goto L4a
            return r0
        L4a:
            android.util.Pair r9 = m49979b(r9, r1)
            return r9
        L4f:
            android.util.Pair r9 = m49984a(r9, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.m49986a(java.lang.String):android.util.Pair");
    }

    /* renamed from: a */
    private static ArrayList<C6262a> m49987a(C6258a aVar, AbstractC6259b bVar, String str) throws DecoderQueryException {
        int i;
        Exception e;
        AbstractC6259b bVar2 = bVar;
        try {
            ArrayList<C6262a> arrayList = new ArrayList<>();
            String str2 = aVar.f19533a;
            int a = bVar.mo49977a();
            boolean b = bVar.mo49974b();
            int i2 = 0;
            while (i2 < a) {
                MediaCodecInfo a2 = bVar2.mo49976a(i2);
                String name = a2.getName();
                if (m49988a(a2, name, b, str)) {
                    String[] supportedTypes = a2.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i3 = 0;
                    while (i3 < length) {
                        String str3 = supportedTypes[i3];
                        if (str3.equalsIgnoreCase(str2)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = a2.getCapabilitiesForType(str3);
                                boolean a3 = bVar2.mo49975a(str2, capabilitiesForType);
                                boolean b2 = m49981b(name);
                                if (b) {
                                    i = a;
                                    try {
                                        if (aVar.f19534b != a3) {
                                        }
                                        arrayList.add(C6262a.m49963a(name, str2, capabilitiesForType, b2, false));
                                    } catch (Exception e2) {
                                        e = e2;
                                        if (C6812ad.f22479a > 23 || arrayList.isEmpty()) {
                                            Log.e(f19519a, "Failed to query codec " + name + " (" + str3 + ")");
                                            throw e;
                                        }
                                        Log.e(f19519a, "Skipping codec " + name + " (failed to query capabilities)");
                                        i3++;
                                        bVar2 = bVar;
                                        a = i;
                                    }
                                } else {
                                    i = a;
                                }
                                if (!b && !aVar.f19534b) {
                                    arrayList.add(C6262a.m49963a(name, str2, capabilitiesForType, b2, false));
                                } else if (!b && a3) {
                                    arrayList.add(C6262a.m49963a(name + ".secure", str2, capabilitiesForType, b2, true));
                                    return arrayList;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                i = a;
                            }
                        } else {
                            i = a;
                        }
                        i3++;
                        bVar2 = bVar;
                        a = i;
                    }
                    continue;
                }
                a = a;
                i2++;
                bVar2 = bVar;
            }
            return arrayList;
        } catch (Exception e4) {
            throw new DecoderQueryException(e4);
        }
    }

    /* renamed from: a */
    private static boolean m49988a(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        if (C6812ad.f22479a < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (C6812ad.f22479a < 18 && "OMX.SEC.MP3.Decoder".equals(str)) {
            return false;
        }
        if (C6812ad.f22479a < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str) && ("a70".equals(C6812ad.f22480b) || ("Xiaomi".equals(C6812ad.f22481c) && C6812ad.f22480b.startsWith("HM")))) {
            return false;
        }
        if (C6812ad.f22479a == 16 && "OMX.qcom.audio.decoder.mp3".equals(str) && ("dlxu".equals(C6812ad.f22480b) || "protou".equals(C6812ad.f22480b) || "ville".equals(C6812ad.f22480b) || "villeplus".equals(C6812ad.f22480b) || "villec2".equals(C6812ad.f22480b) || C6812ad.f22480b.startsWith("gee") || "C6602".equals(C6812ad.f22480b) || "C6603".equals(C6812ad.f22480b) || "C6606".equals(C6812ad.f22480b) || "C6616".equals(C6812ad.f22480b) || "L36h".equals(C6812ad.f22480b) || "SO-02E".equals(C6812ad.f22480b))) {
            return false;
        }
        if (C6812ad.f22479a == 16 && "OMX.qcom.audio.decoder.aac".equals(str) && ("C1504".equals(C6812ad.f22480b) || "C1505".equals(C6812ad.f22480b) || "C1604".equals(C6812ad.f22480b) || "C1605".equals(C6812ad.f22480b))) {
            return false;
        }
        if (C6812ad.f22479a < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C6812ad.f22481c) && (C6812ad.f22480b.startsWith("zeroflte") || C6812ad.f22480b.startsWith("zerolte") || C6812ad.f22480b.startsWith("zenlte") || "SC-05G".equals(C6812ad.f22480b) || "marinelteatt".equals(C6812ad.f22480b) || "404SC".equals(C6812ad.f22480b) || "SC-04G".equals(C6812ad.f22480b) || "SCV31".equals(C6812ad.f22480b)))) {
            return false;
        }
        if (C6812ad.f22479a <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C6812ad.f22481c) && (C6812ad.f22480b.startsWith("d2") || C6812ad.f22480b.startsWith("serrano") || C6812ad.f22480b.startsWith("jflte") || C6812ad.f22480b.startsWith("santos") || C6812ad.f22480b.startsWith("t0"))) {
            return false;
        }
        if (C6812ad.f22479a > 19 || !C6812ad.f22480b.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(str)) {
            return !C6828n.f22535B.equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
        }
        return false;
    }

    /* renamed from: a */
    private static void m49983a(List<C6262a> list) {
        if (C6812ad.f22479a < 26) {
            if (list.size() > 1 && f19521c.equals(list.get(0).f19539c)) {
                for (int i = 1; i < list.size(); i++) {
                    C6262a aVar = list.get(i);
                    if (f19520b.equals(aVar.f19539c)) {
                        list.remove(i);
                        list.add(0, aVar);
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private static boolean m49981b(String str) {
        return C6812ad.f22479a <= 22 && ("ODROID-XU3".equals(C6812ad.f22482d) || "Nexus 10".equals(C6812ad.f22482d)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str));
    }

    /* renamed from: a */
    private static Pair<Integer, Integer> m49984a(String str, String[] strArr) {
        int i;
        if (strArr.length < 4) {
            Log.w(f19519a, "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        Matcher matcher = f19523e.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.w(f19519a, "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String group = matcher.group(1);
        if ("1".equals(group)) {
            i = 1;
        } else if ("2".equals(group)) {
            i = 2;
        } else {
            Log.w(f19519a, "Unknown HEVC profile string: " + group);
            return null;
        }
        Integer num = f19529k.get(strArr[3]);
        if (num != null) {
            return new Pair<>(Integer.valueOf(i), num);
        }
        Log.w(f19519a, "Unknown HEVC level string: " + matcher.group(1));
        return null;
    }

    /* renamed from: b */
    private static Pair<Integer, Integer> m49979b(String str, String[] strArr) {
        Integer num;
        Integer num2;
        if (strArr.length < 2) {
            Log.w(f19519a, "Ignoring malformed AVC codec string: " + str);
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
                Log.w(f19519a, "Ignoring malformed AVC codec string: " + str);
                return null;
            }
            int i = f19525g.get(num2.intValue(), -1);
            if (i == -1) {
                Log.w(f19519a, "Unknown AVC profile: " + num2);
                return null;
            }
            int i2 = f19526h.get(num.intValue(), -1);
            if (i2 != -1) {
                return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
            }
            Log.w(f19519a, "Unknown AVC level: " + num);
            return null;
        } catch (NumberFormatException unused) {
            Log.w(f19519a, "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$d */
    /* loaded from: classes4.dex */
    public static final class C6261d implements AbstractC6259b {

        /* renamed from: a */
        private final int f19535a;

        /* renamed from: b */
        private MediaCodecInfo[] f19536b;

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC6259b
        /* renamed from: b */
        public boolean mo49974b() {
            return true;
        }

        public C6261d(boolean z) {
            this.f19535a = z ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC6259b
        /* renamed from: a */
        public int mo49977a() {
            m49973c();
            return this.f19536b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC6259b
        /* renamed from: a */
        public MediaCodecInfo mo49976a(int i) {
            m49973c();
            return this.f19536b[i];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC6259b
        /* renamed from: a */
        public boolean mo49975a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported("secure-playback");
        }

        /* renamed from: c */
        private void m49973c() {
            if (this.f19536b == null) {
                this.f19536b = new MediaCodecList(this.f19535a).getCodecInfos();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$c */
    /* loaded from: classes4.dex */
    public static final class C6260c implements AbstractC6259b {
        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC6259b
        /* renamed from: b */
        public boolean mo49974b() {
            return false;
        }

        private C6260c() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC6259b
        /* renamed from: a */
        public int mo49977a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC6259b
        /* renamed from: a */
        public MediaCodecInfo mo49976a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.AbstractC6259b
        /* renamed from: a */
        public boolean mo49975a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "video/avc".equals(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$a */
    /* loaded from: classes4.dex */
    public static final class C6258a {

        /* renamed from: a */
        public final String f19533a;

        /* renamed from: b */
        public final boolean f19534b;

        public C6258a(String str, boolean z) {
            this.f19533a = str;
            this.f19534b = z;
        }

        public int hashCode() {
            String str = this.f19533a;
            return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.f19534b ? 1231 : 1237);
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != C6258a.class) {
                return false;
            }
            C6258a aVar = (C6258a) obj;
            return TextUtils.equals(this.f19533a, aVar.f19533a) && this.f19534b == aVar.f19534b;
        }
    }
}
