package com.one.tomato.mvp.p080ui.showimage;

import android.widget.RelativeLayout;
import com.one.tomato.R$id;
import com.one.tomato.widget.image.MNGestureView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.showimage.ImageShowActivity$initData$1 */
/* compiled from: ImageShowActivity.kt */
public final class ImageShowActivity$initData$1 implements MNGestureView.OnSwipeListener {
    final /* synthetic */ ImageShowActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    ImageShowActivity$initData$1(ImageShowActivity imageShowActivity) {
        this.this$0 = imageShowActivity;
    }

    @Override // com.one.tomato.widget.image.MNGestureView.OnSwipeListener
    public void downSwipe() {
        this.this$0.onBackPressed();
    }

    @Override // com.one.tomato.widget.image.MNGestureView.OnSwipeListener
    public void overSwipe() {
        RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.rl_black_bg);
        Intrinsics.checkExpressionValueIsNotNull(relativeLayout, "rl_black_bg");
        relativeLayout.setAlpha(1.0f);
        RelativeLayout relativeLayout2 = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_text_num);
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
    }

    @Override // com.one.tomato.widget.image.MNGestureView.OnSwipeListener
    public void onSwiping(float f) {
        RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_text_num);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        float f2 = (float) 1;
        float f3 = f2 - (f / ((float) 500));
        if (((double) f3) < 0.3d) {
            f3 = 0.3f;
        }
        if (f3 > f2) {
            f3 = 1.0f;
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.rl_black_bg);
        Intrinsics.checkExpressionValueIsNotNull(relativeLayout2, "rl_black_bg");
        relativeLayout2.setAlpha(f3);
    }
}
