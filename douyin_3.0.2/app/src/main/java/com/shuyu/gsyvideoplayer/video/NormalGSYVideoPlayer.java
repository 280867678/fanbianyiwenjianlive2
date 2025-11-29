package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.shuyu.gsyvideoplayer.C5633R;

/* loaded from: classes2.dex */
public class NormalGSYVideoPlayer extends StandardGSYVideoPlayer {
    public NormalGSYVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public NormalGSYVideoPlayer(Context context) {
        super(context);
    }

    public NormalGSYVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C5633R.C5636layout.video_layout_normal;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: b */
    public void mo5177b() {
        if (this.f30566ay instanceof ImageView) {
            ImageView imageView = (ImageView) this.f30566ay;
            if (this.f30590bb == 2) {
                imageView.setImageResource(C5633R.C5634drawable.video_click_pause_selector);
            } else if (this.f30590bb == 7) {
                imageView.setImageResource(C5633R.C5634drawable.video_click_play_selector);
            } else {
                imageView.setImageResource(C5633R.C5634drawable.video_click_play_selector);
            }
        }
    }
}
