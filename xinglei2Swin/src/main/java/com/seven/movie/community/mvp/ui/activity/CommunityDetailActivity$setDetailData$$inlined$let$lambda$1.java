package com.seven.movie.community.mvp.ui.activity;

import android.widget.TextView;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.presenter.CommunityDetailPresenter;
import com.seven.movie.community.mvp.ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityDetailActivity$setDetailData$2$1", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;", "onAllMovie", "", "onCommentClick", "onDetailClick", "onFellowClick", "onLikeClick", "onMessageClick", "onMoneyClick", "onPlayerDetail", "onShareClick", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailActivity$setDetailData$$inlined$let$lambda$1 implements CommunityItemClickListener {
    final /* synthetic */ CommunityItemView $it;
    final /* synthetic */ PageResponse $pageResponse$inlined;
    final /* synthetic */ CommunityDetailActivity this$0;

    public void onAllMovie() {
    }

    public void onDetailClick() {
    }

    CommunityDetailActivity$setDetailData$$inlined$let$lambda$1(CommunityItemView communityItemView, CommunityDetailActivity communityDetailActivity, PageResponse pageResponse) {
        this.$it = communityItemView;
        this.this$0 = communityDetailActivity;
        this.$pageResponse$inlined = pageResponse;
    }

    public void onFellowClick() {
        CommunityDetailPresenter access$getMPresenter$p = ((CommunityDetailPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p != null) {
            UserInfo userVo = this.$pageResponse$inlined.getUserVo();
            access$getMPresenter$p.doFellow(userVo != null ? userVo.checkFellow() : false, this.$pageResponse$inlined, this.$it);
        }
    }

    public void onMessageClick() {
        UserInfo userVo = this.$pageResponse$inlined.getUserVo();
        if (userVo != null) {
            Number upUid = userVo.getUpUid();
            if (upUid != null) {
                StartActivityUtils.startChatSession(upUid.intValue());
            }
        }
    }

    public void onLikeClick() {
        CommunityDetailPresenter access$getMPresenter$p = ((CommunityDetailPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.doLike(this.$pageResponse$inlined, this.$it);
        }
    }

    public void onCommentClick() {
        this.this$0.addCommentType = 1;
        CommunityDetailPresenter access$getMPresenter$p = ((CommunityDetailPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p != null) {
            String string = this.this$0.getString(R.string.comment_guide_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.comment_guide_tip)");
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_comment_reply_input);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_comment_reply_input");
            access$getMPresenter$p.dialogInputView(string, textView.getText().toString());
        }
    }

    public void onShareClick() {
        CommunityDetailPresenter access$getMPresenter$p = ((CommunityDetailPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.doShare(this.$pageResponse$inlined, this.$it);
        }
    }

    public void onMoneyClick() {
        UserInfo userVo = this.$pageResponse$inlined.getUserVo();
        if (userVo != null) {
            Number upUid = userVo.getUpUid();
            if (upUid != null) {
                int intValue = upUid.intValue();
                CommunityDetailPresenter access$getMPresenter$p = ((CommunityDetailPresenter) this.this$0.mPresenter);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.showRewardView(this.$pageResponse$inlined.getId(), intValue, this.$it);
                }
            }
        }
    }

    public void onPlayerDetail() {
        Integer vodId;
        if (this.$pageResponse$inlined.getPostsMsgType() == 3) {
            vodId = this.$pageResponse$inlined.getVodId();
            StartActivityUtils.playerActivity(vodId != null ? vodId.intValue() : 0, false, 0, 10);
        } else if (this.$pageResponse$inlined.getPostsMsgType() == 4) {
            vodId = this.$pageResponse$inlined.getVodId();
            StartActivityUtils.openLVideoPlayerActivity(vodId != null ? vodId.intValue() : 0, 0);
        }
    }
}
