package com.previewlibrary;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Toast;
import android.widget.VideoView;

/* loaded from: classes4.dex */
public class GPVideoPlayerActivity extends Activity {

    /* renamed from: a */
    VideoView f38580a;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C11281R.C11285layout.activity_gpvideoplayer);
        this.f38580a = (VideoView) findViewById(C11281R.C11284id.gpVideo);
        this.f38580a.setVideoPath(getIntent().getStringExtra("url"));
        this.f38580a.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.previewlibrary.GPVideoPlayerActivity.1
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                Toast.makeText(GPVideoPlayerActivity.this, C11281R.string.Playback_failed, 0).show();
                return false;
            }
        });
        this.f38580a.start();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.f38580a.isPlaying()) {
            this.f38580a.start();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f38580a.pause();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f38580a.stopPlayback();
    }

    /* renamed from: a */
    public static void m34046a(Context context, String str) {
        Intent intent = new Intent(context, GPVideoPlayerActivity.class);
        intent.putExtra("url", str);
        context.startActivity(intent);
    }
}
