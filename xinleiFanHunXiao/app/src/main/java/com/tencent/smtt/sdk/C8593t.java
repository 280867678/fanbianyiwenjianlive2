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
/* loaded from: classes12.dex */
class C8593t extends FrameLayout implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    private Object f3849a;

    /* renamed from: b */
    private C8608v f3850b;

    /* renamed from: c */
    private VideoView f3851c;

    /* renamed from: d */
    private Context f3852d;

    /* renamed from: e */
    private String f3853e;

    public C8593t(Context context) {
        super(context.getApplicationContext());
        this.f3852d = null;
        this.f3852d = context;
    }

    /* renamed from: b */
    private void m727b(Bundle bundle, Object obj) {
        boolean z;
        m732a();
        if (m728b()) {
            bundle.putInt("callMode", bundle.getInt("callMode"));
            z = this.f3850b.m654a(this.f3849a, bundle, this, obj);
        } else {
            z = false;
        }
        if (!z) {
            VideoView videoView = this.f3851c;
            if (videoView != null) {
                videoView.stopPlayback();
            }
            if (this.f3851c == null) {
                this.f3851c = new VideoView(getContext());
            }
            this.f3853e = bundle.getString("videoUrl");
            this.f3851c.setVideoURI(Uri.parse(this.f3853e));
            this.f3851c.setOnErrorListener(this);
            Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
            intent.addFlags(268435456);
            Context applicationContext = getContext().getApplicationContext();
            intent.setPackage(applicationContext.getPackageName());
            applicationContext.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m732a() {
        setBackgroundColor(-16777216);
        if (this.f3850b == null) {
            C8555f.m949a(true).m951a(getContext().getApplicationContext(), false, false);
            C8594u a = C8555f.m949a(true).m953a();
            DexLoader dexLoader = null;
            if (a != null) {
                dexLoader = a.m721b();
            }
            if (dexLoader != null && QbSdk.canLoadVideo(getContext())) {
                this.f3850b = new C8608v(dexLoader);
            }
        }
        C8608v vVar = this.f3850b;
        if (vVar != null && this.f3849a == null) {
            this.f3849a = vVar.m657a(getContext().getApplicationContext());
        }
    }

    /* renamed from: a */
    public void m731a(Activity activity) {
        VideoView videoView;
        if (!m728b() && (videoView = this.f3851c) != null) {
            if (videoView.getParent() == null) {
                Window window = activity.getWindow();
                FrameLayout frameLayout = (FrameLayout) window.getDecorView();
                window.addFlags(1024);
                window.addFlags(128);
                frameLayout.setBackgroundColor(-16777216);
                MediaController mediaController = new MediaController(activity);
                mediaController.setMediaPlayer(this.f3851c);
                this.f3851c.setMediaController(mediaController);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                frameLayout.addView(this.f3851c, layoutParams);
            }
            if (Build.VERSION.SDK_INT >= 8) {
                this.f3851c.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m730a(Activity activity, int i) {
        VideoView videoView;
        VideoView videoView2;
        if (i == 3 && !m728b() && (videoView2 = this.f3851c) != null) {
            videoView2.pause();
        }
        if (i == 4) {
            this.f3852d = null;
            if (!m728b() && (videoView = this.f3851c) != null) {
                videoView.stopPlayback();
                this.f3851c = null;
            }
        }
        if (i == 2 && !m728b()) {
            this.f3852d = activity;
            m731a(activity);
        }
        if (m728b()) {
            this.f3850b.m655a(this.f3849a, activity, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m729a(Bundle bundle, Object obj) {
        m727b(bundle, obj);
    }

    /* renamed from: b */
    public boolean m728b() {
        return (this.f3850b == null || this.f3849a == null) ? false : true;
    }

    /* renamed from: c */
    public void m726c() {
        if (m728b()) {
            this.f3850b.m656a(this.f3849a);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            if (this.f3852d instanceof Activity) {
                Activity activity = (Activity) this.f3852d;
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
                intent.setDataAndType(Uri.parse(this.f3853e), FileUtils.MIME_TYPE_VIDEO);
                applicationContext.startActivity(intent);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
