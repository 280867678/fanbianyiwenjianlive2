package com.seven.movie.im.mvp.ui.adapter;

import android.widget.ImageView;
import com.seven.movie.commonservice.im.service.ImageSelectCallBack;
import com.seven.movie.im.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter$convert$1$1", "Lcom/seven/movie/commonservice/im/service/ImageSelectCallBack;", "getCurrentImageView", "Landroid/widget/ImageView;", "position", "", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class WorkOrderHeaderAdapter$convert$1$1 implements ImageSelectCallBack {
    final /* synthetic */ WorkOrderHeaderAdapter$convert$1 this$0;

    WorkOrderHeaderAdapter$convert$1$1(WorkOrderHeaderAdapter$convert$1 workOrderHeaderAdapter$convert$1) {
        this.this$0 = workOrderHeaderAdapter$convert$1;
    }

    @NotNull
    public ImageView getCurrentImageView(int i) {
        i = this.this$0.this$0.getViewByPosition(i, R.id.iv_img);
        if (i != 0) {
            return (ImageView) i;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
    }
}
