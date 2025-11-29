package com.aliyun.player.nativeclass;

import android.content.Context;
import com.aliyun.player.source.BitStreamSource;
import com.aliyun.player.source.LiveSts;
import com.aliyun.player.source.StsInfo;
import com.aliyun.player.source.UrlSource;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidMps;
import com.aliyun.player.source.VidSts;
import com.cicada.player.utils.NativeUsed;

/* loaded from: classes3.dex */
public class JniSaasPlayer extends NativePlayerBase {
    public static final String TAG = "JniSaasPlayer";
    public BitStreamSource.ReadCallback mReadCallback = null;
    public BitStreamSource.SeekCallback mSeekCallback = null;

    public JniSaasPlayer(Context context) {
        super(context);
    }

    @NativeUsed
    private int nRead(byte[] bArr) {
        BitStreamSource.ReadCallback readCallback = this.mReadCallback;
        if (readCallback != null) {
            return readCallback.read(bArr);
        }
        return -22;
    }

    @NativeUsed
    private long nSeek(long j, int i) {
        BitStreamSource.SeekCallback seekCallback = this.mSeekCallback;
        if (seekCallback != null) {
            return seekCallback.seek(j, i);
        }
        return -22L;
    }

    private native void nSetDataSource(BitStreamSource bitStreamSource);

    private native void nSetDataSource(LiveSts liveSts);

    private native void nSetDataSource(UrlSource urlSource);

    private native void nSetDataSource(VidAuth vidAuth);

    private native void nSetDataSource(VidMps vidMps);

    private native void nSetDataSource(VidSts vidSts);

    private native void nUpdateStsInfo(StsInfo stsInfo);

    private native void nUpdateVidAuth(VidAuth vidAuth);

    public void setDataSource(UrlSource urlSource) {
        nSetDataSource(urlSource);
    }

    public void updateStsInfo(StsInfo stsInfo) {
        nUpdateStsInfo(stsInfo);
    }

    public void updateVidAuth(VidAuth vidAuth) {
        nUpdateVidAuth(vidAuth);
    }

    public void setDataSource(LiveSts liveSts) {
        nSetDataSource(liveSts);
    }

    public void setDataSource(VidSts vidSts) {
        nSetDataSource(vidSts);
    }

    public void setDataSource(VidAuth vidAuth) {
        nSetDataSource(vidAuth);
    }

    public void setDataSource(VidMps vidMps) {
        nSetDataSource(vidMps);
    }

    public void setDataSource(BitStreamSource bitStreamSource) {
        this.mReadCallback = bitStreamSource.getReadCallback();
        this.mSeekCallback = bitStreamSource.getSeekCallback();
        nSetDataSource(bitStreamSource);
    }
}
