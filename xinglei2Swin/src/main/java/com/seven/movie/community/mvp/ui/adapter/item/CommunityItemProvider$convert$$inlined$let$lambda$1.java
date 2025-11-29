package com.seven.movie.community.mvp.ui.adapter.item;

import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.community.mvp.ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemClickListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f¸\u0006\r"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/item/CommunityItemProvider$convert$1$1$1", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;", "onAllMovie", "", "onCommentClick", "onDetailClick", "onFellowClick", "onLikeClick", "onMessageClick", "onMoneyClick", "onPlayerDetail", "onShareClick", "module_community_hlwRelease", "com/seven/movie/community/mvp/ui/adapter/item/CommunityItemProvider$$special$$inlined$let$lambda$1"}, k = 1, mv = {1, 4, 0})
public final class CommunityItemProvider$convert$$inlined$let$lambda$1 implements CommunityItemClickListener {
    final /* synthetic */ HLWBaseViewHolder $holder$inlined;
    final /* synthetic */ CommunityItemView $it;
    final /* synthetic */ PageResponse $model$inlined;
    final /* synthetic */ int $position$inlined;
    final /* synthetic */ CommunityItemProvider this$0;

    public void onAllMovie() {
    }

    public void onCommentClick() {
    }

    CommunityItemProvider$convert$$inlined$let$lambda$1(CommunityItemView communityItemView, PageResponse pageResponse, CommunityItemProvider communityItemProvider, HLWBaseViewHolder hLWBaseViewHolder, int i) {
        this.$it = communityItemView;
        this.$model$inlined = pageResponse;
        this.this$0 = communityItemProvider;
        this.$holder$inlined = hLWBaseViewHolder;
        this.$position$inlined = i;
    }

    public void onDetailClick() {
        StartActivityUtils.startCommunityDetail(this.$model$inlined.getId(), this.$model$inlined, this.this$0.pageId, this.$position$inlined);
    }

    public void onFellowClick() {
        CommunityItemProvider communityItemProvider = this.this$0;
        UserInfo userVo = this.$model$inlined.getUserVo();
        communityItemProvider.doFellow(userVo != null ? userVo.checkFellow() : false, this.$model$inlined, this.$it);
    }

    public void onMessageClick() {
        UserInfo userVo = this.$model$inlined.getUserVo();
        if (userVo != null) {
            Number upUid = userVo.getUpUid();
            if (upUid != null) {
                StartActivityUtils.startChatSession(upUid.intValue());
            }
        }
    }

    public void onLikeClick() {
        this.this$0.doLike(this.$model$inlined, this.$it);
    }

    public void onShareClick() {
        this.this$0.doShare(this.$model$inlined, this.$it);
    }

    public void onMoneyClick() {
        PageResponse pageResponse = this.$model$inlined;
        if (pageResponse != null) {
            UserInfo userVo = pageResponse.getUserVo();
            if (userVo != null) {
                Number upUid = userVo.getUpUid();
                if (upUid != null) {
                    this.this$0.showRewardView(this.$model$inlined.getId(), upUid.intValue(), this.$it);
                }
            }
        }
    }

    public void onPlayerDetail() {
        Integer vodId;
        if (this.$model$inlined.getPostsMsgType() == 3) {
            vodId = this.$model$inlined.getVodId();
            StartActivityUtils.playerActivity(vodId != null ? vodId.intValue() : 0, false, 0, 10);
        } else if (this.$model$inlined.getPostsMsgType() == 4) {
            vodId = this.$model$inlined.getVodId();
            StartActivityUtils.openLVideoPlayerActivity(vodId != null ? vodId.intValue() : 0, 0);
        }
    }
}
