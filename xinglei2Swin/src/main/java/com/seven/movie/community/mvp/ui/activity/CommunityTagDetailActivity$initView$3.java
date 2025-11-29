package com.seven.movie.community.mvp.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class CommunityTagDetailActivity$initView$3 implements OnClickListener {
    final /* synthetic */ CommunityTagDetailActivity this$0;

    CommunityTagDetailActivity$initView$3(CommunityTagDetailActivity communityTagDetailActivity) {
        this.this$0 = communityTagDetailActivity;
    }

    public final void onClick(View view) {
        view = this.this$0;
        CommunityTagDetailPresenter access$getMPresenter$p = CommunityTagDetailActivity.access$getMPresenter$p(view);
        StartActivityUtils.communitySendPost(view, access$getMPresenter$p != null ? access$getMPresenter$p.getTagList() : null);
    }
}
