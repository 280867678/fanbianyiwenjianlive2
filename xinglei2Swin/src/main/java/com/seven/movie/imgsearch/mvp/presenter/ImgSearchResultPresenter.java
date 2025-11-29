package com.seven.movie.imgsearch.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub.SearchComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.imgsearch.mvp.adapter.ImgSearchResultAdapter;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract$Model;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract$View;
import com.seven.movie.imgsearch.mvp.model.entity.Actors;
import com.seven.movie.imgsearch.mvp.model.entity.ImgInfo;
import com.seven.movie.imgsearch.net.RetrofitHelper;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0014J\u000e\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\fH\u0016J\u0012\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\fH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\fH\u0014J\u0006\u0010\u001e\u001a\u00020\fJ\u0010\u0010\u001f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030 H\u0014R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/seven/movie/imgsearch/mvp/presenter/ImgSearchResultPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$Model;", "Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$View;", "Lcom/seven/movie/imgsearch/mvp/model/entity/Actors;", "model", "rootView", "(Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$Model;Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$View;)V", "imgPath", "", "officialUrl", "addListener", "", "convertPageData", "", "Lcom/seven/movie/imgsearch/mvp/model/entity/ImgInfo;", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadData", "requestDataType", "", "loadImgDomain", "loadPageBefore", "", "loadPageEnd", "openActorWebView", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_img_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class ImgSearchResultPresenter extends HLWBasePagePresenter<ImgSearchResultContract$Model, ImgSearchResultContract$View, Actors> {
    private String imgPath;
    private String officialUrl;

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public ImgSearchResultPresenter(@NotNull ImgSearchResultContract$Model imgSearchResultContract$Model, @NotNull ImgSearchResultContract$View imgSearchResultContract$View) {
        Intrinsics.checkNotNullParameter(imgSearchResultContract$Model, "model");
        Intrinsics.checkNotNullParameter(imgSearchResultContract$View, "rootView");
        super(imgSearchResultContract$Model, imgSearchResultContract$View);
        imgSearchResultContract$Model = "";
        this.imgPath = imgSearchResultContract$Model;
        this.officialUrl = imgSearchResultContract$Model;
    }

    protected void initParameter(@Nullable Bundle bundle) {
        String str = "";
        if (bundle != null) {
            bundle = bundle.getString(SearchComponent.ARGS_IMG_PATH, str);
            if (bundle != null) {
                this.imgPath = bundle;
            }
        }
        bundle = str;
        this.imgPath = bundle;
    }

    public void init() {
        super.init();
        addListener();
        loadImgDomain();
    }

    private final void loadImgDomain() {
        ((ImgSearchResultContract$View) this.mRootView).showLoadingView();
        ((ImgSearchResultContract$Model) this.mModel).querySearchImageDomain().compose(composeNoLoading()).subscribe(new ImgSearchResultPresenter$loadImgDomain$1(this));
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new ImgSearchResultAdapter();
    }

    @Nullable
    protected Observable<?> exePageRequest() {
        return RetrofitHelper.getInstance().searchImage(this.imgPath);
    }

    private final void addListener() {
        this.mAdapter.setOnItemChildClickListener(new ImgSearchResultPresenter$addListener$1(this));
    }

    public final void openActorWebView() {
        Object obj;
        CharSequence charSequence = this.officialUrl;
        if (charSequence != null) {
            if (!StringsKt.isBlank(charSequence)) {
                obj = null;
                if (obj != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString(ApiConstant.WEB_URL, this.officialUrl);
                    bundle.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
                    StartActivityUtils.normalWebviewActivity(bundle);
                }
            }
        }
        obj = 1;
        if (obj != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString(ApiConstant.WEB_URL, this.officialUrl);
            bundle2.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
            StartActivityUtils.normalWebviewActivity(bundle2);
        }
    }

    public void loadData(int i) {
        Observable exePageRequest = exePageRequest();
        this.requestDataType = i;
        if (exePageRequest == null) {
            handlerResponse(i, new Actors());
            this.mStatusViewUse.showNoNextPage(4);
            return;
        }
        ObservableTransformer composeNoLoading;
        if (i == 1) {
            composeNoLoading = composeNoLoading();
        } else {
            composeNoLoading = compose(this.mApplication, this.mRootView);
        }
        exePageRequest.compose(composeNoLoading).subscribe(new ImgSearchResultPresenter$loadData$1(this, i));
    }

    @Nullable
    protected List<ImgInfo> convertPageData(@Nullable Actors actors) {
        return actors != null ? actors.getActors() : null;
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(4);
    }
}
