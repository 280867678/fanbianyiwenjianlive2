package com.tencent.liteav.audio.impl.Record;

import android.content.Context;
import com.tencent.liteav.basic.log.TXCLog;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.liteav.audio.impl.Record.b */
/* loaded from: classes5.dex */
public abstract class AbstractC12344b {

    /* renamed from: a */
    protected int f42089a = 0;

    /* renamed from: b */
    protected int f42090b = 0;

    /* renamed from: c */
    protected int f42091c = 0;

    /* renamed from: d */
    private WeakReference<AbstractC12350h> f42092d = null;

    /* renamed from: a */
    public void mo30401a(Context context, int i, int i2, int i3) {
        this.f42089a = i;
        this.f42090b = i2;
        this.f42091c = i3;
    }

    /* renamed from: a */
    public synchronized void m30404a(AbstractC12350h hVar) {
        if (hVar == null) {
            this.f42092d = null;
        } else {
            this.f42092d = new WeakReference<>(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m30403a(byte[] bArr, int i, long j) {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42092d != null ? this.f42092d.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordPCM(bArr, i, j);
        } else {
            TXCLog.m29916e("AudioCenter:TXCAudioBaseRecord", "onRecordPcmData:no callback");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m30405a() {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42092d != null ? this.f42092d.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordStart();
        } else {
            TXCLog.m29916e("AudioCenter:TXCAudioBaseRecord", "onRecordStart:no callback");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m30402b() {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42092d != null ? this.f42092d.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordStop();
        } else {
            TXCLog.m29916e("AudioCenter:TXCAudioBaseRecord", "onRecordStop:no callback");
        }
    }
}
