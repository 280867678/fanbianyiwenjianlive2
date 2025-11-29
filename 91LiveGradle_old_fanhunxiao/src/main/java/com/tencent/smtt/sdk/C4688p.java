package com.tencent.smtt.sdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsMediaPlayer;

/* renamed from: com.tencent.smtt.sdk.p */
class C4688p {

    /* renamed from: a */
    private DexLoader f2567a = null;

    /* renamed from: b */
    private Object f2568b = null;

    public C4688p(DexLoader dexLoader, Context context) {
        this.f2567a = dexLoader;
        this.f2568b = this.f2567a.newInstance("com.tencent.tbs.player.TbsMediaPlayerProxy", new Class[]{Context.class}, context);
    }

    /* renamed from: a */
    public void mo52406a(float f) {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setVolume", new Class[]{Float.TYPE}, Float.valueOf(f));
    }

    /* renamed from: a */
    public void mo52407a(int i) {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "subtitle", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: a */
    public void mo52408a(long j) {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "seek", new Class[]{Long.TYPE}, Long.valueOf(j));
    }

    /* renamed from: a */
    public void mo52409a(SurfaceTexture surfaceTexture) {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setSurfaceTexture", new Class[]{SurfaceTexture.class}, surfaceTexture);
    }

    /* renamed from: a */
    public void mo52410a(TbsMediaPlayer.TbsMediaPlayerListener tbsMediaPlayerListener) {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "setPlayerListener", new Class[]{Object.class}, tbsMediaPlayerListener);
    }

    /* renamed from: a */
    public void mo52411a(String str, Bundle bundle) {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "startPlay", new Class[]{String.class, Bundle.class}, str, bundle);
    }

    /* renamed from: a */
    public boolean mo52412a() {
        return this.f2568b != null;
    }

    /* renamed from: b */
    public float mo52413b() {
        Float f = (Float) this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "getVolume", new Class[0], new Object[0]);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    /* renamed from: b */
    public void mo52414b(int i) {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "audio", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    /* renamed from: c */
    public void mo52415c() {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "pause", new Class[0], new Object[0]);
    }

    /* renamed from: d */
    public void mo52416d() {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", "play", new Class[0], new Object[0]);
    }

    /* renamed from: e */
    public void mo52417e() {
        this.f2567a.invokeMethod(this.f2568b, "com.tencent.tbs.player.TbsMediaPlayerProxy", MainFragment.CLOSE_EVENT, new Class[0], new Object[0]);
    }
}
