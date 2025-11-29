package com.seven.movie.community.mvp.ui.activity;

import android.widget.TextView;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import com.seven.movie.community.mvp.ui.widget.CommunityApplyMovieItemView;
import com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMovieView$OnApplyMovieViewListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityApplyMovieDetailActivity$initWidget$2", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieView$OnApplyMovieViewListener;", "showCommentInfo", "", "count", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailActivity$initWidget$2 implements VideoApplyMovieView$OnApplyMovieViewListener {
    final /* synthetic */ CommunityApplyMovieDetailActivity this$0;

    CommunityApplyMovieDetailActivity$initWidget$2(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity) {
        this.this$0 = communityApplyMovieDetailActivity;
    }

    public void showCommentInfo(int i) {
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_detail_comment);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_detail_comment");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("所有推片（");
        stringBuilder.append(i);
        stringBuilder.append(')');
        textView.setText(stringBuilder.toString());
        CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.refreshApplyMovieNum(i);
        }
        ((CommunityApplyMovieItemView) this.this$0._$_findCachedViewById(R.id.civ_community_item)).setApplyMovieNum(i);
    }
}
