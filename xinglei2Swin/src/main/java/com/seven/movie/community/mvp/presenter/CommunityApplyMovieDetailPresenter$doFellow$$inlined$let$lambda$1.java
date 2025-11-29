package com.seven.movie.community.mvp.presenter;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.community.mvp.ui.widget.CommunityItemView;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityApplyMovieDetailPresenter$doFellow$1$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/svideo/bean/ShortAuthorRep;", "onFail", "", "code", "", "onSuccess", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailPresenter$doFellow$$inlined$let$lambda$1 implements NetModelCallback<ShortAuthorRep> {
    final /* synthetic */ CommunityItemView $communityItemView$inlined;
    final /* synthetic */ boolean $isFellow$inlined;
    final /* synthetic */ UserInfo $userVo;
    final /* synthetic */ CommunityApplyMovieDetailPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    CommunityApplyMovieDetailPresenter$doFellow$$inlined$let$lambda$1(UserInfo userInfo, CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter, boolean z, CommunityItemView communityItemView) {
        this.$userVo = userInfo;
        this.this$0 = communityApplyMovieDetailPresenter;
        this.$isFellow$inlined = z;
        this.$communityItemView$inlined = communityItemView;
    }

    public void onSuccess(@Nullable ShortAuthorRep shortAuthorRep) {
        shortAuthorRep = this.$isFellow$inlined != null ? "已取消关注" : "关注成功";
        this.$userVo.setRelation(Integer.valueOf(this.$isFellow$inlined ? 0 : 1));
        ToastUtils.showShort(shortAuthorRep);
        this.$communityItemView$inlined.changeFellow();
        shortAuthorRep = this.this$0.getMApplyMoviePage();
        if (shortAuthorRep != null) {
            shortAuthorRep.setUserVo(this.$userVo);
        }
        shortAuthorRep = this.this$0;
        shortAuthorRep.refreshPageData(shortAuthorRep.getMApplyMoviePage());
    }

    public void onFail(@Nullable String str) {
        if (str == null) {
            str = "关注失败";
        }
        ToastUtils.showShort(str);
    }
}
