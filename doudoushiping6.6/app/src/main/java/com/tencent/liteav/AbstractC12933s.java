package com.tencent.liteav;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.p392ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.liteav.s */
/* loaded from: classes5.dex */
public abstract class AbstractC12933s {

    /* renamed from: c */
    protected Context f45191c;

    /* renamed from: e */
    protected WeakReference<AbstractC12414a> f45193e;

    /* renamed from: b */
    protected C12756i f45190b = null;

    /* renamed from: d */
    protected TXCloudVideoView f45192d = null;

    /* renamed from: a */
    public int mo27833a(String str) {
        return -1;
    }

    /* renamed from: a */
    public abstract int mo27832a(String str, int i);

    /* renamed from: a */
    public abstract int mo27831a(boolean z);

    /* renamed from: a */
    public abstract void mo27843a(int i);

    /* renamed from: a */
    public void mo27842a(int i, int i2) {
    }

    /* renamed from: a */
    public void mo27841a(Context context, int i) {
    }

    /* renamed from: a */
    public void mo27840a(Surface surface) {
    }

    /* renamed from: a */
    public void mo27837a(AbstractC12953t tVar) {
    }

    /* renamed from: a */
    public void mo27836a(TXLivePlayer.ITXAudioRawDataListener iTXAudioRawDataListener) {
    }

    /* renamed from: a */
    public void mo27834a(TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener) {
    }

    /* renamed from: a */
    public boolean mo27830a(byte[] bArr) {
        return false;
    }

    /* renamed from: b */
    public abstract void mo27826b(int i);

    /* renamed from: b */
    public abstract void mo27825b(boolean z);

    /* renamed from: c */
    public abstract int mo27823c(int i);

    /* renamed from: c */
    public abstract boolean mo27824c();

    /* renamed from: d */
    public TextureView mo27821d() {
        return null;
    }

    /* renamed from: e */
    public abstract int mo27820e();

    /* renamed from: f */
    public boolean mo27819f() {
        return false;
    }

    /* renamed from: g */
    public void mo27818g() {
    }

    public AbstractC12933s(Context context) {
        this.f45191c = null;
        if (context != null) {
            this.f45191c = context.getApplicationContext();
        }
    }

    /* renamed from: p */
    public C12756i m27817p() {
        return this.f45190b;
    }

    /* renamed from: a */
    public void mo27838a(C12756i iVar) {
        this.f45190b = iVar;
        if (this.f45190b == null) {
            this.f45190b = new C12756i();
        }
    }

    /* renamed from: a */
    public void mo27844a() {
        TXCLog.m29913w("TXIPlayer", "pause not support");
    }

    /* renamed from: b */
    public void mo27828b() {
        TXCLog.m29913w("TXIPlayer", "resume not support");
    }

    /* renamed from: a_ */
    public void mo27829a_(int i) {
        TXCLog.m29913w("TXIPlayer", "seek not support");
    }

    /* renamed from: a */
    public void mo27835a(TXCloudVideoView tXCloudVideoView) {
        this.f45192d = tXCloudVideoView;
    }

    /* renamed from: a */
    public void m27839a(AbstractC12414a aVar) {
        this.f45193e = new WeakReference<>(aVar);
    }

    /* renamed from: c */
    public void mo27822c(boolean z) {
        TXCLog.m29913w("TXIPlayer", "autoPlay not implement");
    }

    /* renamed from: b */
    public void mo27827b(float f) {
        TXCLog.m29913w("TXIPlayer", "rate not implement");
    }
}
