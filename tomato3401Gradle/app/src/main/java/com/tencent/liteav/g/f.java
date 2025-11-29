package com.tencent.liteav.g;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.videoediter.ffmpeg.c;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TXAudioDecoderWrapper.java */
@TargetApi(16)
/* loaded from: classes3.dex */
public class f implements b {
    private static final String[] c = {"Xiaomi - MI 3"};

    /* renamed from: a  reason: collision with root package name */
    private AtomicBoolean f1124a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private b f1125b;
    private boolean d;

    private boolean b(MediaFormat mediaFormat) {
        String string = mediaFormat.getString("mime");
        TXCLog.i("TXAudioDecoderWrapper", " mime type = " + string);
        if (string == null || !c.a(string)) {
            TXCLog.i("TXAudioDecoderWrapper", "isUseSw: use hw decoder!");
            return false;
        }
        TXCLog.i("TXAudioDecoderWrapper", "isUseSw: support mime type! use sw decoder!");
        return true;
    }

    @Override // com.tencent.liteav.g.b
    public void a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            this.f1124a.set(false);
            return;
        }
        this.f1124a.set(true);
        TXCLog.i("TXAudioDecoderWrapper", "createDecoderByFormat: " + mediaFormat.toString());
        this.d = b(mediaFormat);
        if (this.d) {
            this.f1125b = new c();
        } else {
            this.f1125b = new g();
        }
        this.f1125b.a(mediaFormat);
    }

    public boolean e() {
        return this.d;
    }

    @Override // com.tencent.liteav.g.b
    public void a(MediaFormat mediaFormat, Surface surface) {
        if (mediaFormat == null) {
            this.f1124a.set(false);
            return;
        }
        this.f1124a.set(true);
        this.f1125b.a(mediaFormat, surface);
    }

    @Override // com.tencent.liteav.g.b
    public void a() {
        if (this.f1124a.get()) {
            this.f1125b.a();
        }
    }

    @Override // com.tencent.liteav.g.b
    public void b() {
        if (this.f1124a.get()) {
            this.f1125b.b();
        }
    }

    @Override // com.tencent.liteav.g.b
    public e c() {
        if (this.f1124a.get()) {
            return this.f1125b.c();
        }
        return null;
    }

    @Override // com.tencent.liteav.g.b
    public void a(e eVar) {
        if (this.f1124a.get()) {
            this.f1125b.a(eVar);
        }
    }

    @Override // com.tencent.liteav.g.b
    public e d() {
        if (this.f1124a.get()) {
            return this.f1125b.d();
        }
        return null;
    }

    public e a(e eVar, e eVar2) {
        if (!this.f1124a.get()) {
            return null;
        }
        eVar2.k(eVar.n());
        eVar2.j(eVar.m());
        eVar2.f(eVar.i());
        eVar2.e(eVar.h());
        eVar2.i(eVar.l());
        eVar2.h(eVar.k());
        eVar2.g(eVar.j());
        return eVar2;
    }

    public e b(e eVar) {
        if (!this.f1124a.get()) {
            return null;
        }
        eVar.c(4);
        TXCLog.d("TXAudioDecoderWrapper", "------appendEndFrame----------");
        return eVar;
    }
}
