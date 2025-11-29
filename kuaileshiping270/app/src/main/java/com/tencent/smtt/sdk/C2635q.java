package com.tencent.smtt.sdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsMediaPlayer;

/* renamed from: com.tencent.smtt.sdk.q */
/* loaded from: classes4.dex */
public class C2635q {

    /* renamed from: a */
    public DexLoader f1792a;

    /* renamed from: b */
    public Object f1793b;

    public C2635q(DexLoader dexLoader, Context context) {
        this.f1792a = null;
        this.f1793b = null;
        this.f1792a = dexLoader;
        this.f1793b = dexLoader.newInstance("com.tencent.tbs.player.TbsMediaPlayerProxy", new Class[]{Context.class}, context);
    }

    /* renamed from: a */
    public void m486a(float f) {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setVolume", new Class[]{Float.TYPE}, Float.valueOf(f));
    }

    /* renamed from: a */
    public void m485a(int i) {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "subtitle", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m484a(long j) {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "seek", new Class[]{Long.TYPE}, Long.valueOf(j));
    }

    /* renamed from: a */
    public void m483a(SurfaceTexture surfaceTexture) {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setSurfaceTexture", new Class[]{SurfaceTexture.class}, surfaceTexture);
    }

    /* renamed from: a */
    public void m482a(TbsMediaPlayer.TbsMediaPlayerListener tbsMediaPlayerListener) {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setPlayerListener", new Class[]{Object.class}, tbsMediaPlayerListener);
    }

    /* renamed from: a */
    public void m481a(String str, Bundle bundle) {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "startPlay", new Class[]{String.class, Bundle.class}, str, bundle);
    }

    /* renamed from: a */
    public boolean m487a() {
        return this.f1793b != null;
    }

    /* renamed from: b */
    public float m480b() {
        Float f = (Float) this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "getVolume", new Class[0], new Object[0]);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    /* renamed from: b */
    public void m479b(int i) {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "audio", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: c */
    public void m478c() {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "pause", new Class[0], new Object[0]);
    }

    /* renamed from: d */
    public void m477d() {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "play", new Class[0], new Object[0]);
    }

    /* renamed from: e */
    public void m476e() {
        this.f1792a.invokeMethod(this.f1793b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "close", new Class[0], new Object[0]);
    }
}
