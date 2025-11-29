package com.slzhibo.library.ui.view.widget.svga;

import android.widget.ImageView.ScaleType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class SVGAImageView$startAnimation$1 implements Runnable {
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAImageView this$0;

    SVGAImageView$startAnimation$1(SVGAImageView sVGAImageView, SVGAVideoEntity sVGAVideoEntity) {
        this.this$0 = sVGAImageView;
        this.$videoItem = sVGAVideoEntity;
    }

    public final void run() {
        this.$videoItem.setAntiAlias(SVGAImageView.access$getMAntiAlias$p(this.this$0));
        this.this$0.setVideoItem(this.$videoItem);
        SVGADrawable access$getSVGADrawable = SVGAImageView.access$getSVGADrawable(this.this$0);
        if (access$getSVGADrawable != null) {
            ScaleType scaleType = this.this$0.getScaleType();
            Intrinsics.checkNotNullExpressionValue(scaleType, "scaleType");
            access$getSVGADrawable.setScaleType(scaleType);
        }
        if (SVGAImageView.access$getMAutoPlay$p(this.this$0)) {
            this.this$0.startAnimation();
        }
    }
}
