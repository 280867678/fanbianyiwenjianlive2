package com.tencent.smtt.sdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsMediaPlayer;

/* renamed from: com.tencent.smtt.sdk.p */
/* loaded from: classes2.dex */
public class C3751p {

    /* renamed from: a */
    public DexLoader f11222a;

    /* renamed from: b */
    public Object f11223b;

    public C3751p(DexLoader dexLoader, Context context) {
        this.f11222a = null;
        this.f11223b = null;
        this.f11222a = dexLoader;
        this.f11223b = this.f11222a.newInstance("com.tencent.tbs.player.TbsMediaPlayerProxy", new Class[]{Context.class}, context);
    }

    /* renamed from: a */
    public void m11596a(float f) {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setVolume", new Class[]{Float.TYPE}, Float.valueOf(f));
    }

    /* renamed from: a */
    public void m11595a(int i) {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "subtitle", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m11594a(long j) {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "seek", new Class[]{Long.TYPE}, Long.valueOf(j));
    }

    /* renamed from: a */
    public void m11593a(SurfaceTexture surfaceTexture) {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setSurfaceTexture", new Class[]{SurfaceTexture.class}, surfaceTexture);
    }

    /* renamed from: a */
    public void m11592a(TbsMediaPlayer.TbsMediaPlayerListener tbsMediaPlayerListener) {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setPlayerListener", new Class[]{Object.class}, tbsMediaPlayerListener);
    }

    /* renamed from: a */
    public void m11591a(String str, Bundle bundle) {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "startPlay", new Class[]{String.class, Bundle.class}, str, bundle);
    }

    /* renamed from: a */
    public boolean m11597a() {
        return this.f11223b != null;
    }

    /* renamed from: b */
    public float m11590b() {
        Float f = (Float) this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "getVolume", new Class[0], new Object[0]);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    /* renamed from: b */
    public void m11589b(int i) {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "audio", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: c */
    public void m11588c() {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "pause", new Class[0], new Object[0]);
    }

    /* renamed from: d */
    public void m11587d() {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "play", new Class[0], new Object[0]);
    }

    /* renamed from: e */
    public void m11586e() {
        this.f11222a.invokeMethod(this.f11223b, "com.tencent.tbs.player.TbsMediaPlayerProxy", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, new Class[0], new Object[0]);
    }
}
