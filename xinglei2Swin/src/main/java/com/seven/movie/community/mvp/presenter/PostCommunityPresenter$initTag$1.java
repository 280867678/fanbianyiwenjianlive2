package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;
import com.seven.movie.commonservice.community.bean.TagRep;
import com.seven.movie.community.mvp.contract.PostCommunityContract$View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/presenter/PostCommunityPresenter$initTag$1", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "onError", "", "errorCode", "", "onSuccess", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostCommunityPresenter$initTag$1 implements BizCallback<List<? extends TagRep>> {
    final /* synthetic */ PostCommunityPresenter this$0;

    public /* synthetic */ void onError() {
        -CC.$default$onError(this);
    }

    public /* synthetic */ void onError(String str) {
        -CC.$default$onError(this, str);
    }

    public /* synthetic */ void onProgress() {
        -CC.$default$onProgress(this);
    }

    public /* synthetic */ void onSuccess() {
        -CC.$default$onSuccess(this);
    }

    PostCommunityPresenter$initTag$1(PostCommunityPresenter postCommunityPresenter) {
        this.this$0 = postCommunityPresenter;
    }

    public void onSuccess(@Nullable List<TagRep> list) {
        -CC.$default$onSuccess(this, list);
        ((PostCommunityContract$View) this.this$0.mRootView).hiddenLoading();
        this.this$0.setTags(new ArrayList());
        if (list != null) {
            list = CollectionsKt.toMutableList(list);
            if (list != null) {
                List tags = this.this$0.getTags();
                if (tags != null) {
                    tags.addAll(list);
                }
            }
        }
        list = this.this$0.getTags();
        if (list != null) {
            list = CollectionsKt.toList(list);
            if (list != null) {
                ((PostCommunityContract$View) this.this$0.mRootView).showTag(list, this.this$0.getDefaultSelectedTagIds());
            }
        }
    }

    public void onError(int i) {
        -CC.$default$onError(this, i);
        ((PostCommunityContract$View) this.this$0.mRootView).hiddenLoading();
    }
}
