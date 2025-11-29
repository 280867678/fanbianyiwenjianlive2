package com.tencent.smtt.sdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsMediaPlayer;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.p */
/* loaded from: classes12.dex */
public class C8583p {

    /* renamed from: a */
    private DexLoader f3819a;

    /* renamed from: b */
    private Object f3820b;

    public C8583p(DexLoader dexLoader, Context context) {
        this.f3819a = null;
        this.f3820b = null;
        this.f3819a = dexLoader;
        this.f3820b = this.f3819a.newInstance("com.tencent.tbs.player.TbsMediaPlayerProxy", new Class[]{Context.class}, context);
    }

    /* renamed from: a */
    public void m783a(float f) {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setVolume", new Class[]{Float.TYPE}, Float.valueOf(f));
    }

    /* renamed from: a */
    public void m782a(int i) {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "subtitle", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m781a(long j) {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", PlayRecord.FLOW_TAG_SEEK, new Class[]{Long.TYPE}, Long.valueOf(j));
    }

    /* renamed from: a */
    public void m780a(SurfaceTexture surfaceTexture) {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setSurfaceTexture", new Class[]{SurfaceTexture.class}, surfaceTexture);
    }

    /* renamed from: a */
    public void m779a(TbsMediaPlayer.TbsMediaPlayerListener tbsMediaPlayerListener) {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setPlayerListener", new Class[]{Object.class}, tbsMediaPlayerListener);
    }

    /* renamed from: a */
    public void m778a(String str, Bundle bundle) {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "startPlay", new Class[]{String.class, Bundle.class}, str, bundle);
    }

    /* renamed from: a */
    public boolean m784a() {
        return this.f3820b != null;
    }

    /* renamed from: b */
    public float m777b() {
        Float f = (Float) this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "getVolume", new Class[0], new Object[0]);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    /* renamed from: b */
    public void m776b(int i) {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "audio", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: c */
    public void m775c() {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", PlayRecord.FLOW_TAG_PAUSE, new Class[0], new Object[0]);
    }

    /* renamed from: d */
    public void m774d() {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "play", new Class[0], new Object[0]);
    }

    /* renamed from: e */
    public void m773e() {
        this.f3819a.invokeMethod(this.f3820b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "close", new Class[0], new Object[0]);
    }
}
