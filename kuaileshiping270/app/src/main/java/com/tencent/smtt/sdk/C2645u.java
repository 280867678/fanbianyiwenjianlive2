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

/* renamed from: com.tencent.smtt.sdk.u */
/* loaded from: classes4.dex */
public class C2645u extends FrameLayout implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public Object f1825a;

    /* renamed from: b */
    public C2660w f1826b;

    /* renamed from: c */
    public VideoView f1827c;

    /* renamed from: d */
    public Context f1828d;

    /* renamed from: e */
    public String f1829e;

    public C2645u(Context context) {
        super(context.getApplicationContext());
        this.f1828d = null;
        this.f1828d = context;
    }

    /* renamed from: b */
    private void m427b(Bundle bundle, Object obj) {
        boolean z;
        m432a();
        if (m428b()) {
            bundle.putInt("callMode", bundle.getInt("callMode"));
            z = this.f1826b.m355a(this.f1825a, bundle, this, obj);
        } else {
            z = false;
        }
        if (!z) {
            VideoView videoView = this.f1827c;
            if (videoView != null) {
                videoView.stopPlayback();
            }
            if (this.f1827c == null) {
                this.f1827c = new VideoView(getContext());
            }
            String string = bundle.getString("videoUrl");
            this.f1829e = string;
            this.f1827c.setVideoURI(Uri.parse(string));
            this.f1827c.setOnErrorListener(this);
            Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
            intent.addFlags(268435456);
            Context applicationContext = getContext().getApplicationContext();
            intent.setPackage(applicationContext.getPackageName());
            applicationContext.startActivity(intent);
        }
    }

    /* renamed from: a */
    public void m432a() {
        setBackgroundColor(-16777216);
        if (this.f1826b == null) {
            C2608g.m657a(true).m659a(getContext().getApplicationContext(), false, false);
            C2659v a = C2608g.m657a(true).m661a();
            DexLoader dexLoader = null;
            if (a != null) {
                dexLoader = a.m362b();
            }
            if (dexLoader != null && QbSdk.canLoadVideo(getContext())) {
                this.f1826b = new C2660w(dexLoader);
            }
        }
        C2660w wVar = this.f1826b;
        if (wVar != null && this.f1825a == null) {
            this.f1825a = wVar.m358a(getContext().getApplicationContext());
        }
    }

    /* renamed from: a */
    public void m431a(Activity activity) {
        VideoView videoView;
        if (!m428b() && (videoView = this.f1827c) != null) {
            if (videoView.getParent() == null) {
                Window window = activity.getWindow();
                FrameLayout frameLayout = (FrameLayout) window.getDecorView();
                window.addFlags(1024);
                window.addFlags(128);
                frameLayout.setBackgroundColor(-16777216);
                MediaController mediaController = new MediaController(activity);
                mediaController.setMediaPlayer(this.f1827c);
                this.f1827c.setMediaController(mediaController);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                frameLayout.addView(this.f1827c, layoutParams);
            }
            if (Build.VERSION.SDK_INT >= 8) {
                this.f1827c.start();
            }
        }
    }

    /* renamed from: a */
    public void m430a(Activity activity, int i) {
        VideoView videoView;
        VideoView videoView2;
        if (i == 3 && !m428b() && (videoView2 = this.f1827c) != null) {
            videoView2.pause();
        }
        if (i == 4) {
            this.f1828d = null;
            if (!m428b() && (videoView = this.f1827c) != null) {
                videoView.stopPlayback();
                this.f1827c = null;
            }
        }
        if (i == 2 && !m428b()) {
            this.f1828d = activity;
            m431a(activity);
        }
        if (m428b()) {
            this.f1826b.m356a(this.f1825a, activity, i);
        }
    }

    /* renamed from: a */
    public void m429a(Bundle bundle, Object obj) {
        m427b(bundle, obj);
    }

    /* renamed from: b */
    public boolean m428b() {
        return (this.f1826b == null || this.f1825a == null) ? false : true;
    }

    /* renamed from: c */
    public void m426c() {
        if (m428b()) {
            this.f1826b.m357a(this.f1825a);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            if (this.f1828d instanceof Activity) {
                Activity activity = (Activity) this.f1828d;
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            }
            Context context = getContext();
            if (context != null) {
                Toast.makeText(context, "播放失败，请选择其它播放器播放", 1).show();
                Context applicationContext = context.getApplicationContext();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.setDataAndType(Uri.parse(this.f1829e), "video/*");
                applicationContext.startActivity(intent);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
