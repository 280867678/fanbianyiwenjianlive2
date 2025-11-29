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
import com.alibaba.fastjson.asm.Label;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.t */
/* loaded from: classes2.dex */
public class C3761t extends FrameLayout implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public Object f11252a;

    /* renamed from: b */
    public C3776v f11253b;

    /* renamed from: c */
    public VideoView f11254c;

    /* renamed from: d */
    public Context f11255d;

    /* renamed from: e */
    public String f11256e;

    public C3761t(Context context) {
        super(context.getApplicationContext());
        this.f11255d = null;
        this.f11255d = context;
    }

    /* renamed from: b */
    private void m11540b(Bundle bundle, Object obj) {
        boolean z;
        m11545a();
        if (m11541b()) {
            bundle.putInt("callMode", bundle.getInt("callMode"));
            z = this.f11253b.m11467a(this.f11252a, bundle, this, obj);
        } else {
            z = false;
        }
        if (!z) {
            VideoView videoView = this.f11254c;
            if (videoView != null) {
                videoView.stopPlayback();
            }
            if (this.f11254c == null) {
                this.f11254c = new VideoView(getContext());
            }
            this.f11256e = bundle.getString("videoUrl");
            this.f11254c.setVideoURI(Uri.parse(this.f11256e));
            this.f11254c.setOnErrorListener(this);
            Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
            intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
            Context applicationContext = getContext().getApplicationContext();
            intent.setPackage(applicationContext.getPackageName());
            applicationContext.startActivity(intent);
        }
    }

    /* renamed from: a */
    public void m11545a() {
        setBackgroundColor(-16777216);
        if (this.f11253b == null) {
            C3723f.m11762a(true).m11764a(getContext().getApplicationContext(), false, false);
            C3762u a = C3723f.m11762a(true).m11766a();
            DexLoader dexLoader = null;
            if (a != null) {
                dexLoader = a.m11534b();
            }
            if (dexLoader != null && QbSdk.canLoadVideo(getContext())) {
                this.f11253b = new C3776v(dexLoader);
            }
        }
        C3776v vVar = this.f11253b;
        if (vVar != null && this.f11252a == null) {
            this.f11252a = vVar.m11470a(getContext().getApplicationContext());
        }
    }

    /* renamed from: a */
    public void m11544a(Activity activity) {
        VideoView videoView;
        if (!m11541b() && (videoView = this.f11254c) != null) {
            if (videoView.getParent() == null) {
                Window window = activity.getWindow();
                FrameLayout frameLayout = (FrameLayout) window.getDecorView();
                window.addFlags(1024);
                window.addFlags(128);
                frameLayout.setBackgroundColor(-16777216);
                MediaController mediaController = new MediaController(activity);
                mediaController.setMediaPlayer(this.f11254c);
                this.f11254c.setMediaController(mediaController);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                frameLayout.addView(this.f11254c, layoutParams);
            }
            if (Build.VERSION.SDK_INT >= 8) {
                this.f11254c.start();
            }
        }
    }

    /* renamed from: a */
    public void m11543a(Activity activity, int i) {
        VideoView videoView;
        VideoView videoView2;
        if (i == 3 && !m11541b() && (videoView2 = this.f11254c) != null) {
            videoView2.pause();
        }
        if (i == 4) {
            this.f11255d = null;
            if (!m11541b() && (videoView = this.f11254c) != null) {
                videoView.stopPlayback();
                this.f11254c = null;
            }
        }
        if (i == 2 && !m11541b()) {
            this.f11255d = activity;
            m11544a(activity);
        }
        if (m11541b()) {
            this.f11253b.m11468a(this.f11252a, activity, i);
        }
    }

    /* renamed from: a */
    public void m11542a(Bundle bundle, Object obj) {
        m11540b(bundle, obj);
    }

    /* renamed from: b */
    public boolean m11541b() {
        return (this.f11253b == null || this.f11252a == null) ? false : true;
    }

    /* renamed from: c */
    public void m11539c() {
        if (m11541b()) {
            this.f11253b.m11469a(this.f11252a);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            if (this.f11255d instanceof Activity) {
                Activity activity = (Activity) this.f11255d;
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            }
            Context context = getContext();
            if (context != null) {
                Toast.makeText(context, "播放失败，请选择其它播放器播放", 1).show();
                Context applicationContext = context.getApplicationContext();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
                intent.setDataAndType(Uri.parse(this.f11256e), "video/*");
                applicationContext.startActivity(intent);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
