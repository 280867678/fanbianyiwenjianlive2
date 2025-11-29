package com.hex.wanshiwu.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.aiyouni.sdd67.R;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;

/* renamed from: com.hex.wanshiwu.v2.widget.GHSVideoPlayer */
/* loaded from: classes2.dex */
public class GHSVideoPlayer extends StandardGSYVideoPlayer {
    public GHSVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.ghs_video_layout;
    }

    public GHSVideoPlayer(Context context) {
        super(context);
    }

    public GHSVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
