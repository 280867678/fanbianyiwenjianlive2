package com.google.android.exoplayer2.mediacodec;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.common.base.Ascii;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.VParceledListSlice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p013c.p017b.p018a.p019a.p034f.C0896e;
import p013c.p017b.p018a.p019a.p034f.C0898g;

@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class MediaCodecUtil {

    /* renamed from: a */
    public static final Pattern f16186a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b */
    public static final HashMap<CodecKey, List<MediaCodecInfo>> f16187b = new HashMap<>();

    /* renamed from: c */
    public static int f16188c = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CodecKey {

        /* renamed from: a */
        public final String f16189a;

        /* renamed from: b */
        public final boolean f16190b;

        /* renamed from: c */
        public final boolean f16191c;

        public CodecKey(String str, boolean z, boolean z2) {
            this.f16189a = str;
            this.f16190b = z;
            this.f16191c = z2;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != CodecKey.class) {
                return false;
            }
            CodecKey codecKey = (CodecKey) obj;
            return TextUtils.equals(this.f16189a, codecKey.f16189a) && this.f16190b == codecKey.f16190b && this.f16191c == codecKey.f16191c;
        }

        public int hashCode() {
            int i = 1231;
            int hashCode = (((this.f16189a.hashCode() + 31) * 31) + (this.f16190b ? 1231 : 1237)) * 31;
            if (!this.f16191c) {
                i = 1237;
            }
            return hashCode + i;
        }
    }

    /* loaded from: classes.dex */
    public static class DecoderQueryException extends Exception {
        public DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface MediaCodecListCompat {
        /* renamed from: a */
        int mo28526a();

        /* renamed from: a */
        MediaCodecInfo mo28525a(int i);

        /* renamed from: a */
        boolean mo28524a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: b */
        boolean mo28523b();

        /* renamed from: b */
        boolean mo28522b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MediaCodecListCompatV16 implements MediaCodecListCompat {
        public MediaCodecListCompatV16() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: a */
        public int mo28526a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: b */
        public boolean mo28523b() {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: b */
        public boolean mo28522b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: a */
        public MediaCodecInfo mo28525a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: a */
        public boolean mo28524a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface ScoreProvider<T> {
        /* renamed from: a */
        int mo28520a(T t);
    }

    /* renamed from: a */
    public static int m28564a(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return SKWinNTUtils.MEM_DECOMMIT;
            case 15:
                return SKWinNTUtils.MEM_RELEASE;
            case 16:
                return 65536;
            case 17:
                return VParceledListSlice.MAX_FIRST_IPC_SIZE;
            case 18:
                return 262144;
            case 19:
                return SKWinNTUtils.MEM_RESET;
            case 20:
                return SKWinNTUtils.MEM_TOP_DOWN;
            case 21:
                return 2097152;
            case 22:
                return SKWinNTUtils.MEM_PHYSICAL;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    @Nullable
    /* renamed from: a */
    public static MediaCodecInfo m28565a() throws DecoderQueryException {
        return m28553a("audio/raw", false, false);
    }

    /* renamed from: b */
    public static int m28547b(int i) {
        switch (i) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i) {
                                            case 50:
                                                return SKWinNTUtils.MEM_DECOMMIT;
                                            case 51:
                                                return SKWinNTUtils.MEM_RELEASE;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* renamed from: b */
    public static synchronized List<MediaCodecInfo> m28543b(String str, boolean z, boolean z2) throws DecoderQueryException {
        MediaCodecListCompat mediaCodecListCompat;
        synchronized (MediaCodecUtil.class) {
            CodecKey codecKey = new CodecKey(str, z, z2);
            List<MediaCodecInfo> list = f16187b.get(codecKey);
            if (list != null) {
                return list;
            }
            if (Util.f19577a >= 21) {
                mediaCodecListCompat = new MediaCodecListCompatV21(z, z2);
            } else {
                mediaCodecListCompat = new MediaCodecListCompatV16();
            }
            ArrayList<MediaCodecInfo> a = m28557a(codecKey, mediaCodecListCompat);
            if (z && a.isEmpty() && 21 <= Util.f19577a && Util.f19577a <= 23) {
                a = m28557a(codecKey, new MediaCodecListCompatV16());
                if (!a.isEmpty()) {
                    String str2 = a.get(0).f16094a;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                    sb.append("MediaCodecList API didn't list secure decoder for: ");
                    sb.append(str);
                    sb.append(". Assuming: ");
                    sb.append(str2);
                    Log.m25592d("MediaCodecUtil", sb.toString());
                }
            }
            m28554a(str, a);
            List<MediaCodecInfo> unmodifiableList = Collections.unmodifiableList(a);
            f16187b.put(codecKey, unmodifiableList);
            return unmodifiableList;
        }
    }

    /* renamed from: c */
    public static int m28541c(int i) {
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
            case SKWinNTUtils.MEM_DECOMMIT /* 16384 */:
                return 5652480;
            case SKWinNTUtils.MEM_RELEASE /* 32768 */:
            case 65536:
                return 9437184;
            case VParceledListSlice.MAX_FIRST_IPC_SIZE /* 131072 */:
            case 262144:
            case SKWinNTUtils.MEM_RESET /* 524288 */:
                return 35651584;
            default:
                return -1;
        }
    }

    /* renamed from: c */
    public static boolean m28540c(MediaCodecInfo mediaCodecInfo) {
        if (Util.f19577a >= 29) {
            return m28536d(mediaCodecInfo);
        }
        return !m28533e(mediaCodecInfo);
    }

    /* renamed from: d */
    public static int m28537d(int i) {
        if (i == 66) {
            return 1;
        }
        if (i == 77) {
            return 2;
        }
        if (i == 88) {
            return 4;
        }
        if (i == 100) {
            return 8;
        }
        if (i == 110) {
            return 16;
        }
        if (i != 122) {
            return i != 244 ? -1 : 64;
        }
        return 32;
    }

    /* renamed from: d */
    public static boolean m28536d(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* renamed from: e */
    public static int m28534e(int i) {
        int i2 = 17;
        if (i != 17) {
            i2 = 20;
            if (i != 20) {
                i2 = 23;
                if (i != 23) {
                    i2 = 29;
                    if (i != 29) {
                        i2 = 39;
                        if (i != 39) {
                            i2 = 42;
                            if (i != 42) {
                                switch (i) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i2;
    }

    /* renamed from: e */
    public static boolean m28533e(MediaCodecInfo mediaCodecInfo) {
        if (Util.f19577a >= 29) {
            return m28530f(mediaCodecInfo);
        }
        String a = Ascii.m19140a(mediaCodecInfo.getName());
        if (a.startsWith("arc.")) {
            return false;
        }
        return a.startsWith("omx.google.") || a.startsWith("omx.ffmpeg.") || (a.startsWith("omx.sec.") && a.contains(".sw.")) || a.equals("omx.qcom.video.decoder.hevcswvdec") || a.startsWith("c2.android.") || a.startsWith("c2.google.") || (!a.startsWith("omx.") && !a.startsWith("c2."));
    }

    /* renamed from: f */
    public static int m28531f(int i) {
        if (i == 10) {
            return 1;
        }
        if (i == 11) {
            return 2;
        }
        if (i == 20) {
            return 4;
        }
        if (i == 21) {
            return 8;
        }
        if (i == 30) {
            return 16;
        }
        if (i == 31) {
            return 32;
        }
        if (i == 40) {
            return 64;
        }
        if (i == 41) {
            return 128;
        }
        if (i == 50) {
            return 256;
        }
        if (i == 51) {
            return 512;
        }
        switch (i) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    /* renamed from: f */
    public static boolean m28530f(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* renamed from: g */
    public static int m28529g(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? -1 : 8;
        }
        return 4;
    }

    /* renamed from: g */
    public static boolean m28528g(MediaCodecInfo mediaCodecInfo) {
        if (Util.f19577a >= 29) {
            return m28527h(mediaCodecInfo);
        }
        String a = Ascii.m19140a(mediaCodecInfo.getName());
        return !a.startsWith("omx.google.") && !a.startsWith("c2.android.") && !a.startsWith("c2.google.");
    }

    /* renamed from: h */
    public static boolean m28527h(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MediaCodecListCompatV21 implements MediaCodecListCompat {

        /* renamed from: a */
        public final int f16192a;
        @Nullable

        /* renamed from: b */
        public MediaCodecInfo[] f16193b;

        public MediaCodecListCompatV21(boolean z, boolean z2) {
            this.f16192a = (z || z2) ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: a */
        public int mo28526a() {
            m28521c();
            return this.f16193b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: b */
        public boolean mo28523b() {
            return true;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: b */
        public boolean mo28522b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        /* renamed from: c */
        public final void m28521c() {
            if (this.f16193b == null) {
                this.f16193b = new MediaCodecList(this.f16192a).getCodecInfos();
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: a */
        public MediaCodecInfo mo28525a(int i) {
            m28521c();
            return this.f16193b[i];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* renamed from: a */
        public boolean mo28524a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }
    }

    @Nullable
    /* renamed from: a */
    public static MediaCodecInfo m28553a(String str, boolean z, boolean z2) throws DecoderQueryException {
        List<MediaCodecInfo> b = m28543b(str, z, z2);
        if (b.isEmpty()) {
            return null;
        }
        return b.get(0);
    }

    @Nullable
    /* renamed from: d */
    public static Pair<Integer, Integer> m28535d(String str, String[] strArr) {
        if (strArr.length < 4) {
            String valueOf = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(valueOf) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        int i = 1;
        Matcher matcher = f16186a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String valueOf2 = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(valueOf2) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        String group = matcher.group(1);
        if (!"1".equals(group)) {
            if ("2".equals(group)) {
                i = 2;
            } else {
                String valueOf3 = String.valueOf(group);
                Log.m25592d("MediaCodecUtil", valueOf3.length() != 0 ? "Unknown HEVC profile string: ".concat(valueOf3) : new String("Unknown HEVC profile string: "));
                return null;
            }
        }
        String str2 = strArr[3];
        Integer c = m28539c(str2);
        if (c != null) {
            return new Pair<>(Integer.valueOf(i), c);
        }
        String valueOf4 = String.valueOf(str2);
        Log.m25592d("MediaCodecUtil", valueOf4.length() != 0 ? "Unknown HEVC level string: ".concat(valueOf4) : new String("Unknown HEVC level string: "));
        return null;
    }

    @CheckResult
    /* renamed from: a */
    public static List<MediaCodecInfo> m28550a(List<MediaCodecInfo> list, final Format format) {
        ArrayList arrayList = new ArrayList(list);
        m28549a(arrayList, new ScoreProvider() { // from class: c.b.a.a.f.f
            @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider
            /* renamed from: a */
            public final int mo28520a(Object obj) {
                return MediaCodecUtil.m28559a(Format.this, (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) obj);
            }
        });
        return arrayList;
    }

    @Nullable
    /* renamed from: c */
    public static Pair<Integer, Integer> m28538c(String str, String[] strArr) {
        if (strArr.length < 3) {
            String valueOf = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(valueOf) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        Matcher matcher = f16186a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String valueOf2 = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(valueOf2) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        String group = matcher.group(1);
        Integer b = m28544b(group);
        if (b == null) {
            String valueOf3 = String.valueOf(group);
            Log.m25592d("MediaCodecUtil", valueOf3.length() != 0 ? "Unknown Dolby Vision profile string: ".concat(valueOf3) : new String("Unknown Dolby Vision profile string: "));
            return null;
        }
        String str2 = strArr[2];
        Integer a = m28555a(str2);
        if (a != null) {
            return new Pair<>(b, a);
        }
        String valueOf4 = String.valueOf(str2);
        Log.m25592d("MediaCodecUtil", valueOf4.length() != 0 ? "Unknown Dolby Vision level string: ".concat(valueOf4) : new String("Unknown Dolby Vision level string: "));
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ int m28559a(Format format, MediaCodecInfo mediaCodecInfo) {
        try {
            return mediaCodecInfo.m28644b(format) ? 1 : 0;
        } catch (DecoderQueryException unused) {
            return -1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
        if (r3.equals("avc1") != false) goto L32;
     */
    @androidx.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> m28560a(com.google.android.exoplayer2.Format r6) {
        /*
            java.lang.String r0 = r6.f13929i
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r2 = "\\."
            java.lang.String[] r0 = r0.split(r2)
            java.lang.String r2 = r6.f13932l
            java.lang.String r3 = "video/dolby-vision"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L1d
            java.lang.String r6 = r6.f13929i
            android.util.Pair r6 = m28538c(r6, r0)
            return r6
        L1d:
            r2 = 0
            r3 = r0[r2]
            r4 = -1
            int r5 = r3.hashCode()
            switch(r5) {
                case 3004662: goto L64;
                case 3006243: goto L5b;
                case 3006244: goto L51;
                case 3199032: goto L47;
                case 3214780: goto L3d;
                case 3356560: goto L33;
                case 3624515: goto L29;
                default: goto L28;
            }
        L28:
            goto L6e
        L29:
            java.lang.String r2 = "vp09"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L6e
            r2 = 2
            goto L6f
        L33:
            java.lang.String r2 = "mp4a"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L6e
            r2 = 6
            goto L6f
        L3d:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L6e
            r2 = 4
            goto L6f
        L47:
            java.lang.String r2 = "hev1"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L6e
            r2 = 3
            goto L6f
        L51:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L6e
            r2 = 1
            goto L6f
        L5b:
            java.lang.String r5 = "avc1"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L6e
            goto L6f
        L64:
            java.lang.String r2 = "av01"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L6e
            r2 = 5
            goto L6f
        L6e:
            r2 = -1
        L6f:
            switch(r2) {
                case 0: goto L91;
                case 1: goto L91;
                case 2: goto L8a;
                case 3: goto L83;
                case 4: goto L83;
                case 5: goto L7a;
                case 6: goto L73;
                default: goto L72;
            }
        L72:
            return r1
        L73:
            java.lang.String r6 = r6.f13929i
            android.util.Pair r6 = m28552a(r6, r0)
            return r6
        L7a:
            java.lang.String r1 = r6.f13929i
            com.google.android.exoplayer2.video.ColorInfo r6 = r6.f13944x
            android.util.Pair r6 = m28551a(r1, r0, r6)
            return r6
        L83:
            java.lang.String r6 = r6.f13929i
            android.util.Pair r6 = m28535d(r6, r0)
            return r6
        L8a:
            java.lang.String r6 = r6.f13929i
            android.util.Pair r6 = m28532e(r6, r0)
            return r6
        L91:
            java.lang.String r6 = r6.f13929i
            android.util.Pair r6 = m28542b(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.m28560a(com.google.android.exoplayer2.Format):android.util.Pair");
    }

    @Nullable
    /* renamed from: e */
    public static Pair<Integer, Integer> m28532e(String str, String[] strArr) {
        if (strArr.length < 3) {
            String valueOf = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(valueOf) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
        try {
            int parseInt = Integer.parseInt(strArr[1]);
            int parseInt2 = Integer.parseInt(strArr[2]);
            int g = m28529g(parseInt);
            if (g == -1) {
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unknown VP9 profile: ");
                sb.append(parseInt);
                Log.m25592d("MediaCodecUtil", sb.toString());
                return null;
            }
            int f = m28531f(parseInt2);
            if (f != -1) {
                return new Pair<>(Integer.valueOf(g), Integer.valueOf(f));
            }
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Unknown VP9 level: ");
            sb2.append(parseInt2);
            Log.m25592d("MediaCodecUtil", sb2.toString());
            return null;
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(valueOf2) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
    }

    @Nullable
    /* renamed from: c */
    public static Integer m28539c(@Nullable String str) {
        if (str == null) {
            return null;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 70821:
                if (str.equals("H30")) {
                    c = '\r';
                    break;
                }
                break;
            case 70914:
                if (str.equals("H60")) {
                    c = 14;
                    break;
                }
                break;
            case 70917:
                if (str.equals("H63")) {
                    c = 15;
                    break;
                }
                break;
            case 71007:
                if (str.equals("H90")) {
                    c = 16;
                    break;
                }
                break;
            case 71010:
                if (str.equals("H93")) {
                    c = 17;
                    break;
                }
                break;
            case 74665:
                if (str.equals("L30")) {
                    c = 0;
                    break;
                }
                break;
            case 74758:
                if (str.equals("L60")) {
                    c = 1;
                    break;
                }
                break;
            case 74761:
                if (str.equals("L63")) {
                    c = 2;
                    break;
                }
                break;
            case 74851:
                if (str.equals("L90")) {
                    c = 3;
                    break;
                }
                break;
            case 74854:
                if (str.equals("L93")) {
                    c = 4;
                    break;
                }
                break;
            case 2193639:
                if (str.equals("H120")) {
                    c = 18;
                    break;
                }
                break;
            case 2193642:
                if (str.equals("H123")) {
                    c = 19;
                    break;
                }
                break;
            case 2193732:
                if (str.equals("H150")) {
                    c = 20;
                    break;
                }
                break;
            case 2193735:
                if (str.equals("H153")) {
                    c = 21;
                    break;
                }
                break;
            case 2193738:
                if (str.equals("H156")) {
                    c = 22;
                    break;
                }
                break;
            case 2193825:
                if (str.equals("H180")) {
                    c = 23;
                    break;
                }
                break;
            case 2193828:
                if (str.equals("H183")) {
                    c = 24;
                    break;
                }
                break;
            case 2193831:
                if (str.equals("H186")) {
                    c = 25;
                    break;
                }
                break;
            case 2312803:
                if (str.equals("L120")) {
                    c = 5;
                    break;
                }
                break;
            case 2312806:
                if (str.equals("L123")) {
                    c = 6;
                    break;
                }
                break;
            case 2312896:
                if (str.equals("L150")) {
                    c = 7;
                    break;
                }
                break;
            case 2312899:
                if (str.equals("L153")) {
                    c = '\b';
                    break;
                }
                break;
            case 2312902:
                if (str.equals("L156")) {
                    c = '\t';
                    break;
                }
                break;
            case 2312989:
                if (str.equals("L180")) {
                    c = '\n';
                    break;
                }
                break;
            case 2312992:
                if (str.equals("L183")) {
                    c = 11;
                    break;
                }
                break;
            case 2312995:
                if (str.equals("L186")) {
                    c = '\f';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 4;
            case 2:
                return 16;
            case 3:
                return 64;
            case 4:
                return 256;
            case 5:
                return 1024;
            case 6:
                return 4096;
            case 7:
                return Integer.valueOf((int) SKWinNTUtils.MEM_DECOMMIT);
            case '\b':
                return 65536;
            case '\t':
                return 262144;
            case '\n':
                return Integer.valueOf((int) SKWinNTUtils.MEM_TOP_DOWN);
            case 11:
                return Integer.valueOf((int) SKWinNTUtils.MEM_PHYSICAL);
            case '\f':
                return Integer.valueOf((int) SKWinNTUtils.MEM_RESET_UNDO);
            case '\r':
                return 2;
            case 14:
                return 8;
            case 15:
                return 32;
            case 16:
                return 128;
            case 17:
                return 512;
            case 18:
                return 2048;
            case 19:
                return 8192;
            case 20:
                return Integer.valueOf((int) SKWinNTUtils.MEM_RELEASE);
            case 21:
                return Integer.valueOf((int) VParceledListSlice.MAX_FIRST_IPC_SIZE);
            case 22:
                return Integer.valueOf((int) SKWinNTUtils.MEM_RESET);
            case 23:
                return 2097152;
            case 24:
                return 8388608;
            case 25:
                return 33554432;
            default:
                return null;
        }
    }

    /* renamed from: a */
    public static ArrayList<MediaCodecInfo> m28557a(CodecKey codecKey, MediaCodecListCompat mediaCodecListCompat) throws DecoderQueryException {
        boolean z;
        int i;
        int i2;
        String a;
        String str;
        String str2;
        Exception e;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean a2;
        boolean b;
        try {
            ArrayList<MediaCodecInfo> arrayList = new ArrayList<>();
            String str3 = codecKey.f16189a;
            int a3 = mediaCodecListCompat.mo28526a();
            boolean b2 = mediaCodecListCompat.mo28523b();
            int i3 = 0;
            while (i3 < a3) {
                MediaCodecInfo a4 = mediaCodecListCompat.mo28525a(i3);
                if (!m28563a(a4)) {
                    String name = a4.getName();
                    if (m28561a(a4, name, b2, str3) && (a = m28562a(a4, name, str3)) != null) {
                        try {
                            capabilitiesForType = a4.getCapabilitiesForType(a);
                            a2 = mediaCodecListCompat.mo28524a("tunneled-playback", a, capabilitiesForType);
                            b = mediaCodecListCompat.mo28522b("tunneled-playback", a, capabilitiesForType);
                        } catch (Exception e2) {
                            e = e2;
                            str2 = a;
                            str = name;
                            i = i3;
                            z = b2;
                            i2 = a3;
                        }
                        if ((codecKey.f16191c || !b) && (!codecKey.f16191c || a2)) {
                            boolean a5 = mediaCodecListCompat.mo28524a("secure-playback", a, capabilitiesForType);
                            boolean b3 = mediaCodecListCompat.mo28522b("secure-playback", a, capabilitiesForType);
                            if ((codecKey.f16190b || !b3) && (!codecKey.f16190b || a5)) {
                                boolean c = m28540c(a4);
                                boolean e3 = m28533e(a4);
                                boolean g = m28528g(a4);
                                if ((!b2 || codecKey.f16190b != a5) && (b2 || codecKey.f16190b)) {
                                    str2 = a;
                                    str = name;
                                    i = i3;
                                    z = b2;
                                    i2 = a3;
                                    if (!z && a5) {
                                        arrayList.add(MediaCodecInfo.m28648a(String.valueOf(str).concat(".secure"), str3, str2, capabilitiesForType, c, e3, g, false, true));
                                        return arrayList;
                                    }
                                    i3 = i + 1;
                                    a3 = i2;
                                    b2 = z;
                                } else {
                                    str2 = a;
                                    str = name;
                                    i = i3;
                                    z = b2;
                                    i2 = a3;
                                    try {
                                        arrayList.add(MediaCodecInfo.m28648a(name, str3, a, capabilitiesForType, c, e3, g, false, false));
                                    } catch (Exception e4) {
                                        e = e4;
                                        if (Util.f19577a > 23 || arrayList.isEmpty()) {
                                            String str4 = str;
                                            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 25 + String.valueOf(str2).length());
                                            sb.append("Failed to query codec ");
                                            sb.append(str4);
                                            sb.append(" (");
                                            sb.append(str2);
                                            sb.append(")");
                                            Log.m25596b("MediaCodecUtil", sb.toString());
                                            throw e;
                                        }
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 46);
                                        sb2.append("Skipping codec ");
                                        sb2.append(str);
                                        sb2.append(" (failed to query capabilities)");
                                        Log.m25596b("MediaCodecUtil", sb2.toString());
                                        i3 = i + 1;
                                        a3 = i2;
                                        b2 = z;
                                    }
                                    i3 = i + 1;
                                    a3 = i2;
                                    b2 = z;
                                }
                            }
                        }
                    }
                }
                i = i3;
                z = b2;
                i2 = a3;
                i3 = i + 1;
                a3 = i2;
                b2 = z;
            }
            return arrayList;
        } catch (Exception e5) {
            throw new DecoderQueryException(e5);
        }
    }

    /* renamed from: b */
    public static int m28548b() throws DecoderQueryException {
        if (f16188c == -1) {
            int i = 0;
            MediaCodecInfo a = m28553a("video/avc", false, false);
            if (a != null) {
                MediaCodecInfo.CodecProfileLevel[] a2 = a.m28659a();
                int length = a2.length;
                int i2 = 0;
                while (i < length) {
                    i2 = Math.max(m28541c(a2[i].level), i2);
                    i++;
                }
                i = Math.max(i2, Util.f19577a >= 21 ? 345600 : 172800);
            }
            f16188c = i;
        }
        return f16188c;
    }

    /* renamed from: b */
    public static /* synthetic */ int m28545b(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.f16094a.startsWith("OMX.google") ? 1 : 0;
    }

    /* renamed from: b */
    public static boolean m28546b(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    @Nullable
    /* renamed from: b */
    public static Pair<Integer, Integer> m28542b(String str, String[] strArr) {
        int i;
        int i2;
        if (strArr.length < 2) {
            String valueOf = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(valueOf) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i2 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i = Integer.parseInt(strArr[1].substring(4), 16);
            } else if (strArr.length >= 3) {
                i2 = Integer.parseInt(strArr[1]);
                i = Integer.parseInt(strArr[2]);
            } else {
                String valueOf2 = String.valueOf(str);
                Log.m25592d("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(valueOf2) : new String("Ignoring malformed AVC codec string: "));
                return null;
            }
            int d = m28537d(i2);
            if (d == -1) {
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unknown AVC profile: ");
                sb.append(i2);
                Log.m25592d("MediaCodecUtil", sb.toString());
                return null;
            }
            int b = m28547b(i);
            if (b != -1) {
                return new Pair<>(Integer.valueOf(d), Integer.valueOf(b));
            }
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Unknown AVC level: ");
            sb2.append(i);
            Log.m25592d("MediaCodecUtil", sb2.toString());
            return null;
        } catch (NumberFormatException unused) {
            String valueOf3 = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf3.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(valueOf3) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public static Integer m28544b(@Nullable String str) {
        if (str == null) {
            return null;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 1536:
                if (str.equals("00")) {
                    c = 0;
                    break;
                }
                break;
            case 1537:
                if (str.equals("01")) {
                    c = 1;
                    break;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    c = 2;
                    break;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    c = 3;
                    break;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    c = 4;
                    break;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    c = 5;
                    break;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    c = 6;
                    break;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    c = 7;
                    break;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    c = '\b';
                    break;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    c = '\t';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case '\b':
                return 256;
            case '\t':
                return 512;
            default:
                return null;
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m28562a(MediaCodecInfo mediaCodecInfo, String str, String str2) {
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

    /* renamed from: a */
    public static boolean m28561a(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        if (Util.f19577a < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (Util.f19577a < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str) && ("a70".equals(Util.f19578b) || ("Xiaomi".equals(Util.f19579c) && Util.f19578b.startsWith("HM")))) {
            return false;
        }
        if (Util.f19577a == 16 && "OMX.qcom.audio.decoder.mp3".equals(str) && ("dlxu".equals(Util.f19578b) || "protou".equals(Util.f19578b) || "ville".equals(Util.f19578b) || "villeplus".equals(Util.f19578b) || "villec2".equals(Util.f19578b) || Util.f19578b.startsWith("gee") || "C6602".equals(Util.f19578b) || "C6603".equals(Util.f19578b) || "C6606".equals(Util.f19578b) || "C6616".equals(Util.f19578b) || "L36h".equals(Util.f19578b) || "SO-02E".equals(Util.f19578b))) {
            return false;
        }
        if (Util.f19577a == 16 && "OMX.qcom.audio.decoder.aac".equals(str) && ("C1504".equals(Util.f19578b) || "C1505".equals(Util.f19578b) || "C1604".equals(Util.f19578b) || "C1605".equals(Util.f19578b))) {
            return false;
        }
        if (Util.f19577a < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Util.f19579c) && (Util.f19578b.startsWith("zeroflte") || Util.f19578b.startsWith("zerolte") || Util.f19578b.startsWith("zenlte") || "SC-05G".equals(Util.f19578b) || "marinelteatt".equals(Util.f19578b) || "404SC".equals(Util.f19578b) || "SC-04G".equals(Util.f19578b) || "SCV31".equals(Util.f19578b)))) {
            return false;
        }
        if (Util.f19577a <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(Util.f19579c) && (Util.f19578b.startsWith("d2") || Util.f19578b.startsWith("serrano") || Util.f19578b.startsWith("jflte") || Util.f19578b.startsWith("santos") || Util.f19578b.startsWith("t0"))) {
            return false;
        }
        if (Util.f19577a > 19 || !Util.f19578b.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(str)) {
            return !"audio/eac3-joc".equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str);
        }
        return false;
    }

    /* renamed from: a */
    public static void m28554a(String str, List<MediaCodecInfo> list) {
        if ("audio/raw".equals(str)) {
            if (Util.f19577a < 26 && Util.f19578b.equals("R9") && list.size() == 1 && list.get(0).f16094a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(MediaCodecInfo.m28648a("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            m28549a(list, C0898g.f6783a);
        }
        if (Util.f19577a < 21 && list.size() > 1) {
            String str2 = list.get(0).f16094a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m28549a(list, C0896e.f6781a);
            }
        }
        if (Util.f19577a < 30 && list.size() > 1 && "OMX.qti.audio.decoder.flac".equals(list.get(0).f16094a)) {
            list.add(list.remove(0));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m28558a(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f16094a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Util.f19577a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* renamed from: a */
    public static boolean m28563a(MediaCodecInfo mediaCodecInfo) {
        return Util.f19577a >= 29 && m28546b(mediaCodecInfo);
    }

    @Nullable
    /* renamed from: a */
    public static Pair<Integer, Integer> m28551a(String str, String[] strArr, @Nullable ColorInfo colorInfo) {
        int i;
        if (strArr.length < 4) {
            String valueOf = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(valueOf) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
        int i2 = 1;
        try {
            int parseInt = Integer.parseInt(strArr[1]);
            int parseInt2 = Integer.parseInt(strArr[2].substring(0, 2));
            int parseInt3 = Integer.parseInt(strArr[3]);
            if (parseInt != 0) {
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unknown AV1 profile: ");
                sb.append(parseInt);
                Log.m25592d("MediaCodecUtil", sb.toString());
                return null;
            } else if (parseInt3 == 8 || parseInt3 == 10) {
                if (parseInt3 != 8) {
                    i2 = (colorInfo == null || !(colorInfo.f19601d != null || (i = colorInfo.f19600c) == 7 || i == 6)) ? 2 : 4096;
                }
                int a = m28564a(parseInt2);
                if (a != -1) {
                    return new Pair<>(Integer.valueOf(i2), Integer.valueOf(a));
                }
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown AV1 level: ");
                sb2.append(parseInt2);
                Log.m25592d("MediaCodecUtil", sb2.toString());
                return null;
            } else {
                StringBuilder sb3 = new StringBuilder(34);
                sb3.append("Unknown AV1 bit depth: ");
                sb3.append(parseInt3);
                Log.m25592d("MediaCodecUtil", sb3.toString());
                return null;
            }
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(valueOf2) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    public static Pair<Integer, Integer> m28552a(String str, String[] strArr) {
        int e;
        if (strArr.length != 3) {
            String valueOf = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(valueOf) : new String("Ignoring malformed MP4A codec string: "));
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(MimeTypes.m25582a(Integer.parseInt(strArr[1], 16))) && (e = m28534e(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(e), 0);
            }
        } catch (NumberFormatException unused) {
            String valueOf2 = String.valueOf(str);
            Log.m25592d("MediaCodecUtil", valueOf2.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(valueOf2) : new String("Ignoring malformed MP4A codec string: "));
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ int m28556a(ScoreProvider scoreProvider, Object obj, Object obj2) {
        return scoreProvider.mo28520a(obj2) - scoreProvider.mo28520a(obj);
    }

    /* renamed from: a */
    public static <T> void m28549a(List<T> list, final ScoreProvider<T> scoreProvider) {
        Collections.sort(list, new Comparator() { // from class: c.b.a.a.f.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.m28556a(MediaCodecUtil.ScoreProvider.this, obj, obj2);
            }
        });
    }

    @Nullable
    /* renamed from: a */
    public static Integer m28555a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        char c = 65535;
        int hashCode = str.hashCode();
        switch (hashCode) {
            case 1537:
                if (str.equals("01")) {
                    c = 0;
                    break;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    c = 1;
                    break;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    c = 2;
                    break;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    c = 3;
                    break;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    c = 4;
                    break;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    c = 5;
                    break;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    c = 6;
                    break;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    c = 7;
                    break;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    c = '\b';
                    break;
                }
                break;
            default:
                switch (hashCode) {
                    case 1567:
                        if (str.equals("10")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 1568:
                        if (str.equals("11")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 1569:
                        if (str.equals("12")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 1570:
                        if (str.equals("13")) {
                            c = '\f';
                            break;
                        }
                        break;
                }
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case '\b':
                return 256;
            case '\t':
                return 512;
            case '\n':
                return 1024;
            case 11:
                return 2048;
            case '\f':
                return 4096;
            default:
                return null;
        }
    }
}
