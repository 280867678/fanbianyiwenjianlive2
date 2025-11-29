package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.data.VideoPicManager;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "<anonymous parameter 1>", "Landroid/view/View;", "i", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class SelectPicActivity$initRecyclerView$1 implements BaseQuickAdapter$OnItemClickListener {
    final /* synthetic */ SelectPicActivity this$0;

    SelectPicActivity$initRecyclerView$1(SelectPicActivity selectPicActivity) {
        this.this$0 = selectPicActivity;
    }

    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        this.this$0.position = i;
        VideoPicManager.getInstance().setSelectData(this.this$0.getAdapter().getData(), i);
        this.this$0.getAdapter().notifyDataSetChanged();
        ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R.id.imgSelect);
        view = this.this$0.getAdapter().getData().get(i);
        Intrinsics.checkNotNullExpressionValue(view, "adapter.data[i]");
        imageView.setImageBitmap(((UploadVideoInfo) view).getBitmap());
    }
}
