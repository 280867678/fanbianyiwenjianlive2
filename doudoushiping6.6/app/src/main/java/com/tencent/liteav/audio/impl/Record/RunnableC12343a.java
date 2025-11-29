package com.tencent.liteav.audio.impl.Record;

import android.content.Context;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* renamed from: com.tencent.liteav.audio.impl.Record.a */
/* loaded from: classes5.dex */
public class RunnableC12343a implements Runnable {

    /* renamed from: a */
    private WeakReference<AbstractC12350h> f42081a;

    /* renamed from: b */
    private Context f42082b;

    /* renamed from: c */
    private int f42083c;

    /* renamed from: d */
    private int f42084d;

    /* renamed from: e */
    private int f42085e;

    /* renamed from: f */
    private boolean f42086f;

    /* renamed from: g */
    private Thread f42087g;

    /* renamed from: h */
    private byte[] f42088h;

    /* renamed from: a */
    public synchronized void m30410a(AbstractC12350h hVar) {
        if (hVar == null) {
            this.f42081a = null;
        } else {
            this.f42081a = new WeakReference<>(hVar);
        }
    }

    /* renamed from: a */
    public void m30411a(Context context, int i, int i2, int i3) {
        m30412a();
        this.f42082b = context;
        this.f42083c = i;
        this.f42084d = i2;
        this.f42085e = i3;
        this.f42086f = true;
        this.f42087g = new Thread(this, "AudioSysRecord Thread");
        this.f42087g.start();
    }

    /* renamed from: a */
    public void m30412a() {
        this.f42086f = false;
        long currentTimeMillis = System.currentTimeMillis();
        Thread thread = this.f42087g;
        if (!(thread == null || !thread.isAlive() || Thread.currentThread().getId() == this.f42087g.getId())) {
            try {
                this.f42087g.join();
            } catch (Exception e) {
                e.printStackTrace();
                TXCLog.m29916e("AudioCenter:TXCAudioBGMRecord", "record stop Exception: " + e.getMessage());
            }
        }
        TXCLog.m29915i("AudioCenter:TXCAudioBGMRecord", "stop record cost time(MS): " + (System.currentTimeMillis() - currentTimeMillis));
        this.f42087g = null;
    }

    /* renamed from: b */
    public boolean m30408b() {
        return this.f42086f;
    }

    /* renamed from: a */
    private void m30409a(byte[] bArr, int i, long j) {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42081a != null ? this.f42081a.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordPCM(bArr, i, j);
        } else {
            TXCLog.m29916e("AudioCenter:TXCAudioBGMRecord", "onRecordPcmData:no callback");
        }
    }

    /* renamed from: c */
    private void m30407c() {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42081a != null ? this.f42081a.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordStart();
        } else {
            TXCLog.m29916e("AudioCenter:TXCAudioBGMRecord", "onRecordStart:no callback");
        }
    }

    /* renamed from: d */
    private void m30406d() {
        AbstractC12350h hVar;
        synchronized (this) {
            hVar = this.f42081a != null ? this.f42081a.get() : null;
        }
        if (hVar != null) {
            hVar.onAudioRecordStop();
        } else {
            TXCLog.m29916e("AudioCenter:TXCAudioBGMRecord", "onRecordStop:no callback");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f42086f) {
            TXCLog.m29913w("AudioCenter:TXCAudioBGMRecord", "audio record: abandom start audio sys record thread!");
            return;
        }
        m30407c();
        int i = this.f42083c;
        int i2 = this.f42084d;
        int i3 = this.f42085e;
        int i4 = ((i2 * 1024) * i3) / 8;
        this.f42088h = new byte[i4];
        Arrays.fill(this.f42088h, (byte) 0);
        long j = 0;
        long currentTimeMillis = System.currentTimeMillis();
        while (this.f42086f && !Thread.interrupted()) {
            if (((((((System.currentTimeMillis() - currentTimeMillis) * i) * i2) * i3) / 8) / 1000) - j < i4) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                byte[] bArr = this.f42088h;
                j += bArr.length;
                m30409a(bArr, bArr.length, TXCTimeUtil.getTimeTick());
            }
        }
        m30406d();
    }
}
