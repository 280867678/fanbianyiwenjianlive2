package com.seven.movie.community.mvp.ui.widget.applymoive;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.delayclick.AntiShake;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "onItemChildClick"}, k = 3, mv = {1, 4, 0})
final class VideoApplyMoviePresenter$addClickListener$1 implements BaseQuickAdapter$OnItemChildClickListener {
    final /* synthetic */ VideoApplyMoviePresenter this$0;

    VideoApplyMoviePresenter$addClickListener$1(VideoApplyMoviePresenter videoApplyMoviePresenter) {
        this.this$0 = videoApplyMoviePresenter;
    }

    public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullExpressionValue(view, "view");
        baseQuickAdapter = view.getId();
        view = this.this$0.getCommunityApplyMovieAdapter();
        if (view != null) {
            view = view.getData();
            if (view != null) {
                view = (CommentQueryPagep) view.get(i);
                if (AntiShake.check(Integer.valueOf(baseQuickAdapter))) {
                    if (baseQuickAdapter == R.id.ll_item_is_like) {
                        this.this$0.commentLike(view, i, 0);
                    } else if (baseQuickAdapter == R.id.ll_item_del) {
                        this.this$0.commentRemove(view, i, 1);
                    }
                }
            }
        }
        view = null;
        if (AntiShake.check(Integer.valueOf(baseQuickAdapter))) {
            if (baseQuickAdapter == R.id.ll_item_is_like) {
                this.this$0.commentLike(view, i, 0);
            } else if (baseQuickAdapter == R.id.ll_item_del) {
                this.this$0.commentRemove(view, i, 1);
            }
        }
    }
}
