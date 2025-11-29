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

/* loaded from: classes2.dex */
public class t extends FrameLayout implements MediaPlayer.OnErrorListener {

    /* renamed from: a  reason: collision with root package name */
    public Object f7137a;

    /* renamed from: b  reason: collision with root package name */
    public v f7138b;

    /* renamed from: c  reason: collision with root package name */
    public VideoView f7139c;

    /* renamed from: d  reason: collision with root package name */
    public Context f7140d;

    /* renamed from: e  reason: collision with root package name */
    public String f7141e;

    public t(Context context) {
        super(context.getApplicationContext());
        this.f7140d = null;
        this.f7140d = context;
    }

    private void b(Bundle bundle, Object obj) {
        boolean z;
        a();
        if (b()) {
            bundle.putInt("callMode", bundle.getInt("callMode"));
            z = this.f7138b.a(this.f7137a, bundle, this, obj);
        } else {
            z = false;
        }
        if (!z) {
            VideoView videoView = this.f7139c;
            if (videoView != null) {
                videoView.stopPlayback();
            }
            if (this.f7139c == null) {
                this.f7139c = new VideoView(getContext());
            }
            this.f7141e = bundle.getString("videoUrl");
            this.f7139c.setVideoURI(Uri.parse(this.f7141e));
            this.f7139c.setOnErrorListener(this);
            Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
            intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
            Context applicationContext = getContext().getApplicationContext();
            intent.setPackage(applicationContext.getPackageName());
            applicationContext.startActivity(intent);
        }
    }

    public void a() {
        setBackgroundColor(-16777216);
        if (this.f7138b == null) {
            f.a(true).a(getContext().getApplicationContext(), false, false);
            u a2 = f.a(true).a();
            DexLoader dexLoader = null;
            if (a2 != null) {
                dexLoader = a2.b();
            }
            if (dexLoader != null && QbSdk.canLoadVideo(getContext())) {
                this.f7138b = new v(dexLoader);
            }
        }
        v vVar = this.f7138b;
        if (vVar != null && this.f7137a == null) {
            this.f7137a = vVar.a(getContext().getApplicationContext());
        }
    }

    public void a(Activity activity) {
        VideoView videoView;
        if (!b() && (videoView = this.f7139c) != null) {
            if (videoView.getParent() == null) {
                Window window = activity.getWindow();
                FrameLayout frameLayout = (FrameLayout) window.getDecorView();
                window.addFlags(1024);
                window.addFlags(128);
                frameLayout.setBackgroundColor(-16777216);
                MediaController mediaController = new MediaController(activity);
                mediaController.setMediaPlayer(this.f7139c);
                this.f7139c.setMediaController(mediaController);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                frameLayout.addView(this.f7139c, layoutParams);
            }
            if (Build.VERSION.SDK_INT >= 8) {
                this.f7139c.start();
            }
        }
    }

    public void a(Activity activity, int i2) {
        VideoView videoView;
        VideoView videoView2;
        if (i2 == 3 && !b() && (videoView2 = this.f7139c) != null) {
            videoView2.pause();
        }
        if (i2 == 4) {
            this.f7140d = null;
            if (!b() && (videoView = this.f7139c) != null) {
                videoView.stopPlayback();
                this.f7139c = null;
            }
        }
        if (i2 == 2 && !b()) {
            this.f7140d = activity;
            a(activity);
        }
        if (b()) {
            this.f7138b.a(this.f7137a, activity, i2);
        }
    }

    public void a(Bundle bundle, Object obj) {
        b(bundle, obj);
    }

    public boolean b() {
        return (this.f7138b == null || this.f7137a == null) ? false : true;
    }

    public void c() {
        if (b()) {
            this.f7138b.a(this.f7137a);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        try {
            if (this.f7140d instanceof Activity) {
                Activity activity = (Activity) this.f7140d;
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
                intent.setDataAndType(Uri.parse(this.f7141e), "video/*");
                applicationContext.startActivity(intent);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
