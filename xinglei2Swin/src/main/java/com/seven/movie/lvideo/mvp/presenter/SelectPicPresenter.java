package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.mvp.contract.SelectPicContract$Model;
import com.seven.movie.lvideo.mvp.contract.SelectPicContract$View;
import com.seven.movie.lvideo.mvp.model.data.VideoPicManager;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/SelectPicPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/SelectPicContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/SelectPicContract$View;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/SelectPicContract$Model;Lcom/seven/movie/lvideo/mvp/contract/SelectPicContract$View;)V", "position", "", "getPosition", "()Ljava/lang/Integer;", "setPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "url", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "init", "", "dataIntent", "Landroid/content/Intent;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SelectPicPresenter extends HLWBasePresenter<SelectPicContract$Model, SelectPicContract$View> {
    @Nullable
    private Integer position = Integer.valueOf(null);
    @Nullable
    private String url;

    @Inject
    public SelectPicPresenter(@NotNull SelectPicContract$Model selectPicContract$Model, @NotNull SelectPicContract$View selectPicContract$View) {
        Intrinsics.checkNotNullParameter(selectPicContract$Model, "model");
        Intrinsics.checkNotNullParameter(selectPicContract$View, "rootView");
        super(selectPicContract$Model, selectPicContract$View);
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @Nullable
    public final Integer getPosition() {
        return this.position;
    }

    public final void setPosition(@Nullable Integer num) {
        this.position = num;
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        Integer num = null;
        this.url = intent != null ? intent.getStringExtra(ApiConstant.DATA) : null;
        if (intent != null) {
            num = Integer.valueOf(intent.getIntExtra("position", 0));
        }
        this.position = num;
        SelectPicContract$View selectPicContract$View = (SelectPicContract$View) this.mRootView;
        VideoPicManager instance = VideoPicManager.getInstance();
        String str = this.url;
        Integer num2 = this.position;
        Intrinsics.checkNotNull(num2);
        List videoDataInfo = instance.getVideoDataInfo(str, num2.intValue());
        Intrinsics.checkNotNullExpressionValue(videoDataInfo, "VideoPicManager.getInsta…oDataInfo(url,position!!)");
        selectPicContract$View.setData(videoDataInfo);
        selectPicContract$View = (SelectPicContract$View) this.mRootView;
        instance = VideoPicManager.getInstance();
        Integer num3 = this.position;
        Intrinsics.checkNotNull(num3);
        UploadVideoInfo uploadVideoInfo = instance.getUploadVideoInfo(num3.intValue());
        Intrinsics.checkNotNullExpressionValue(uploadVideoInfo, "VideoPicManager.getInsta…loadVideoInfo(position!!)");
        selectPicContract$View.setImageViewWidthHeight(uploadVideoInfo);
        selectPicContract$View = (SelectPicContract$View) this.mRootView;
        num = this.position;
        Intrinsics.checkNotNull(num);
        selectPicContract$View.setPosition(num.intValue());
    }
}
