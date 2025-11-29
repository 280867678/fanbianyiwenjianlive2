package com.seven.movie.community.mvp.presenter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import com.seven.movie.community.R;
import java.util.List;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "p0", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "onItemChildClick"}, k = 3, mv = {1, 4, 0})
final class FushMoviePresenter$providerAdapter$1 implements BaseQuickAdapter$OnItemChildClickListener {
    final /* synthetic */ FushMoviePresenter this$0;

    FushMoviePresenter$providerAdapter$1(FushMoviePresenter fushMoviePresenter) {
        this.this$0 = fushMoviePresenter;
    }

    public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        baseQuickAdapter = null;
        view = view != null ? Integer.valueOf(view.getId()) : null;
        BaseQuickAdapter access$getCommunityApplyMovieAdapter$p = this.this$0.communityApplyMovieAdapter;
        if (access$getCommunityApplyMovieAdapter$p != null) {
            List data = access$getCommunityApplyMovieAdapter$p.getData();
            if (data != null) {
                baseQuickAdapter = (CommentQueryPagep) data.get(i);
            }
        }
        int i2 = R.id.ll_item_del;
        if (view != null) {
            if (view.intValue() == i2) {
                this.this$0.commentRemove(baseQuickAdapter, i, 1);
                return;
            }
        }
        i = R.id.tv_best;
        if (view != null) {
            if (view.intValue() == i) {
                this.this$0.showDialog(baseQuickAdapter);
            }
        }
    }
}
