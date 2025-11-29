package tencent.p494p5;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import tencent.p494p5.MediaCodecUtil;
import tencent.p583s1.outline;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p774y6.C6958m0;

@SuppressLint({"InlinedApi"})
/* renamed from: tencent.p5.w */
/* loaded from: classes.dex */
public final class MediaCodecUtil {

    /* renamed from: a */
    public static final Pattern f17093a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b */
    public static final HashMap<C4289b, List<MediaCodecInfo>> f17094b = new HashMap<>();

    /* renamed from: c */
    public static int f17095c = -1;

    /* compiled from: MediaCodecUtil.java */
    /* renamed from: tencent.p5.w$b */
    /* loaded from: classes.dex */
    public static final class C4289b {

        /* renamed from: a */
        public final String f17096a;

        /* renamed from: b */
        public final boolean f17097b;

        /* renamed from: c */
        public final boolean f17098c;

        public C4289b(String str, boolean z, boolean z2) {
            this.f17096a = str;
            this.f17097b = z;
            this.f17098c = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != C4289b.class) {
                return false;
            }
            C4289b bVar = (C4289b) obj;
            return TextUtils.equals(this.f17096a, bVar.f17096a) && this.f17097b == bVar.f17097b && this.f17098c == bVar.f17098c;
        }

        public int hashCode() {
            int i = 1231;
            int S = (outline.m3647S(this.f17096a, 31, 31) + (this.f17097b ? 1231 : 1237)) * 31;
            if (!this.f17098c) {
                i = 1237;
            }
            return S + i;
        }
    }

    /* compiled from: MediaCodecUtil.java */
    /* renamed from: tencent.p5.w$c */
    /* loaded from: classes.dex */
    public static class C4290c extends Exception {
        public C4290c(Throwable th, C4288a aVar) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* compiled from: MediaCodecUtil.java */
    /* renamed from: tencent.p5.w$d */
    /* loaded from: classes.dex */
    public interface AbstractC4291d {
        /* renamed from: a */
        MediaCodecInfo mo4971a(int i);

        /* renamed from: b */
        boolean mo4970b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: c */
        int mo4969c();

        /* renamed from: d */
        boolean mo4968d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: e */
        boolean mo4967e();
    }

    /* compiled from: MediaCodecUtil.java */
    /* renamed from: tencent.p5.w$e */
    /* loaded from: classes.dex */
    public static final class C4292e implements AbstractC4291d {
        public C4292e(C4288a aVar) {
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: a */
        public MediaCodecInfo mo4971a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: b */
        public boolean mo4970b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: c */
        public int mo4969c() {
            return MediaCodecList.getCodecCount();
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: d */
        public boolean mo4968d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: e */
        public boolean mo4967e() {
            return false;
        }
    }

    /* compiled from: MediaCodecUtil.java */
    /* renamed from: tencent.p5.w$f */
    /* loaded from: classes.dex */
    public static final class C4293f implements AbstractC4291d {

        /* renamed from: a */
        public final int f17099a;

        /* renamed from: b */
        public MediaCodecInfo[] f17100b;

        public C4293f(boolean z, boolean z2) {
            this.f17099a = (z || z2) ? 1 : 0;
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: a */
        public MediaCodecInfo mo4971a(int i) {
            if (this.f17100b == null) {
                this.f17100b = new MediaCodecList(this.f17099a).getCodecInfos();
            }
            return this.f17100b[i];
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: b */
        public boolean mo4970b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: c */
        public int mo4969c() {
            if (this.f17100b == null) {
                this.f17100b = new MediaCodecList(this.f17099a).getCodecInfos();
            }
            return this.f17100b.length;
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: d */
        public boolean mo4968d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // tencent.p494p5.MediaCodecUtil.AbstractC4291d
        /* renamed from: e */
        public boolean mo4967e() {
            return true;
        }
    }

    /* compiled from: MediaCodecUtil.java */
    /* renamed from: tencent.p5.w$g */
    /* loaded from: classes.dex */
    public interface AbstractC4294g<T> {
        /* renamed from: a */
        int mo4966a(T t);
    }

    /* renamed from: a */
    public static void m4981a(String str, List<MediaCodecInfo> list) {
        if ("audio/raw".equals(str)) {
            if (C6958m0.f26345a < 26 && C6958m0.f26346b.equals("R9") && list.size() == 1 && list.get(0).f17011a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(MediaCodecInfo.m5008i("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            m4972j(list, C4273e.f16954a);
        }
        int i = C6958m0.f26345a;
        if (i < 21 && list.size() > 1) {
            String str2 = list.get(0).f17011a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m4972j(list, C4274f.f16955a);
            }
        }
        if (i < 30 && list.size() > 1 && "OMX.qti.audio.decoder.flac".equals(list.get(0).f17011a)) {
            list.add(list.remove(0));
        }
    }

    /* renamed from: b */
    public static String m4980b(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        String[] supportedTypes;
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        } else if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        } else {
            if (!str2.equals("audio/flac") || !"OMX.lge.flac.decoder".equals(str)) {
                return null;
            }
            return "audio/x-lg-flac";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03fa A[Catch: NumberFormatException -> 0x0409, TRY_LEAVE, TryCatch #3 {NumberFormatException -> 0x0409, blocks: (B:239:0x03b2, B:241:0x03c4, B:253:0x03e2, B:263:0x03fa), top: B:552:0x03b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> m4979c(tencent.p679v4.Format r17) {
        /*
            Method dump skipped, instructions count: 2712
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p494p5.MediaCodecUtil.m4979c(tencent.v4.y0):android.util.Pair");
    }

    /* renamed from: d */
    public static MediaCodecInfo m4978d(String str, boolean z, boolean z2) {
        List<MediaCodecInfo> e = m4977e(str, z, z2);
        if (e.isEmpty()) {
            return null;
        }
        return e.get(0);
    }

    /* renamed from: e */
    public static synchronized List<MediaCodecInfo> m4977e(String str, boolean z, boolean z2) {
        AbstractC4291d dVar;
        synchronized (MediaCodecUtil.class) {
            C4289b bVar = new C4289b(str, z, z2);
            HashMap<C4289b, List<MediaCodecInfo>> hashMap = f17094b;
            List<MediaCodecInfo> list = hashMap.get(bVar);
            if (list != null) {
                return list;
            }
            int i = C6958m0.f26345a;
            if (i >= 21) {
                dVar = new C4293f(z, z2);
            } else {
                dVar = new C4292e(null);
            }
            ArrayList<MediaCodecInfo> f = m4976f(bVar, dVar);
            if (z && f.isEmpty() && 21 <= i && i <= 23) {
                f = m4976f(bVar, new C4292e(null));
                if (!f.isEmpty()) {
                    String str2 = f.get(0).f17011a;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                    sb.append("MediaCodecList API didn't list secure decoder for: ");
                    sb.append(str);
                    sb.append(". Assuming: ");
                    sb.append(str2);
                    Log.w("MediaCodecUtil", sb.toString());
                }
            }
            m4981a(str, f);
            List<MediaCodecInfo> unmodifiableList = Collections.unmodifiableList(f);
            hashMap.put(bVar, unmodifiableList);
            return unmodifiableList;
        }
    }

    /* renamed from: f */
    public static ArrayList<MediaCodecInfo> m4976f(C4289b bVar, AbstractC4291d dVar) {
        boolean z;
        int i;
        int i2;
        String b;
        String str;
        String str2;
        Exception e;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean d;
        boolean b2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        try {
            ArrayList<MediaCodecInfo> arrayList = new ArrayList<>();
            String str3 = bVar.f17096a;
            int c = dVar.mo4969c();
            boolean e2 = dVar.mo4967e();
            int i3 = 0;
            while (i3 < c) {
                MediaCodecInfo a = dVar.mo4971a(i3);
                int i4 = C6958m0.f26345a;
                if (!(i4 >= 29 && a.isAlias())) {
                    String name = a.getName();
                    if (m4975g(a, name, e2, str3) && (b = m4980b(a, name, str3)) != null) {
                        try {
                            capabilitiesForType = a.getCapabilitiesForType(b);
                            d = dVar.mo4968d("tunneled-playback", b, capabilitiesForType);
                            b2 = dVar.mo4970b("tunneled-playback", b, capabilitiesForType);
                            z2 = bVar.f17098c;
                        } catch (Exception e3) {
                            e = e3;
                            str2 = b;
                            str = name;
                            i = i3;
                            z = e2;
                            i2 = c;
                        }
                        if ((z2 || !b2) && (!z2 || d)) {
                            boolean d2 = dVar.mo4968d("secure-playback", b, capabilitiesForType);
                            boolean b3 = dVar.mo4970b("secure-playback", b, capabilitiesForType);
                            boolean z6 = bVar.f17097b;
                            if ((z6 || !b3) && (!z6 || d2)) {
                                if (i4 >= 29) {
                                    z3 = a.isHardwareAccelerated();
                                    z4 = true;
                                } else {
                                    z4 = true;
                                    z3 = !m4974h(a);
                                }
                                boolean h = m4974h(a);
                                if (i4 >= 29) {
                                    z5 = a.isVendor();
                                } else {
                                    String w0 = AnimatorSetCompat.m2309w0(a.getName());
                                    if (w0.startsWith("omx.google.") || w0.startsWith("c2.android.") || w0.startsWith("c2.google.")) {
                                        z4 = false;
                                    }
                                    z5 = z4;
                                }
                                if ((!e2 || bVar.f17097b != d2) && (e2 || bVar.f17097b)) {
                                    str2 = b;
                                    str = name;
                                    i = i3;
                                    z = e2;
                                    i2 = c;
                                    if (!z && d2) {
                                        arrayList.add(MediaCodecInfo.m5008i(String.valueOf(str).concat(".secure"), str3, str2, capabilitiesForType, z3, h, z5, false, true));
                                        return arrayList;
                                    }
                                    i3 = i + 1;
                                    c = i2;
                                    e2 = z;
                                } else {
                                    str2 = b;
                                    str = name;
                                    i = i3;
                                    z = e2;
                                    i2 = c;
                                    try {
                                        arrayList.add(MediaCodecInfo.m5008i(name, str3, b, capabilitiesForType, z3, h, z5, false, false));
                                    } catch (Exception e4) {
                                        e = e4;
                                        if (C6958m0.f26345a > 23 || arrayList.isEmpty()) {
                                            String str4 = str;
                                            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 25 + str2.length());
                                            sb.append("Failed to query codec ");
                                            sb.append(str4);
                                            sb.append(" (");
                                            sb.append(str2);
                                            sb.append(")");
                                            Log.e("MediaCodecUtil", sb.toString());
                                            throw e;
                                        }
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 46);
                                        sb2.append("Skipping codec ");
                                        sb2.append(str);
                                        sb2.append(" (failed to query capabilities)");
                                        Log.e("MediaCodecUtil", sb2.toString());
                                        i3 = i + 1;
                                        c = i2;
                                        e2 = z;
                                    }
                                    i3 = i + 1;
                                    c = i2;
                                    e2 = z;
                                }
                            }
                        }
                    }
                }
                i = i3;
                z = e2;
                i2 = c;
                i3 = i + 1;
                c = i2;
                e2 = z;
            }
            return arrayList;
        } catch (Exception e5) {
            throw new C4290c(e5, null);
        }
    }

    /* renamed from: g */
    public static boolean m4975g(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = C6958m0.f26345a;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = C6958m0.f26346b;
            if ("a70".equals(str3) || ("Xiaomi".equals(C6958m0.f26347c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = C6958m0.f26346b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = C6958m0.f26346b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C6958m0.f26347c))) {
            String str6 = C6958m0.f26346b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C6958m0.f26347c)) {
            String str7 = C6958m0.f26346b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i > 19 || !C6958m0.f26346b.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(str)) {
            return !"audio/eac3-joc".equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m4974h(MediaCodecInfo mediaCodecInfo) {
        if (C6958m0.f26345a >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        String w0 = AnimatorSetCompat.m2309w0(mediaCodecInfo.getName());
        if (w0.startsWith("arc.")) {
            return false;
        }
        return w0.startsWith("omx.google.") || w0.startsWith("omx.ffmpeg.") || (w0.startsWith("omx.sec.") && w0.contains(".sw.")) || w0.equals("omx.qcom.video.decoder.hevcswvdec") || w0.startsWith("c2.android.") || w0.startsWith("c2.google.") || (!w0.startsWith("omx.") && !w0.startsWith("c2."));
    }

    /* renamed from: i */
    public static int m4973i() {
        int i;
        if (f17095c == -1) {
            int i2 = 0;
            MediaCodecInfo d = m4978d("video/avc", false, false);
            if (d != null) {
                MediaCodecInfo.CodecProfileLevel[] d2 = d.m5013d();
                int length = d2.length;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = d2[i2].level;
                    if (i4 == 1 || i4 == 2) {
                        i = 25344;
                    } else {
                        switch (i4) {
                            case 8:
                            case 16:
                            case 32:
                                i = 101376;
                                continue;
                            case 64:
                                i = 202752;
                                continue;
                            case RecyclerView.AbstractC0155d0.FLAG_IGNORE /* 128 */:
                            case 256:
                                i = 414720;
                                continue;
                            case 512:
                                i = 921600;
                                continue;
                            case 1024:
                                i = 1310720;
                                continue;
                            case 2048:
                            case RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT /* 4096 */:
                                i = 2097152;
                                continue;
                            case RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST /* 8192 */:
                                i = 2228224;
                                continue;
                            case 16384:
                                i = 5652480;
                                continue;
                            case 32768:
                            case 65536:
                                i = 9437184;
                                continue;
                            case 131072:
                            case NeuQuant.alpharadbias /* 262144 */:
                            case 524288:
                                i = 35651584;
                                continue;
                            default:
                                i = -1;
                                continue;
                        }
                    }
                    i3 = Math.max(i, i3);
                    i2++;
                }
                i2 = Math.max(i3, C6958m0.f26345a >= 21 ? 345600 : 172800);
            }
            f17095c = i2;
        }
        return f17095c;
    }

    /* renamed from: j */
    public static <T> void m4972j(List<T> list, final AbstractC4294g<T> gVar) {
        Collections.sort(list, new Comparator() { // from class: tencent.p5.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                MediaCodecUtil.AbstractC4294g gVar2 = MediaCodecUtil.AbstractC4294g.this;
                return gVar2.mo4966a(obj2) - gVar2.mo4966a(obj);
            }
        });
    }
}
