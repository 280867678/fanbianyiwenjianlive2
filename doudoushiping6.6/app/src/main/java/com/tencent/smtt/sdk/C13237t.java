package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;
import com.tencent.smtt.export.external.DexLoader;
import com.umeng.socialize.net.dplus.C16398a;

/* renamed from: com.tencent.smtt.sdk.t */
/* loaded from: classes5.dex */
class C13237t extends FrameLayout implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    private Object f46304a;

    /* renamed from: b */
    private C13252v f46305b;

    /* renamed from: c */
    private VideoView f46306c;

    /* renamed from: d */
    private Context f46307d;

    /* renamed from: e */
    private String f46308e;

    public C13237t(Context context) {
        super(context.getApplicationContext());
        this.f46307d = null;
        this.f46307d = context;
    }

    /* renamed from: b */
    private void m26801b(Bundle bundle, Object obj) {
        boolean z;
        m26806a();
        if (m26802b()) {
            bundle.putInt("callMode", bundle.getInt("callMode"));
            z = this.f46305b.m26728a(this.f46304a, bundle, this, obj);
        } else {
            z = false;
        }
        if (!z) {
            VideoView videoView = this.f46306c;
            if (videoView != null) {
                videoView.stopPlayback();
            }
            if (this.f46306c == null) {
                this.f46306c = new VideoView(getContext());
            }
            this.f46308e = bundle.getString("videoUrl");
            this.f46306c.setVideoURI(Uri.parse(this.f46308e));
            this.f46306c.setOnErrorListener(this);
            Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
            intent.addFlags(C16398a.f51297ad);
            Context applicationContext = getContext().getApplicationContext();
            intent.setPackage(applicationContext.getPackageName());
            applicationContext.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26806a() {
        setBackgroundColor(-16777216);
        if (this.f46305b == null) {
            C13199f.m27023a(true).m27025a(getContext().getApplicationContext(), false, false);
            C13238u a = C13199f.m27023a(true).m27027a();
            DexLoader dexLoader = null;
            if (a != null) {
                dexLoader = a.m26795b();
            }
            if (dexLoader != null && QbSdk.canLoadVideo(getContext())) {
                this.f46305b = new C13252v(dexLoader);
            }
        }
        C13252v vVar = this.f46305b;
        if (vVar != null && this.f46304a == null) {
            this.f46304a = vVar.m26731a(getContext().getApplicationContext());
        }
    }

    /* renamed from: a */
    public void m26805a(Activity activity) {
        VideoView videoView;
        if (!m26802b() && (videoView = this.f46306c) != null) {
            if (videoView.getParent() == null) {
                Window window = activity.getWindow();
                FrameLayout frameLayout = (FrameLayout) window.getDecorView();
                window.addFlags(1024);
                window.addFlags(128);
                frameLayout.setBackgroundColor(-16777216);
                MediaController mediaController = new MediaController(activity);
                mediaController.setMediaPlayer(this.f46306c);
                this.f46306c.setMediaController(mediaController);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                frameLayout.addView(this.f46306c, layoutParams);
            }
            if (Build.VERSION.SDK_INT >= 8) {
                this.f46306c.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26804a(Activity activity, int i) {
        VideoView videoView;
        VideoView videoView2;
        if (i == 3 && !m26802b() && (videoView2 = this.f46306c) != null) {
            videoView2.pause();
        }
        if (i == 4) {
            this.f46307d = null;
            if (!m26802b() && (videoView = this.f46306c) != null) {
                videoView.stopPlayback();
                this.f46306c = null;
            }
        }
        if (i == 2 && !m26802b()) {
            this.f46307d = activity;
            m26805a(activity);
        }
        if (m26802b()) {
            this.f46305b.m26729a(this.f46304a, activity, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26803a(Bundle bundle, Object obj) {
        m26801b(bundle, obj);
    }

    /* renamed from: b */
    public boolean m26802b() {
        return (this.f46305b == null || this.f46304a == null) ? false : true;
    }

    /* renamed from: c */
    public void m26800c() {
        if (m26802b()) {
            this.f46305b.m26730a(this.f46304a);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            if (this.f46307d instanceof Activity) {
                Activity activity = (Activity) this.f46307d;
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            }
            Context context = getContext();
            if (context != null) {
                Toast.makeText(context, "播放失败，请选择其它播放器播放", 1).show();
                Context applicationContext = context.getApplicationContext();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(C16398a.f51297ad);
                intent.setDataAndType(Uri.parse(this.f46308e), "video/*");
                applicationContext.startActivity(intent);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
