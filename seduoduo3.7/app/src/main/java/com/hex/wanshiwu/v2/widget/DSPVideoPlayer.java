package com.hex.wanshiwu.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.aiyouni.sdd67.R;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DSPVideoPlayer.kt */
/* renamed from: com.hex.wanshiwu.v2.widget.DSPVideoPlayer */
/* loaded from: classes2.dex */
public final class DSPVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: a */
    public ImageView f32321a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DSPVideoPlayer(@NotNull Context context, @Nullable Boolean bool) {
        super(context, bool);
        Intrinsics.m3923c(context, "context");
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.dsp_video_layout;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(@Nullable Context context) {
        super.init(context);
        View findViewById = findViewById(R.id.thumbImage);
        Intrinsics.m3926b(findViewById, "findViewById(R.id.thumbImage)");
        this.f32321a = (ImageView) findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DSPVideoPlayer(@NotNull Context context) {
        super(context);
        Intrinsics.m3923c(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DSPVideoPlayer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m3923c(context, "context");
    }
}
