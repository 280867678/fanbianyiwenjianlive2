package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.blmvl.blvl.videoplayer.LongVideoPlayer;
import com.gyf.immersionbar.BarHide;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p135d.ContentUriUtil;
import p067e.p248k.p249a.ImmersionBar;

/* loaded from: classes.dex */
public class VideoSimplePlayActivity extends AbsActivity {

    /* renamed from: b */
    public LongVideoPlayer f963b;

    /* renamed from: c */
    public String f964c;

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5085a(BarHide.FLAG_HIDE_STATUS_BAR);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20654G() {
        try {
            this.f963b = (LongVideoPlayer) findViewById(R.id.video_play);
            this.f963b.setLooping(true);
            this.f963b.setSimpleView();
            if (Build.VERSION.SDK_INT >= 29) {
                this.f964c = ContentUriUtil.m9138a(this, Uri.parse(this.f964c));
            }
            LongVideoPlayer longVideoPlayer = this.f963b;
            longVideoPlayer.setUp("file://" + this.f964c, false, "");
            this.f963b.startPlayLogic();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        this.f964c = getIntent().getStringExtra("url");
        m20654G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LongVideoPlayer longVideoPlayer = this.f963b;
        if (longVideoPlayer != null) {
            longVideoPlayer.release();
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        LongVideoPlayer longVideoPlayer = this.f963b;
        if (longVideoPlayer != null) {
            longVideoPlayer.onVideoPause();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_simple_play;
    }

    /* renamed from: a */
    public static void m20653a(Context context, String str) {
        Intent intent = new Intent(context, VideoSimplePlayActivity.class);
        intent.putExtra("url", str);
        context.startActivity(intent);
    }
}
