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
import com.iceteck.silicompressorr.FileUtils;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.t */
/* loaded from: classes9.dex */
class C8599t extends FrameLayout implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    private Object f3847a;

    /* renamed from: b */
    private C8614v f3848b;

    /* renamed from: c */
    private VideoView f3849c;

    /* renamed from: d */
    private Context f3850d;

    /* renamed from: e */
    private String f3851e;

    public C8599t(Context context) {
        super(context.getApplicationContext());
        this.f3850d = null;
        this.f3850d = context;
    }

    /* renamed from: b */
    private void m600b(Bundle bundle, Object obj) {
        boolean z;
        m605a();
        if (m601b()) {
            bundle.putInt("callMode", bundle.getInt("callMode"));
            z = this.f3848b.m527a(this.f3847a, bundle, this, obj);
        } else {
            z = false;
        }
        if (!z) {
            VideoView videoView = this.f3849c;
            if (videoView != null) {
                videoView.stopPlayback();
            }
            if (this.f3849c == null) {
                this.f3849c = new VideoView(getContext());
            }
            this.f3851e = bundle.getString("videoUrl");
            this.f3849c.setVideoURI(Uri.parse(this.f3851e));
            this.f3849c.setOnErrorListener(this);
            Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
            intent.addFlags(268435456);
            Context applicationContext = getContext().getApplicationContext();
            intent.setPackage(applicationContext.getPackageName());
            applicationContext.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m605a() {
        setBackgroundColor(-16777216);
        if (this.f3848b == null) {
            C8561f.m822a(true).m824a(getContext().getApplicationContext(), false, false);
            C8600u a = C8561f.m822a(true).m826a();
            DexLoader dexLoader = null;
            if (a != null) {
                dexLoader = a.m594b();
            }
            if (dexLoader != null && QbSdk.canLoadVideo(getContext())) {
                this.f3848b = new C8614v(dexLoader);
            }
        }
        C8614v vVar = this.f3848b;
        if (vVar != null && this.f3847a == null) {
            this.f3847a = vVar.m530a(getContext().getApplicationContext());
        }
    }

    /* renamed from: a */
    public void m604a(Activity activity) {
        VideoView videoView;
        if (!m601b() && (videoView = this.f3849c) != null) {
            if (videoView.getParent() == null) {
                Window window = activity.getWindow();
                FrameLayout frameLayout = (FrameLayout) window.getDecorView();
                window.addFlags(1024);
                window.addFlags(128);
                frameLayout.setBackgroundColor(-16777216);
                MediaController mediaController = new MediaController(activity);
                mediaController.setMediaPlayer(this.f3849c);
                this.f3849c.setMediaController(mediaController);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                frameLayout.addView(this.f3849c, layoutParams);
            }
            if (Build.VERSION.SDK_INT >= 8) {
                this.f3849c.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m603a(Activity activity, int i) {
        VideoView videoView;
        VideoView videoView2;
        if (i == 3 && !m601b() && (videoView2 = this.f3849c) != null) {
            videoView2.pause();
        }
        if (i == 4) {
            this.f3850d = null;
            if (!m601b() && (videoView = this.f3849c) != null) {
                videoView.stopPlayback();
                this.f3849c = null;
            }
        }
        if (i == 2 && !m601b()) {
            this.f3850d = activity;
            m604a(activity);
        }
        if (m601b()) {
            this.f3848b.m528a(this.f3847a, activity, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m602a(Bundle bundle, Object obj) {
        m600b(bundle, obj);
    }

    /* renamed from: b */
    public boolean m601b() {
        return (this.f3848b == null || this.f3847a == null) ? false : true;
    }

    /* renamed from: c */
    public void m599c() {
        if (m601b()) {
            this.f3848b.m529a(this.f3847a);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            if (this.f3850d instanceof Activity) {
                Activity activity = (Activity) this.f3850d;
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
                intent.setDataAndType(Uri.parse(this.f3851e), FileUtils.MIME_TYPE_VIDEO);
                applicationContext.startActivity(intent);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
