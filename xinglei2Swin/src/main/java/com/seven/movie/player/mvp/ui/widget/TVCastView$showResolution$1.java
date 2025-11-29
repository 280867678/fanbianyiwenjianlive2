package com.seven.movie.player.mvp.ui.widget;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.widget.ClarityChoiceView.ClarityChoiceViewCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "position", "", "onChoiceClarity"}, k = 3, mv = {1, 4, 0})
final class TVCastView$showResolution$1 implements ClarityChoiceViewCallback {
    final /* synthetic */ int $resolutionPosition;
    final /* synthetic */ TVCastView this$0;

    TVCastView$showResolution$1(TVCastView tVCastView, int i) {
        this.this$0 = tVCastView;
        this.$resolutionPosition = i;
    }

    public final void onChoiceClarity(int i) {
        List resourceList = this.this$0.getResourceList();
        i = resourceList != null ? (ResourceEntity) resourceList.get(i) : 0;
        if (!(i == 0 || i.getUrl() == null)) {
            if (!Intrinsics.areEqual(i.getUrl(), (Object) "")) {
                if (i.getResolution() != this.$resolutionPosition) {
                    TVCastView$ITVCastListener tvCastListener = this.this$0.getTvCastListener();
                    if (tvCastListener != null) {
                        tvCastListener.playFormResolution(i);
                    }
                }
                ((PlayerDialogFrameLayout) this.this$0._$_findCachedViewById(R.id.player_dialog_container)).dismissView();
                return;
            }
        }
        ToastUtils.showShort("很抱歉，影片无此清晰度");
    }
}
