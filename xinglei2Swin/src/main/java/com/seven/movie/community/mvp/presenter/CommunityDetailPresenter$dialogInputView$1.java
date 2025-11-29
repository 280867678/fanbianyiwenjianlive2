package com.seven.movie.community.mvp.presenter;

import com.facebook.common.util.UriUtil;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack.-CC;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityDetailPresenter$dialogInputView$1", "Lcom/seven/movie/commonservice/lvideo/service/OnInputCallBack;", "onCancel", "", "content", "", "onConfirm", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailPresenter$dialogInputView$1 implements OnInputCallBack {
    final /* synthetic */ CommunityDetailPresenter this$0;

    public /* synthetic */ void onAddFile() {
        -CC.$default$onAddFile(this);
    }

    CommunityDetailPresenter$dialogInputView$1(CommunityDetailPresenter communityDetailPresenter) {
        this.this$0 = communityDetailPresenter;
    }

    public void onConfirm(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        CommunityDetailContract$View access$getMRootView$p = ((CommunityDetailContract$View) this.this$0.mRootView);
        if (access$getMRootView$p != null) {
            access$getMRootView$p.clickSendComment(str);
        }
    }

    public void onCancel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        CommunityDetailContract$View access$getMRootView$p = ((CommunityDetailContract$View) this.this$0.mRootView);
        if (access$getMRootView$p != null) {
            access$getMRootView$p.onCancel(str);
        }
    }
}
