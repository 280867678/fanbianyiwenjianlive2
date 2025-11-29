package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableMap;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

/* loaded from: classes.dex */
public final class RtpPayloadFormat {

    /* renamed from: a */
    public final int f17711a;

    /* renamed from: b */
    public final int f17712b;

    /* renamed from: c */
    public final Format f17713c;

    /* renamed from: d */
    public final ImmutableMap<String, String> f17714d;

    public RtpPayloadFormat(Format format, int i, int i2, Map<String, String> map) {
        this.f17711a = i;
        this.f17712b = i2;
        this.f17713c = format;
        this.f17714d = ImmutableMap.m18400a(map);
    }

    /* renamed from: a */
    public static boolean m27284a(MediaDescription mediaDescription) {
        char c;
        String b = Ascii.m19138b(mediaDescription.f17648j.f17659b);
        int hashCode = b.hashCode();
        if (hashCode == -1922091719) {
            if (b.equals("MPEG4-GENERIC")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 64593) {
            if (hashCode == 2194728 && b.equals("H264")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (b.equals("AC3")) {
                c = 0;
            }
            c = 65535;
        }
        return c == 0 || c == 1 || c == 2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RtpPayloadFormat.class != obj.getClass()) {
            return false;
        }
        RtpPayloadFormat rtpPayloadFormat = (RtpPayloadFormat) obj;
        return this.f17711a == rtpPayloadFormat.f17711a && this.f17712b == rtpPayloadFormat.f17712b && this.f17713c.equals(rtpPayloadFormat.f17713c) && this.f17714d.equals(rtpPayloadFormat.f17714d);
    }

    public int hashCode() {
        return ((((((TbsListener.ErrorCode.INCR_UPDATE_FAIL + this.f17711a) * 31) + this.f17712b) * 31) + this.f17713c.hashCode()) * 31) + this.f17714d.hashCode();
    }

    /* renamed from: a */
    public static String m27283a(String str) {
        char c;
        String b = Ascii.m19138b(str);
        int hashCode = b.hashCode();
        if (hashCode == -1922091719) {
            if (b.equals("MPEG4-GENERIC")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 64593) {
            if (hashCode == 2194728 && b.equals("H264")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (b.equals("AC3")) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return "audio/ac3";
        }
        if (c == 1) {
            return "video/avc";
        }
        if (c == 2) {
            return "audio/mp4a-latm";
        }
        throw new IllegalArgumentException(str);
    }
}
