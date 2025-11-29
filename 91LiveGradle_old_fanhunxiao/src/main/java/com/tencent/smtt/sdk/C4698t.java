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

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.t */
public class C4698t extends FrameLayout implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    private Object f2597a;

    /* renamed from: b */
    private C4713v f2598b;

    /* renamed from: c */
    private VideoView f2599c;

    /* renamed from: d */
    private Context f2600d = null;

    /* renamed from: e */
    private String f2601e;

    public C4698t(Context context) {
        super(context.getApplicationContext());
        this.f2600d = context;
    }

    /* renamed from: b */
    private void m2760b(Bundle bundle, Object obj) {
        boolean z;
        mo52434a();
        if (mo52438b()) {
            bundle.putInt("callMode", bundle.getInt("callMode"));
            z = this.f2598b.mo52496a(this.f2597a, bundle, this, obj);
        } else {
            z = false;
        }
        if (!z) {
            VideoView videoView = this.f2599c;
            if (videoView != null) {
                videoView.stopPlayback();
            }
            if (this.f2599c == null) {
                this.f2599c = new VideoView(getContext());
            }
            this.f2601e = bundle.getString("videoUrl");
            this.f2599c.setVideoURI(Uri.parse(this.f2601e));
            this.f2599c.setOnErrorListener(this);
            Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
            intent.addFlags(268435456);
            Context applicationContext = getContext().getApplicationContext();
            intent.setPackage(applicationContext.getPackageName());
            applicationContext.startActivity(intent);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52434a() {
        setBackgroundColor(-16777216);
        if (this.f2598b == null) {
            C4660f.m2539a(true).mo52303a(getContext().getApplicationContext(), false, false);
            C4699u a = C4660f.m2539a(true).mo52302a();
            DexLoader dexLoader = null;
            if (a != null) {
                dexLoader = a.mo52445b();
            }
            if (dexLoader != null && QbSdk.canLoadVideo(getContext())) {
                this.f2598b = new C4713v(dexLoader);
            }
        }
        C4713v vVar = this.f2598b;
        if (vVar != null && this.f2597a == null) {
            this.f2597a = vVar.mo52493a(getContext().getApplicationContext());
        }
    }

    /* renamed from: a */
    public void mo52435a(Activity activity) {
        VideoView videoView;
        if (!mo52438b() && (videoView = this.f2599c) != null) {
            if (videoView.getParent() == null) {
                Window window = activity.getWindow();
                FrameLayout frameLayout = (FrameLayout) window.getDecorView();
                window.addFlags(1024);
                window.addFlags(128);
                frameLayout.setBackgroundColor(-16777216);
                MediaController mediaController = new MediaController(activity);
                mediaController.setMediaPlayer(this.f2599c);
                this.f2599c.setMediaController(mediaController);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                frameLayout.addView(this.f2599c, layoutParams);
            }
            if (Build.VERSION.SDK_INT >= 8) {
                this.f2599c.start();
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52436a(Activity activity, int i) {
        VideoView videoView;
        VideoView videoView2;
        if (i == 3 && !mo52438b() && (videoView2 = this.f2599c) != null) {
            videoView2.pause();
        }
        if (i == 4) {
            this.f2600d = null;
            if (!mo52438b() && (videoView = this.f2599c) != null) {
                videoView.stopPlayback();
                this.f2599c = null;
            }
        }
        if (i == 2 && !mo52438b()) {
            this.f2600d = activity;
            mo52435a(activity);
        }
        if (mo52438b()) {
            this.f2598b.mo52495a(this.f2597a, activity, i);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52437a(Bundle bundle, Object obj) {
        m2760b(bundle, obj);
    }

    /* renamed from: b */
    public boolean mo52438b() {
        return (this.f2598b == null || this.f2597a == null) ? false : true;
    }

    /* renamed from: c */
    public void mo52439c() {
        if (mo52438b()) {
            this.f2598b.mo52494a(this.f2597a);
        }
    }

    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            if (this.f2600d instanceof Activity) {
                Activity activity = (Activity) this.f2600d;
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
                intent.setDataAndType(Uri.parse(this.f2601e), FileUtils.MIME_TYPE_VIDEO);
                applicationContext.startActivity(intent);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
