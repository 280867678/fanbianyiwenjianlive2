package com.tencent.liteav.audio.impl.Record;

import android.content.Context;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;

/* renamed from: com.tencent.liteav.audio.impl.Record.d */
/* loaded from: classes5.dex */
public class RunnableC12346d extends AbstractC12344b implements Runnable {

    /* renamed from: d */
    private boolean f42093d = false;

    /* renamed from: e */
    private Thread f42094e = null;

    /* renamed from: f */
    private byte[] f42095f = new byte[CacheDataSink.f22217a];

    /* renamed from: g */
    private int f42096g = 0;

    /* renamed from: h */
    private int f42097h = 0;

    @Override // com.tencent.liteav.audio.impl.Record.AbstractC12344b
    /* renamed from: a */
    public void mo30401a(Context context, int i, int i2, int i3) {
        super.mo30401a(context, i, i2, i3);
        m30399c();
        this.f42093d = true;
        this.f42094e = new Thread(this, "AudioCustomRecord Thread");
        this.f42094e.start();
    }

    /* renamed from: c */
    public void m30399c() {
        this.f42093d = false;
        long currentTimeMillis = System.currentTimeMillis();
        Thread thread = this.f42094e;
        if (!(thread == null || !thread.isAlive() || Thread.currentThread().getId() == this.f42094e.getId())) {
            try {
                this.f42094e.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
                TXCLog.m29916e("AudioCenter:TXCAudioCustomRecord", "custom record stop Exception: " + e.getMessage());
            }
        }
        TXCLog.m29915i("AudioCenter:TXCAudioCustomRecord", "stop record cost time(MS): " + (System.currentTimeMillis() - currentTimeMillis));
        this.f42094e = null;
    }

    /* renamed from: d */
    public boolean m30398d() {
        return this.f42093d;
    }

    /* renamed from: a */
    public synchronized void m30400a(byte[] bArr) {
        if (bArr != null) {
            if (m30396f() >= bArr.length) {
                if (this.f42096g + bArr.length <= this.f42095f.length) {
                    System.arraycopy(bArr, 0, this.f42095f, this.f42096g, bArr.length);
                    this.f42096g += bArr.length;
                } else {
                    int length = this.f42095f.length - this.f42096g;
                    System.arraycopy(bArr, 0, this.f42095f, this.f42096g, length);
                    this.f42096g = bArr.length - length;
                    System.arraycopy(bArr, length, this.f42095f, 0, this.f42096g);
                }
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("缓冲区不够. 自定义数据长度 = ");
        sb.append(bArr == null ? -1 : bArr.length);
        sb.append(", 剩余缓冲区长度 = ");
        sb.append(m30396f());
        TXCLog.m29916e("AudioCenter:TXCAudioCustomRecord", sb.toString());
    }

    /* renamed from: e */
    private int m30397e() {
        int i = this.f42096g;
        byte[] bArr = this.f42095f;
        return ((i + bArr.length) - this.f42097h) % bArr.length;
    }

    /* renamed from: f */
    private int m30396f() {
        return this.f42095f.length - m30397e();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f42093d) {
            TXCLog.m29913w("AudioCenter:TXCAudioCustomRecord", "audio custom record: abandom start audio sys record thread!");
            return;
        }
        m30405a();
        int i = ((this.f42090b * 1024) * this.f42091c) / 8;
        byte[] bArr = new byte[i];
        while (this.f42093d && !Thread.interrupted()) {
            if (i <= m30397e()) {
                synchronized (this) {
                    if (this.f42097h + i <= this.f42095f.length) {
                        System.arraycopy(this.f42095f, this.f42097h, bArr, 0, i);
                        this.f42097h += i;
                    } else {
                        int length = this.f42095f.length - this.f42097h;
                        System.arraycopy(this.f42095f, this.f42097h, bArr, 0, length);
                        this.f42097h = i - length;
                        System.arraycopy(this.f42095f, 0, bArr, length, this.f42097h);
                    }
                }
                m30403a(bArr, bArr.length, TXCTimeUtil.getTimeTick());
            } else {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        m30402b();
    }
}
