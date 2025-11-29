package com.seven.movie.imgsearch.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract$View;
import com.seven.movie.imgsearch.mvp.model.entity.ImgSearchDomain;
import com.seven.movie.imgsearch.net.RetrofitHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/imgsearch/mvp/presenter/ImgSearchResultPresenter$loadImgDomain$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "Lcom/seven/movie/imgsearch/mvp/model/entity/ImgSearchDomain;", "onErrorHandlerMsg", "", "msg", "", "onSuccessHandler", "imgSearchDomain", "module_img_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ImgSearchResultPresenter$loadImgDomain$1 extends ResultHandleSubscriber<ImgSearchDomain> {
    final /* synthetic */ ImgSearchResultPresenter this$0;

    ImgSearchResultPresenter$loadImgDomain$1(ImgSearchResultPresenter imgSearchResultPresenter) {
        this.this$0 = imgSearchResultPresenter;
    }

    public void onSuccessHandler(@Nullable ImgSearchDomain imgSearchDomain) {
        RetrofitHelper.getInstance().initParam(imgSearchDomain);
        this.this$0.loadFirstData();
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        super.onErrorHandlerMsg(str);
        ((ImgSearchResultContract$View) this.this$0.mRootView).showErrorView();
    }
}
