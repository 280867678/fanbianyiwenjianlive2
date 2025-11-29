package com.seven.movie.community.mvp.presenter;

import android.text.TextUtils;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.community.mvp.contract.PostCommunityContract$View;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/community/mvp/presenter/PostCommunityPresenter$sendApplyMovie$2", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "onError", "", "errorCode", "", "onSuccess", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostCommunityPresenter$sendApplyMovie$2 implements BizCallback<Object> {
    final /* synthetic */ ObjectRef $postContent;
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

    PostCommunityPresenter$sendApplyMovie$2(PostCommunityPresenter postCommunityPresenter, ObjectRef objectRef) {
        this.this$0 = postCommunityPresenter;
        this.$postContent = objectRef;
    }

    public void onSuccess(@Nullable Object obj) {
        -CC.$default$onSuccess(this, obj);
        if (TextUtils.isEmpty(((PostContent) this.$postContent.element).getVodPath()) == null) {
            this.this$0.setVideoInfo((PostContent) this.$postContent.element, false);
            return;
        }
        ((PostCommunityContract$View) this.this$0.mRootView).hiddenLoading();
        ((PostCommunityContract$View) this.this$0.mRootView).showSendPost((PostContent) this.$postContent.element, false);
    }

    public void onError(int i) {
        -CC.$default$onError(this, i);
        ((PostCommunityContract$View) this.this$0.mRootView).hiddenLoading();
    }
}
