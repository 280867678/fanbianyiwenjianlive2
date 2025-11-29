package com.seven.movie.community.mvp.ui.adapter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.mvp.ui.widget.CommunityApplyMovieItemView;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieItemAdapter$doLike$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "(Ljava/lang/Integer;)V", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieItemAdapter$doLike$1 implements NetModelCallback<Integer> {
    final /* synthetic */ ApplyMoviePage $applyMoviePage;
    final /* synthetic */ CommunityApplyMovieItemView $communityItemView;
    final /* synthetic */ boolean $isLike;
    final /* synthetic */ PageResponse $model;
    final /* synthetic */ int $position;
    final /* synthetic */ CommunityApplyMovieItemAdapter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    CommunityApplyMovieItemAdapter$doLike$1(CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter, PageResponse pageResponse, boolean z, ApplyMoviePage applyMoviePage, CommunityApplyMovieItemView communityApplyMovieItemView, int i) {
        this.this$0 = communityApplyMovieItemAdapter;
        this.$model = pageResponse;
        this.$isLike = z;
        this.$applyMoviePage = applyMoviePage;
        this.$communityItemView = communityApplyMovieItemView;
        this.$position = i;
    }

    public void onSuccess(@Nullable Integer num) {
        boolean z = true;
        this.$model.setLike(this.$isLike ? Integer.valueOf(0) : Integer.valueOf(1));
        num = ((Number) this.$applyMoviePage.getCommunityData().get(0)).intValue();
        num = this.$isLike ? num - 1 : num + 1;
        if (num <= null) {
            num = null;
        }
        this.$applyMoviePage.getCommunityData().set(0, Integer.valueOf(num));
        this.$communityItemView.setLikeNum(((Number) this.$applyMoviePage.getCommunityData().get(0)).intValue());
        ((ApplyMoviePage) this.this$0.getData().get(this.$position)).setCommunityData(this.$applyMoviePage.getCommunityData());
        ((ApplyMoviePage) this.this$0.getData().get(this.$position)).setLike(this.$model.isLike());
        num = this.$communityItemView;
        Integer isLike = this.$model.isLike();
        if (isLike != null) {
            if (isLike.intValue() == 1) {
                num.setLike(z);
            }
        }
        z = false;
        num.setLike(z);
    }
}
