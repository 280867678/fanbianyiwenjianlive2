package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.VideoDataService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract$View;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00042\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u000e\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001bH\u0014J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0012\u0010 \u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010!H\u0014R\u0014\u0010\t\u001a\u00020\nXD¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\nXD¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/UpLongVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UpLongVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/UpLongVideoContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/PUpVideoPage;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/UpLongVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/UpLongVideoContract$View;)V", "LIKE", "", "getLIKE", "()I", "LONG_VIDEO", "getLONG_VIDEO", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mContentModelService", "Lcom/seven/movie/commonservice/content/service/ContentModelService;", "mVideoDataService", "Lcom/seven/movie/commonservice/lvideo/service/VideoDataService;", "type", "upId", "convertPageData", "", "l", "exePageRequest", "Lio/reactivex/Observable;", "initParameter", "", "dataBundle", "Landroid/os/Bundle;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class UpLongVideoPresenter extends HLWBasePagePresenter<UpLongVideoContract$Model, UpLongVideoContract$View, List<? extends PUpVideoPage>> {
    private final int LIKE = 2;
    private final int LONG_VIDEO = 1;
    private LVideoModelService lVideoModelService;
    private ContentModelService mContentModelService;
    private VideoDataService mVideoDataService;
    private int type;
    private int upId;

    @Inject
    public UpLongVideoPresenter(@NotNull UpLongVideoContract$Model upLongVideoContract$Model, @NotNull UpLongVideoContract$View upLongVideoContract$View) {
        Intrinsics.checkNotNullParameter(upLongVideoContract$Model, "model");
        Intrinsics.checkNotNullParameter(upLongVideoContract$View, "rootView");
        super(upLongVideoContract$Model, upLongVideoContract$View);
    }

    public final int getLONG_VIDEO() {
        return this.LONG_VIDEO;
    }

    public final int getLIKE() {
        return this.LIKE;
    }

    protected void initParameter(@Nullable Bundle bundle) {
        super.initParameter(bundle);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.lVideoModelService = (LVideoModelService) convertServiceForUri;
        convertServiceForUri = ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…omponent.CONTENT_SERVICE)");
        this.mContentModelService = (ContentModelService) convertServiceForUri;
        convertServiceForUri = ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_DATA_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…nent.LVIDEO_DATA_SERVICE)");
        this.mVideoDataService = (VideoDataService) convertServiceForUri;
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

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        return new BaseLongVideoAdapter(true, ((UpLongVideoContract$View) iView).getHActivity(), true, 2);
    }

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

    @NotNull
    protected List<Object> convertPageData(@Nullable List<? extends PUpVideoPage> list) {
        VideoDataService videoDataService = this.mVideoDataService;
        if (videoDataService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoDataService");
        }
        list = videoDataService.getUpVideoPage(list);
        Intrinsics.checkNotNullExpressionValue(list, "mVideoDataService.getUpVideoPage(l)");
        return list;
    }
}
