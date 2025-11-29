package com.tencent.liteav.p376g;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.videoediter.ffmpeg.C13013c;
import java.util.concurrent.atomic.AtomicBoolean;

@TargetApi(16)
/* renamed from: com.tencent.liteav.g.f */
/* loaded from: classes5.dex */
public class C12704f implements AbstractC12700b {

    /* renamed from: c */
    private static final String[] f44066c = {"Xiaomi - MI 3"};

    /* renamed from: a */
    private AtomicBoolean f44067a = new AtomicBoolean(false);

    /* renamed from: b */
    private AbstractC12700b f44068b;

    /* renamed from: d */
    private boolean f44069d;

    /* renamed from: b */
    private boolean m28721b(MediaFormat mediaFormat) {
        String string = mediaFormat.getString("mime");
        TXCLog.m29915i("TXAudioDecoderWrapper", " mime type = " + string);
        if (string == null || !C13013c.m27467a(string)) {
            TXCLog.m29915i("TXAudioDecoderWrapper", "isUseSw: use hw decoder!");
            return false;
        }
        TXCLog.m29915i("TXAudioDecoderWrapper", "isUseSw: support mime type! use sw decoder!");
        return true;
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27470a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            this.f44067a.set(false);
            return;
        }
        this.f44067a.set(true);
        TXCLog.m29915i("TXAudioDecoderWrapper", "createDecoderByFormat: " + mediaFormat.toString());
        this.f44069d = m28721b(mediaFormat);
        if (this.f44069d) {
            this.f44068b = new C13013c();
        } else {
            this.f44068b = new C12705g();
        }
        this.f44068b.mo27470a(mediaFormat);
    }

    /* renamed from: e */
    public boolean m28719e() {
        return this.f44069d;
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27469a(MediaFormat mediaFormat, Surface surface) {
        if (mediaFormat == null) {
            this.f44067a.set(false);
            return;
        }
        this.f44067a.set(true);
        this.f44068b.mo27469a(mediaFormat, surface);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27471a() {
        if (this.f44067a.get()) {
            this.f44068b.mo27471a();
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: b */
    public void mo27465b() {
        if (this.f44067a.get()) {
            this.f44068b.mo27465b();
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: c */
    public C12586e mo27463c() {
        if (this.f44067a.get()) {
            return this.f44068b.mo27463c();
        }
        return null;
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27468a(C12586e eVar) {
        if (this.f44067a.get()) {
            this.f44068b.mo27468a(eVar);
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: d */
    public C12586e mo27462d() {
        if (this.f44067a.get()) {
            return this.f44068b.mo27462d();
        }
        return null;
    }

    /* renamed from: a */
    public C12586e m28722a(C12586e eVar, C12586e eVar2) {
        if (!this.f44067a.get()) {
            return null;
        }
        eVar2.m29318k(eVar.m29313n());
        eVar2.m29320j(eVar.m29315m());
        eVar2.m29328f(eVar.m29323i());
        eVar2.m29330e(eVar.m29325h());
        eVar2.m29322i(eVar.m29317l());
        eVar2.m29324h(eVar.m29319k());
        eVar2.m29326g(eVar.m29321j());
        return eVar2;
    }

    /* renamed from: b */
    public C12586e m28720b(C12586e eVar) {
        if (!this.f44067a.get()) {
            return null;
        }
        eVar.m29336c(4);
        TXCLog.m29917d("TXAudioDecoderWrapper", "------appendEndFrame----------");
        return eVar;
    }
}
