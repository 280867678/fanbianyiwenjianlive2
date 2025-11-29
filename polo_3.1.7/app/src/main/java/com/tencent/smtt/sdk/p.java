package com.tencent.smtt.sdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsMediaPlayer;

/* loaded from: classes2.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public DexLoader f7112a;

    /* renamed from: b  reason: collision with root package name */
    public Object f7113b;

    public p(DexLoader dexLoader, Context context) {
        this.f7112a = null;
        this.f7113b = null;
        this.f7112a = dexLoader;
        this.f7113b = this.f7112a.newInstance("com.tencent.tbs.player.TbsMediaPlayerProxy", new Class[]{Context.class}, context);
    }

    public void a(float f2) {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setVolume", new Class[]{Float.TYPE}, Float.valueOf(f2));
    }

    public void a(int i2) {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "subtitle", new Class[]{Integer.TYPE}, Integer.valueOf(i2));
    }

    public void a(long j) {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "seek", new Class[]{Long.TYPE}, Long.valueOf(j));
    }

    public void a(SurfaceTexture surfaceTexture) {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setSurfaceTexture", new Class[]{SurfaceTexture.class}, surfaceTexture);
    }

    public void a(TbsMediaPlayer.TbsMediaPlayerListener tbsMediaPlayerListener) {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setPlayerListener", new Class[]{Object.class}, tbsMediaPlayerListener);
    }

    public void a(String str, Bundle bundle) {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "startPlay", new Class[]{String.class, Bundle.class}, str, bundle);
    }

    public boolean a() {
        return this.f7113b != null;
    }

    public float b() {
        Float f2 = (Float) this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "getVolume", new Class[0], new Object[0]);
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.0f;
    }

    public void b(int i2) {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "audio", new Class[]{Integer.TYPE}, Integer.valueOf(i2));
    }

    public void c() {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "pause", new Class[0], new Object[0]);
    }

    public void d() {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "play", new Class[0], new Object[0]);
    }

    public void e() {
        this.f7112a.invokeMethod(this.f7113b, "com.tencent.tbs.player.TbsMediaPlayerProxy", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, new Class[0], new Object[0]);
    }
}
