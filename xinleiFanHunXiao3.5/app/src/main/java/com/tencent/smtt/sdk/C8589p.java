package com.tencent.smtt.sdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsMediaPlayer;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.p */
/* loaded from: classes9.dex */
public class C8589p {

    /* renamed from: a */
    private DexLoader f3817a;

    /* renamed from: b */
    private Object f3818b;

    public C8589p(DexLoader dexLoader, Context context) {
        this.f3817a = null;
        this.f3818b = null;
        this.f3817a = dexLoader;
        this.f3818b = this.f3817a.newInstance("com.tencent.tbs.player.TbsMediaPlayerProxy", new Class[]{Context.class}, context);
    }

    /* renamed from: a */
    public void m656a(float f) {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setVolume", new Class[]{Float.TYPE}, Float.valueOf(f));
    }

    /* renamed from: a */
    public void m655a(int i) {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "subtitle", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m654a(long j) {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", PlayRecord.FLOW_TAG_SEEK, new Class[]{Long.TYPE}, Long.valueOf(j));
    }

    /* renamed from: a */
    public void m653a(SurfaceTexture surfaceTexture) {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setSurfaceTexture", new Class[]{SurfaceTexture.class}, surfaceTexture);
    }

    /* renamed from: a */
    public void m652a(TbsMediaPlayer.TbsMediaPlayerListener tbsMediaPlayerListener) {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setPlayerListener", new Class[]{Object.class}, tbsMediaPlayerListener);
    }

    /* renamed from: a */
    public void m651a(String str, Bundle bundle) {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "startPlay", new Class[]{String.class, Bundle.class}, str, bundle);
    }

    /* renamed from: a */
    public boolean m657a() {
        return this.f3818b != null;
    }

    /* renamed from: b */
    public float m650b() {
        Float f = (Float) this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "getVolume", new Class[0], new Object[0]);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    /* renamed from: b */
    public void m649b(int i) {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "audio", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: c */
    public void m648c() {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", PlayRecord.FLOW_TAG_PAUSE, new Class[0], new Object[0]);
    }

    /* renamed from: d */
    public void m647d() {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "play", new Class[0], new Object[0]);
    }

    /* renamed from: e */
    public void m646e() {
        this.f3817a.invokeMethod(this.f3818b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "close", new Class[0], new Object[0]);
    }
}
