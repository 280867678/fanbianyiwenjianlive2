package com.tencent.smtt.sdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsMediaPlayer;

/* renamed from: com.tencent.smtt.sdk.n */
/* loaded from: classes2.dex */
public class C4838n {

    /* renamed from: a */
    public DexLoader f33584a;

    /* renamed from: b */
    public Object f33585b;

    public C4838n(DexLoader dexLoader, Context context) {
        this.f33584a = null;
        this.f33585b = null;
        this.f33584a = dexLoader;
        this.f33585b = this.f33584a.newInstance("com.tencent.tbs.player.TbsMediaPlayerProxy", new Class[]{Context.class}, context);
    }

    /* renamed from: a */
    public void m7873a(float f) {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setVolume", new Class[]{Float.TYPE}, Float.valueOf(f));
    }

    /* renamed from: a */
    public void m7872a(int i) {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "subtitle", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m7871a(long j) {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "seek", new Class[]{Long.TYPE}, Long.valueOf(j));
    }

    /* renamed from: a */
    public void m7870a(SurfaceTexture surfaceTexture) {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setSurfaceTexture", new Class[]{SurfaceTexture.class}, surfaceTexture);
    }

    /* renamed from: a */
    public void m7869a(TbsMediaPlayer.TbsMediaPlayerListener tbsMediaPlayerListener) {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setPlayerListener", new Class[]{Object.class}, tbsMediaPlayerListener);
    }

    /* renamed from: a */
    public void m7868a(String str, Bundle bundle) {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "startPlay", new Class[]{String.class, Bundle.class}, str, bundle);
    }

    /* renamed from: a */
    public boolean m7874a() {
        return this.f33585b != null;
    }

    /* renamed from: b */
    public float m7867b() {
        Float f = (Float) this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "getVolume", new Class[0], new Object[0]);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    /* renamed from: b */
    public void m7866b(int i) {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "audio", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: c */
    public void m7865c() {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "pause", new Class[0], new Object[0]);
    }

    /* renamed from: d */
    public void m7864d() {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "play", new Class[0], new Object[0]);
    }

    /* renamed from: e */
    public void m7863e() {
        this.f33584a.invokeMethod(this.f33585b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "close", new Class[0], new Object[0]);
    }
}
