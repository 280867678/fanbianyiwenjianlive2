package com.slzhibo.library.ui.view.widget.svga;

import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/slzhibo/library/ui/view/widget/svga/SVGAImageView$createParseCompletion$1", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$ParseCompletion;", "onComplete", "", "videoItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;", "onError", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGAImageView$createParseCompletion$1 implements SVGAParser$ParseCompletion {
    final /* synthetic */ WeakReference $ref;

    public void onError() {
    }

    SVGAImageView$createParseCompletion$1(WeakReference weakReference) {
        this.$ref = weakReference;
    }

    public void onComplete(@NotNull SVGAVideoEntity sVGAVideoEntity) {
        Intrinsics.checkNotNullParameter(sVGAVideoEntity, "videoItem");
        SVGAImageView sVGAImageView = (SVGAImageView) this.$ref.get();
        if (sVGAImageView != null) {
            SVGAImageView.access$startAnimation(sVGAImageView, sVGAVideoEntity);
        }
    }
}
