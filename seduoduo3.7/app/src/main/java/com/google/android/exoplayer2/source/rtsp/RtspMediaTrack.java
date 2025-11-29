package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public final class RtspMediaTrack {

    /* renamed from: a */
    public final RtpPayloadFormat f17784a;

    /* renamed from: b */
    public final Uri f17785b;

    public RtspMediaTrack(MediaDescription mediaDescription, Uri uri) {
        Assertions.m25714a(mediaDescription.f17647i.containsKey("control"));
        this.f17784a = m27146a(mediaDescription);
        String str = mediaDescription.f17647i.get("control");
        Util.m25335a(str);
        this.f17785b = m27149a(uri, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
        if (r1.equals("audio/ac3") != false) goto L28;
     */
    @androidx.annotation.VisibleForTesting
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat m27146a(com.google.android.exoplayer2.source.rtsp.MediaDescription r11) {
        /*
            com.google.android.exoplayer2.Format$Builder r0 = new com.google.android.exoplayer2.Format$Builder
            r0.<init>()
            int r1 = r11.f17643e
            if (r1 <= 0) goto Lc
            r0.m30518b(r1)
        Lc:
            com.google.common.collect.ImmutableMap<java.lang.String, java.lang.String> r1 = r11.f17647i
            java.lang.String r2 = "rtpmap"
            boolean r1 = r1.containsKey(r2)
            com.google.android.exoplayer2.util.Assertions.m25714a(r1)
            com.google.common.collect.ImmutableMap<java.lang.String, java.lang.String> r1 = r11.f17647i
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            com.google.android.exoplayer2.util.Util.m25335a(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = " "
            java.lang.String[] r1 = com.google.android.exoplayer2.util.Util.m25330a(r1, r2)
            int r1 = r1.length
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 != r2) goto L32
            r1 = 1
            goto L33
        L32:
            r1 = 0
        L33:
            com.google.android.exoplayer2.util.Assertions.m25714a(r1)
            com.google.android.exoplayer2.source.rtsp.MediaDescription$RtpMapAttribute r1 = r11.f17648j
            int r5 = r1.f17658a
            java.lang.String r1 = r1.f17659b
            java.lang.String r1 = com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat.m27283a(r1)
            r0.m30504f(r1)
            com.google.android.exoplayer2.source.rtsp.MediaDescription$RtpMapAttribute r6 = r11.f17648j
            int r6 = r6.f17660c
            java.lang.String r7 = r11.f17639a
            java.lang.String r8 = "audio"
            boolean r7 = r8.equals(r7)
            r8 = -1
            if (r7 == 0) goto L62
            com.google.android.exoplayer2.source.rtsp.MediaDescription$RtpMapAttribute r7 = r11.f17648j
            int r7 = r7.f17661d
            int r7 = m27150a(r7, r1)
            com.google.android.exoplayer2.Format$Builder r9 = r0.m30491m(r6)
            r9.m30515c(r7)
            goto L63
        L62:
            r7 = -1
        L63:
            com.google.common.collect.ImmutableMap r11 = r11.m27342a()
            int r9 = r1.hashCode()
            r10 = -53558318(0xfffffffffccec3d2, float:-8.588679E36)
            if (r9 == r10) goto L8e
            r10 = 187078296(0xb269698, float:3.208373E-32)
            if (r9 == r10) goto L85
            r2 = 1331836730(0x4f62373a, float:3.79527014E9)
            if (r9 == r2) goto L7b
            goto L98
        L7b:
            java.lang.String r2 = "video/avc"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L98
            r2 = 1
            goto L99
        L85:
            java.lang.String r9 = "audio/ac3"
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L98
            goto L99
        L8e:
            java.lang.String r2 = "audio/mp4a-latm"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L98
            r2 = 0
            goto L99
        L98:
            r2 = -1
        L99:
            if (r2 == 0) goto Laa
            if (r2 == r4) goto L9e
            goto Lbd
        L9e:
            boolean r1 = r11.isEmpty()
            r1 = r1 ^ r4
            com.google.android.exoplayer2.util.Assertions.m25714a(r1)
            m27148a(r0, r11)
            goto Lbd
        Laa:
            if (r7 == r8) goto Lae
            r1 = 1
            goto Laf
        Lae:
            r1 = 0
        Laf:
            com.google.android.exoplayer2.util.Assertions.m25714a(r1)
            boolean r1 = r11.isEmpty()
            r1 = r1 ^ r4
            com.google.android.exoplayer2.util.Assertions.m25714a(r1)
            m27147a(r0, r11, r7, r6)
        Lbd:
            if (r6 <= 0) goto Lc1
            r1 = 1
            goto Lc2
        Lc1:
            r1 = 0
        Lc2:
            com.google.android.exoplayer2.util.Assertions.m25714a(r1)
            r1 = 96
            if (r5 < r1) goto Lca
            r3 = 1
        Lca:
            com.google.android.exoplayer2.util.Assertions.m25714a(r3)
            com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat r1 = new com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat
            com.google.android.exoplayer2.Format r0 = r0.m30531a()
            r1.<init>(r0, r5, r6, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.rtsp.RtspMediaTrack.m27146a(com.google.android.exoplayer2.source.rtsp.MediaDescription):com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat");
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RtspMediaTrack.class != obj.getClass()) {
            return false;
        }
        RtspMediaTrack rtspMediaTrack = (RtspMediaTrack) obj;
        return this.f17784a.equals(rtspMediaTrack.f17784a) && this.f17785b.equals(rtspMediaTrack.f17785b);
    }

    public int hashCode() {
        return ((TbsListener.ErrorCode.INCR_UPDATE_FAIL + this.f17784a.hashCode()) * 31) + this.f17785b.hashCode();
    }

    /* renamed from: a */
    public static int m27150a(int i, String str) {
        return i != -1 ? i : str.equals("audio/ac3") ? 6 : 1;
    }

    /* renamed from: a */
    public static void m27147a(Format.Builder builder, ImmutableMap<String, String> immutableMap, int i, int i2) {
        Assertions.m25714a(immutableMap.containsKey("profile-level-id"));
        String str = immutableMap.get("profile-level-id");
        Assertions.m25717a(str);
        String valueOf = String.valueOf(str);
        builder.m30522a(valueOf.length() != 0 ? "mp4a.40.".concat(valueOf) : new String("mp4a.40."));
        builder.m30521a(ImmutableList.m18417b(AacUtil.m29911a(i2, i)));
    }

    /* renamed from: a */
    public static void m27148a(Format.Builder builder, ImmutableMap<String, String> immutableMap) {
        Assertions.m25714a(immutableMap.containsKey("sprop-parameter-sets"));
        String str = immutableMap.get("sprop-parameter-sets");
        Assertions.m25717a(str);
        String[] a = Util.m25330a(str, ",");
        Assertions.m25714a(a.length == 2);
        ImmutableList a2 = ImmutableList.m18425a(m27145a(a[0]), m27145a(a[1]));
        builder.m30521a(a2);
        byte[] bArr = a2.get(0);
        NalUnitUtil.SpsData c = NalUnitUtil.m25552c(bArr, NalUnitUtil.f19495a.length, bArr.length);
        builder.m30519b(c.f19508g);
        builder.m30506f(c.f19507f);
        builder.m30485p(c.f19506e);
        String str2 = immutableMap.get("profile-level-id");
        if (str2 != null) {
            String valueOf = String.valueOf(str2);
            builder.m30522a(valueOf.length() != 0 ? "avc1.".concat(valueOf) : new String("avc1."));
            return;
        }
        builder.m30522a(CodecSpecificDataUtil.m25702a(c.f19502a, c.f19503b, c.f19504c));
    }

    /* renamed from: a */
    public static byte[] m27145a(String str) {
        byte[] decode = Base64.decode(str, 0);
        int length = decode.length;
        byte[] bArr = NalUnitUtil.f19495a;
        byte[] bArr2 = new byte[length + bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(decode, 0, bArr2, NalUnitUtil.f19495a.length, decode.length);
        return bArr2;
    }

    /* renamed from: a */
    public static Uri m27149a(Uri uri, String str) {
        Uri parse = Uri.parse(str);
        return parse.isAbsolute() ? parse : str.equals("*") ? uri : uri.buildUpon().appendEncodedPath(str).build();
    }
}
