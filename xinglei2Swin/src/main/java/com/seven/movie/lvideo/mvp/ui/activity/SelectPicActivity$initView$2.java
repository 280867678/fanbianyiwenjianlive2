package com.seven.movie.lvideo.mvp.ui.activity;

import android.content.Intent;
import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class SelectPicActivity$initView$2 implements OnClickListener {
    final /* synthetic */ SelectPicActivity this$0;

    SelectPicActivity$initView$2(SelectPicActivity selectPicActivity) {
        this.this$0 = selectPicActivity;
    }

    public final void onClick(View view) {
        view = SelectPicActivity.access$getSelectPicService$p(this.this$0);
        if (view != null) {
            Object obj = this.this$0.getAdapter().getData().get(SelectPicActivity.access$getPosition$p(this.this$0));
            Intrinsics.checkNotNullExpressionValue(obj, "adapter.data[position]");
            view = view.changeVideoCover(((UploadVideoInfo) obj).getBitmap());
        } else {
            view = null;
        }
        Intent intent = new Intent();
        intent.putExtra("position", SelectPicActivity.access$getPosition$p(this.this$0));
        intent.putExtra(ApiConstant.IAMGE_PATH, view);
        this.this$0.setResult(-1, intent);
        this.this$0.killMyself();
    }
}
