package com.tencent.liteav.network;

import android.content.Context;
import com.tencent.liteav.basic.p359a.C12398a;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p365g.C12454a;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.network.TXCStreamDownloader;
import java.util.Map;
import java.util.Vector;

/* loaded from: classes5.dex */
public abstract class TXIStreamDownloader {
    protected Context mApplicationContext;
    protected Map<String, String> mHeaders;
    protected AbstractC12874h mListener = null;
    protected AbstractC12414a mNotifyListener = null;
    protected AbstractC12850a mRestartListener = null;
    protected boolean mIsRunning = false;
    protected String mOriginUrl = "";
    public int connectRetryTimes = 0;
    public int connectRetryLimit = 3;
    public int connectRetryInterval = 3;
    protected boolean mEnableMessage = false;

    /* renamed from: com.tencent.liteav.network.TXIStreamDownloader$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12850a {
        void onRestartDownloader();
    }

    public int getConnectCountQuic() {
        return 0;
    }

    public int getConnectCountTcp() {
        return 0;
    }

    public String getCurrentStreamUrl() {
        return null;
    }

    public TXCStreamDownloader.DownloadStats getDownloadStats() {
        return null;
    }

    public String getRealStreamUrl() {
        return null;
    }

    public boolean isQuicChannel() {
        return false;
    }

    public abstract void startDownload(Vector<C12869e> vector, boolean z, boolean z2, boolean z3);

    public abstract void stopDownload();

    public TXIStreamDownloader(Context context) {
        this.mApplicationContext = null;
        this.mApplicationContext = context;
    }

    public void setListener(AbstractC12874h hVar) {
        this.mListener = hVar;
    }

    public void setHeaders(Map<String, String> map) {
        this.mHeaders = map;
    }

    public void setNotifyListener(AbstractC12414a aVar) {
        this.mNotifyListener = aVar;
    }

    public void setRestartListener(AbstractC12850a aVar) {
        this.mRestartListener = aVar;
    }

    public void sendNotifyEvent(int i) {
        AbstractC12414a aVar = this.mNotifyListener;
        if (aVar != null) {
            aVar.onNotifyEvent(i, null);
        }
    }

    public void onRecvVideoData(byte[] bArr, int i, long j, long j2, int i2) {
        if (this.mListener != null) {
            C12455b bVar = new C12455b();
            bVar.nalData = bArr;
            bVar.nalType = i;
            bVar.dts = j;
            bVar.pts = j2;
            bVar.codecId = i2;
            this.mListener.onPullNAL(bVar);
        }
    }

    public void onRecvAudioData(byte[] bArr, int i, int i2, int i3) {
        if (this.mListener != null) {
            C12454a aVar = new C12454a();
            aVar.audioData = bArr;
            aVar.timestamp = i;
            if (i2 == 10) {
                if (i3 == 1) {
                    aVar.packetType = C12398a.f42312k;
                } else {
                    aVar.packetType = C12398a.f42313l;
                }
                if (aVar.packetType == C12398a.f42312k) {
                    aVar.bitsPerChannel = C12398a.f42309h;
                }
            }
            if (i2 == 2) {
                aVar.packetType = C12398a.f42314m;
            }
            this.mListener.onPullAudio(aVar);
        }
    }

    public void setOriginUrl(String str) {
        this.mOriginUrl = str;
    }
}
