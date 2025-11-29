package com.seven.movie.community.mvp.ui.adapter.item;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.app.service.PostsSessionSingleton;
import com.seven.movie.community.mvp.ui.widget.CommunityItemView;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/item/CommunityItemProvider$doLike$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "(Ljava/lang/Integer;)V", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityItemProvider$doLike$1 implements NetModelCallback<Integer> {
    final /* synthetic */ CommunityItemView $communityItemView;
    final /* synthetic */ boolean $isLike;
    final /* synthetic */ PageResponse $model;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    CommunityItemProvider$doLike$1(PageResponse pageResponse, boolean z, CommunityItemView communityItemView) {
        this.$model = pageResponse;
        this.$isLike = z;
        this.$communityItemView = communityItemView;
    }

    public void onSuccess(@Nullable Integer num) {
        this.$model.setLike(this.$isLike ? Integer.valueOf(0) : Integer.valueOf(1));
        num = this.$model;
        List list = null;
        num = ((Number) (num != null ? num.getCommunityData() : null).get(0)).intValue();
        num = this.$isLike ? num - 1 : num + 1;
        if (num <= null) {
            num = null;
        }
        PageResponse pageResponse = this.$model;
        if (pageResponse != null) {
            list = pageResponse.getCommunityData();
        }
        list.set(0, Integer.valueOf(num));
        PostsSessionSingleton.INSTANCE.putSessionData(this.$model);
        this.$communityItemView.changeLike();
        num = this.$model.isLike();
        if (num != null) {
            if (num.intValue() == null) {
                EventBus.getDefault().post("", Community.LIKE_REMOVE);
            }
        }
    }

    public void onFail(@Nullable String str) {
        ToastUtils.showShort(str);
    }
}
