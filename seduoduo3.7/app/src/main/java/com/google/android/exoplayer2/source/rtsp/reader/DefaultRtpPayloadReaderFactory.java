package com.google.android.exoplayer2.source.rtsp.reader;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader;
import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes.dex */
public final class DefaultRtpPayloadReaderFactory implements RtpPayloadReader.Factory {
    @Nullable
    /* renamed from: a */
    public RtpPayloadReader m27068a(RtpPayloadFormat rtpPayloadFormat) {
        char c;
        String str = rtpPayloadFormat.f17713c.f13932l;
        Assertions.m25717a(str);
        String str2 = str;
        int hashCode = str2.hashCode();
        if (hashCode == -53558318) {
            if (str2.equals("audio/mp4a-latm")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 187078296) {
            if (hashCode == 1331836730 && str2.equals("video/avc")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str2.equals("audio/ac3")) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return new RtpAc3Reader(rtpPayloadFormat);
        }
        if (c == 1) {
            return new RtpAacReader(rtpPayloadFormat);
        }
        if (c != 2) {
            return null;
        }
        return new RtpH264Reader(rtpPayloadFormat);
    }
}
