package com.tencent.smtt.sdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsMediaPlayer;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.p */
/* loaded from: classes5.dex */
public class C13227p {

    /* renamed from: a */
    private DexLoader f46274a;

    /* renamed from: b */
    private Object f46275b;

    public C13227p(DexLoader dexLoader, Context context) {
        this.f46274a = null;
        this.f46275b = null;
        this.f46274a = dexLoader;
        this.f46275b = this.f46274a.newInstance("com.tencent.tbs.player.TbsMediaPlayerProxy", new Class[]{Context.class}, context);
    }

    /* renamed from: a */
    public void m26857a(float f) {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setVolume", new Class[]{Float.TYPE}, Float.valueOf(f));
    }

    /* renamed from: a */
    public void m26856a(int i) {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "subtitle", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m26855a(long j) {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "seek", new Class[]{Long.TYPE}, Long.valueOf(j));
    }

    /* renamed from: a */
    public void m26854a(SurfaceTexture surfaceTexture) {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setSurfaceTexture", new Class[]{SurfaceTexture.class}, surfaceTexture);
    }

    /* renamed from: a */
    public void m26853a(TbsMediaPlayer.TbsMediaPlayerListener tbsMediaPlayerListener) {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setPlayerListener", new Class[]{Object.class}, tbsMediaPlayerListener);
    }

    /* renamed from: a */
    public void m26852a(String str, Bundle bundle) {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "startPlay", new Class[]{String.class, Bundle.class}, str, bundle);
    }

    /* renamed from: a */
    public boolean m26858a() {
        return this.f46275b != null;
    }

    /* renamed from: b */
    public float m26851b() {
        Float f = (Float) this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "getVolume", new Class[0], new Object[0]);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    /* renamed from: b */
    public void m26850b(int i) {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "audio", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: c */
    public void m26849c() {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "pause", new Class[0], new Object[0]);
    }

    /* renamed from: d */
    public void m26848d() {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "play", new Class[0], new Object[0]);
    }

    /* renamed from: e */
    public void m26847e() {
        this.f46274a.invokeMethod(this.f46275b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "close", new Class[0], new Object[0]);
    }
}
