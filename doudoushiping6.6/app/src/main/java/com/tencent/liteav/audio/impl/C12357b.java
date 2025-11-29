package com.tencent.liteav.audio.impl;

import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.impl.Play.C12340d;
import com.tencent.liteav.audio.impl.Record.RunnableC12348f;
import com.tencent.ugc.TXRecordCommon;
import io.fabric.sdk.android.services.settings.C17720u;

/* renamed from: com.tencent.liteav.audio.impl.b */
/* loaded from: classes5.dex */
public class C12357b {

    /* renamed from: a */
    private static int[] f42140a = {96000, 88200, C17720u.f56317ao, TXRecordCommon.AUDIO_SAMPLERATE_48000, TXRecordCommon.AUDIO_SAMPLERATE_44100, TXRecordCommon.AUDIO_SAMPLERATE_32000, 24000, 22050, TXRecordCommon.AUDIO_SAMPLERATE_16000, 12000, 11025, 8000, 7350};

    /* renamed from: a */
    public static String m30351a(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append("0x");
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static int m30352a(int i) {
        int[] iArr = f42140a;
        if (i >= iArr.length || i < 0) {
            return 0;
        }
        return iArr[i];
    }

    /* renamed from: b */
    public static int m30350b(int i) {
        if (i == TXEAudioDef.TXE_AEC_TRAE) {
            if (C12340d.m30427a().m30419d()) {
                return TXEAudioDef.TXE_AUDIO_RECORD_ERR_CUR_PLAYER_INVALID;
            }
        } else if (TXCTraeJNI.nativeTraeIsPlaying()) {
            return TXEAudioDef.TXE_AUDIO_RECORD_ERR_CUR_PLAYER_INVALID;
        }
        return TXEAudioDef.TXE_AUDIO_COMMON_ERR_OK;
    }

    /* renamed from: c */
    public static int m30349c(int i) {
        if (i == TXEAudioDef.TXE_AEC_TRAE) {
            if (RunnableC12348f.m30384a().m30378c()) {
                return TXEAudioDef.TXE_AUDIO_RECORD_ERR_CUR_RECORDER_INVALID;
            }
        } else if (TXCTraeJNI.nativeTraeIsRecording()) {
            return TXEAudioDef.TXE_AUDIO_RECORD_ERR_CUR_RECORDER_INVALID;
        }
        return TXEAudioDef.TXE_AUDIO_COMMON_ERR_OK;
    }
}
