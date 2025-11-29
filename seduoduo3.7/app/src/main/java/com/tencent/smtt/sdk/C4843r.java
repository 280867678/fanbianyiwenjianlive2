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
import com.lody.virtual.remote.InstalledAppInfo;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.r */
/* loaded from: classes2.dex */
public class C4843r extends FrameLayout implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public Object f33595a;

    /* renamed from: b */
    public C4850t f33596b;

    /* renamed from: c */
    public VideoView f33597c;

    /* renamed from: d */
    public Context f33598d;

    /* renamed from: e */
    public String f33599e;

    public C4843r(Context context) {
        super(context.getApplicationContext());
        this.f33598d = null;
        this.f33598d = context;
    }

    /* renamed from: b */
    private void m7842b(Bundle bundle, Object obj) {
        boolean z;
        m7847a();
        if (m7843b()) {
            bundle.putInt("callMode", bundle.getInt("callMode"));
            z = this.f33596b.m7804a(this.f33595a, bundle, this, obj);
        } else {
            z = false;
        }
        if (!z) {
            VideoView videoView = this.f33597c;
            if (videoView != null) {
                videoView.stopPlayback();
            }
            if (this.f33597c == null) {
                this.f33597c = new VideoView(getContext());
            }
            this.f33599e = bundle.getString("videoUrl");
            this.f33597c.setVideoURI(Uri.parse(this.f33599e));
            this.f33597c.setOnErrorListener(this);
            Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
            intent.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
            Context applicationContext = getContext().getApplicationContext();
            intent.setPackage(applicationContext.getPackageName());
            applicationContext.startActivity(intent);
        }
    }

    /* renamed from: a */
    public void m7847a() {
        setBackgroundColor(WebView.NIGHT_MODE_COLOR);
        if (this.f33596b == null) {
            C4810d.m8036a(true).m8038a(getContext().getApplicationContext(), false, false);
            C4844s a = C4810d.m8036a(true).m8040a();
            DexLoader dexLoader = null;
            if (a != null) {
                dexLoader = a.m7836b();
            }
            if (dexLoader != null && QbSdk.canLoadVideo(getContext())) {
                this.f33596b = new C4850t(dexLoader);
            }
        }
        C4850t tVar = this.f33596b;
        if (tVar != null && this.f33595a == null) {
            this.f33595a = tVar.m7807a(getContext().getApplicationContext());
        }
    }

    /* renamed from: a */
    public void m7846a(Activity activity) {
        VideoView videoView;
        if (!m7843b() && (videoView = this.f33597c) != null) {
            if (videoView.getParent() == null) {
                Window window = activity.getWindow();
                FrameLayout frameLayout = (FrameLayout) window.getDecorView();
                window.addFlags(1024);
                window.addFlags(128);
                frameLayout.setBackgroundColor(WebView.NIGHT_MODE_COLOR);
                MediaController mediaController = new MediaController(activity);
                mediaController.setMediaPlayer(this.f33597c);
                this.f33597c.setMediaController(mediaController);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                frameLayout.addView(this.f33597c, layoutParams);
            }
            if (Build.VERSION.SDK_INT >= 8) {
                this.f33597c.start();
            }
        }
    }

    /* renamed from: a */
    public void m7845a(Activity activity, int i) {
        VideoView videoView;
        VideoView videoView2;
        if (i == 3 && !m7843b() && (videoView2 = this.f33597c) != null) {
            videoView2.pause();
        }
        if (i == 4) {
            this.f33598d = null;
            if (!m7843b() && (videoView = this.f33597c) != null) {
                videoView.stopPlayback();
                this.f33597c = null;
            }
        }
        if (i == 2 && !m7843b()) {
            this.f33598d = activity;
            m7846a(activity);
        }
        if (m7843b()) {
            this.f33596b.m7805a(this.f33595a, activity, i);
        }
    }

    /* renamed from: a */
    public void m7844a(Bundle bundle, Object obj) {
        m7842b(bundle, obj);
    }

    /* renamed from: b */
    public boolean m7843b() {
        return (this.f33596b == null || this.f33595a == null) ? false : true;
    }

    /* renamed from: c */
    public void m7841c() {
        if (m7843b()) {
            this.f33596b.m7806a(this.f33595a);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            if (this.f33598d instanceof Activity) {
                Activity activity = (Activity) this.f33598d;
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            }
            Context context = getContext();
            if (context != null) {
                Toast.makeText(context, "播放失败，请选择其它播放器播放", 1).show();
                Context applicationContext = context.getApplicationContext();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
                intent.setDataAndType(Uri.parse(this.f33599e), "video/*");
                applicationContext.startActivity(intent);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
