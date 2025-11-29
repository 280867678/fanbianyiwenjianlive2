package com.qq.ssw.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import tencent.p703vs.C5964j;

/* compiled from: DSPVideoPlayer.kt */
/* renamed from: com.qq.ssw.v2.widget.DSPVideoPlayer */
/* loaded from: classes.dex */
public final class DSPVideoPlayer extends StandardGSYVideoPlayer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DSPVideoPlayer(Context context) {
        super(context);
        C5964j.m2153e(context, UContent.f3484Q);
        new LinkedHashMap();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.dsp_video_layout;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        View findViewById = findViewById(R.id.thumbImage);
        C5964j.m2154d(findViewById, "findViewById(R.id.thumbImage)");
        ImageView imageView = (ImageView) findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DSPVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C5964j.m2153e(context, UContent.f3484Q);
        new LinkedHashMap();
    }
}
