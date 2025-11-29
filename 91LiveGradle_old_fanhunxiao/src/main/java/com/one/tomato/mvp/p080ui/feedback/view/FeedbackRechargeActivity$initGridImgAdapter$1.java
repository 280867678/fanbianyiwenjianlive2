package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.R$id;
import com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter;
import com.shizhefei.view.largeimage.LargeImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$initGridImgAdapter$1 */
/* compiled from: FeedbackRechargeActivity.kt */
final class FeedbackRechargeActivity$initGridImgAdapter$1 implements SelectGridImageAdapter.OnItemClickListener {
    final /* synthetic */ FeedbackRechargeActivity this$0;

    FeedbackRechargeActivity$initGridImgAdapter$1(FeedbackRechargeActivity feedbackRechargeActivity) {
        this.this$0 = feedbackRechargeActivity;
    }

    @Override // com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter.OnItemClickListener
    public final void onItemClick(int i, View view) {
        if (FeedbackRechargeActivity.access$getSelectList$p(this.this$0).size() > 0 && PictureMimeType.pictureToVideo(((LocalMedia) FeedbackRechargeActivity.access$getSelectList$p(this.this$0).get(i)).getPictureType()) == 1) {
            if (i == 0) {
                LargeImageView largeImageView = (LargeImageView) this.this$0._$_findCachedViewById(R$id.iv_demo_full_screen);
                Intrinsics.checkExpressionValueIsNotNull(largeImageView, "iv_demo_full_screen");
                largeImageView.setVisibility(0);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(FeedbackRechargeActivity.access$getSelectList$p(this.this$0));
            arrayList.remove(FeedbackRechargeActivity.access$getDemo$p(this.this$0));
            PictureSelector.create(this.this$0).themeStyle(2131821180).openExternalPreview(i - 1, arrayList);
        }
    }
}
