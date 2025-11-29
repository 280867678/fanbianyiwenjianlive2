package com.seven.movie.imgsearch.mvp.presenter;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.imgsearch.C4651R;
import com.seven.movie.imgsearch.mvp.adapter.ImgSearchResultAdapter;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract;
import com.seven.movie.imgsearch.mvp.model.entity.Actors;
import com.seven.movie.imgsearch.mvp.model.entity.ImgInfo;
import com.seven.movie.imgsearch.mvp.model.entity.ImgSearchDomain;
import com.seven.movie.imgsearch.mvp.model.entity.RepData;
import com.seven.movie.imgsearch.net.RetrofitHelper;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0014J\u000e\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\fH\u0016J\u0012\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\fH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\fH\u0014J\u0006\u0010\u001e\u001a\u00020\fJ\u0010\u0010\u001f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030 H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/presenter/ImgSearchResultPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$Model;", "Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$View;", "Lcom/seven/movie/imgsearch/mvp/model/entity/Actors;", "model", "rootView", "(Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$Model;Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$View;)V", "imgPath", "", "officialUrl", "addListener", "", "convertPageData", "", "Lcom/seven/movie/imgsearch/mvp/model/entity/ImgInfo;", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadData", "requestDataType", "", "loadImgDomain", "loadPageBefore", "", "loadPageEnd", "openActorWebView", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class ImgSearchResultPresenter extends HLWBasePagePresenter<ImgSearchResultContract.Model, ImgSearchResultContract.View, Actors> {
    private String imgPath = "";
    private String officialUrl = "";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    public static final /* synthetic */ ImgSearchResultContract.View access$getMRootView$p(ImgSearchResultPresenter imgSearchResultPresenter) {
        return (ImgSearchResultContract.View) imgSearchResultPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ImgSearchResultPresenter(@NotNull ImgSearchResultContract.Model model, @NotNull ImgSearchResultContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@Nullable Bundle bundle) {
        String str;
        if (bundle == null || (str = bundle.getString(RouterHub.SearchComponent.ARGS_IMG_PATH, "")) == null) {
            str = "";
        }
        this.imgPath = str;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init() {
        super.init();
        addListener();
        loadImgDomain();
    }

    private final void loadImgDomain() {
        ((ImgSearchResultContract.View) this.mRootView).showLoadingView();
        ((ImgSearchResultContract.Model) this.mModel).querySearchImageDomain().compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<ImgSearchDomain>() { // from class: com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter$loadImgDomain$1
            public void onSuccessHandler(@Nullable ImgSearchDomain imgSearchDomain) {
                RetrofitHelper.getInstance().initParam(imgSearchDomain);
                ImgSearchResultPresenter.this.loadFirstData();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.onErrorHandlerMsg(msg);
                ImgSearchResultPresenter.access$getMRootView$p(ImgSearchResultPresenter.this).showErrorView();
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new ImgSearchResultAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        return RetrofitHelper.getInstance().searchImage(this.imgPath);
    }

    private final void addListener() {
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter$addListener$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                Intrinsics.checkNotNullExpressionValue(view, "view");
                if (view.getId() == C4651R.C4656id.rfl_img_search_show_info) {
                    ImgSearchResultPresenter.this.openActorWebView();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void openActorWebView() {
        boolean z;
        boolean isBlank;
        String str = this.officialUrl;
        if (str != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(str);
            if (!isBlank) {
                z = false;
                if (z) {
                    Bundle bundle = new Bundle();
                    bundle.putString(ApiConstant.WEB_URL, this.officialUrl);
                    bundle.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
                    StartActivityUtils.normalWebviewActivity(bundle);
                    return;
                }
                return;
            }
        }
        z = true;
        if (z) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadData(final int i) {
        ObservableTransformer observableTransformer;
        Observable<?> exePageRequest = exePageRequest();
        this.requestDataType = i;
        if (exePageRequest == null) {
            handlerResponse(i, new Actors());
            this.mStatusViewUse.showNoNextPage(4);
            return;
        }
        if (i == 1) {
            observableTransformer = composeNoLoading();
        } else {
            observableTransformer = compose(this.mApplication, this.mRootView);
        }
        exePageRequest.compose(observableTransformer).subscribe(new Observer<Object>() { // from class: com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter$loadData$1
            @Override // io.reactivex.Observer
            public void onSubscribe(@NotNull Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public void onNext(@NotNull Object t) {
                String str;
                Intrinsics.checkNotNullParameter(t, "t");
                RepData repData = (RepData) t;
                ImgSearchResultPresenter imgSearchResultPresenter = ImgSearchResultPresenter.this;
                Actors data = repData.getData();
                if (data == null || (str = data.getOfficial_url()) == null) {
                    str = "";
                }
                imgSearchResultPresenter.officialUrl = str;
                if (!repData.isSuccess()) {
                    ImgSearchResultPresenter.access$getMRootView$p(ImgSearchResultPresenter.this).showEmptyView();
                    return;
                }
                ImgSearchResultPresenter.this.handlerResponse(i, repData.getData());
                ImgSearchResultPresenter.this.showDelayEnd();
            }

            @Override // io.reactivex.Observer
            public void onError(@NotNull Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Log.i("III", "onError");
                e.printStackTrace();
                ImgSearchResultPresenter.this.showErrorView(i);
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                Log.i("III", "onComplete");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public List<ImgInfo> convertPageData(@Nullable Actors actors) {
        if (actors != null) {
            return actors.getActors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(4);
    }
}
