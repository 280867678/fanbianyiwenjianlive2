package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.VideoDataService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00042\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u000e\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001bH\u0014J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0012\u0010 \u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010!H\u0014R\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/UpLongVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UpLongVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/UpLongVideoContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/PUpVideoPage;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/UpLongVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/UpLongVideoContract$View;)V", "LIKE", "", "getLIKE", "()I", "LONG_VIDEO", "getLONG_VIDEO", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mContentModelService", "Lcom/seven/movie/commonservice/content/service/ContentModelService;", "mVideoDataService", "Lcom/seven/movie/commonservice/lvideo/service/VideoDataService;", "type", "upId", "convertPageData", "", "l", "exePageRequest", "Lio/reactivex/Observable;", "initParameter", "", "dataBundle", "Landroid/os/Bundle;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class UpLongVideoPresenter extends HLWBasePagePresenter<UpLongVideoContract.Model, UpLongVideoContract.View, List<? extends PUpVideoPage>> {
    private LVideoModelService lVideoModelService;
    private ContentModelService mContentModelService;
    private VideoDataService mVideoDataService;
    private int type;
    private int upId;
    private final int LONG_VIDEO = 1;
    private final int LIKE = 2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public UpLongVideoPresenter(@NotNull UpLongVideoContract.Model model, @NotNull UpLongVideoContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public final int getLONG_VIDEO() {
        return this.LONG_VIDEO;
    }

    public final int getLIKE() {
        return this.LIKE;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@Nullable Bundle bundle) {
        super.initParameter(bundle);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.lVideoModelService = (LVideoModelService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…omponent.CONTENT_SERVICE)");
        this.mContentModelService = (ContentModelService) convertServiceForUri2;
        Object convertServiceForUri3 = ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_DATA_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri3, "ARouterUtils.convertServ…nent.LVIDEO_DATA_SERVICE)");
        this.mVideoDataService = (VideoDataService) convertServiceForUri3;
        Integer num = null;
        Integer valueOf = bundle != null ? Integer.valueOf(bundle.getInt("type")) : null;
        Intrinsics.checkNotNull(valueOf);
        this.type = valueOf.intValue();
        if (bundle != null) {
            num = Integer.valueOf(bundle.getInt(ApiConstant.DATA));
        }
        Intrinsics.checkNotNull(num);
        this.upId = num.intValue();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        return new BaseLongVideoAdapter(true, ((UpLongVideoContract.View) mRootView).getHActivity(), true, 2);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(this.upId));
        if (this.type == this.LIKE) {
            ContentModelService contentModelService = this.mContentModelService;
            if (contentModelService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContentModelService");
            }
            return contentModelService.queryLongCollects(this.mPageEngine.getmPage());
        }
        LVideoModelService lVideoModelService = this.lVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lVideoModelService");
        }
        return lVideoModelService.userReleaseWorks(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public List<Object> convertPageData(@Nullable List<? extends PUpVideoPage> list) {
        VideoDataService videoDataService = this.mVideoDataService;
        if (videoDataService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoDataService");
        }
        List<VideoDataBean> upVideoPage = videoDataService.getUpVideoPage(list);
        Intrinsics.checkNotNullExpressionValue(upVideoPage, "mVideoDataService.getUpVideoPage(l)");
        return upVideoPage;
    }
}
