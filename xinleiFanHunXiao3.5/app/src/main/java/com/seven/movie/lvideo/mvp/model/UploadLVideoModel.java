package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.lvideo.bean.TitleCheckBean;
import com.seven.movie.commonservice.lvideo.bean.UploadTokenResponse;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MultipartBody;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c0\u0013H\u0016J\u001a\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\u00132\u0006\u0010 \u001a\u00020!H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\""}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/model/UploadLVideoModel;", "Lcom/seven/movie/common/model/HBaseModel;", "Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$Model;", "repositoryManager", "Lcom/jess/arms/integration/IRepositoryManager;", "(Lcom/jess/arms/integration/IRepositoryManager;)V", "mApplication", "Landroid/app/Application;", "getMApplication", "()Landroid/app/Application;", "setMApplication", "(Landroid/app/Application;)V", "mGson", "Lcom/google/gson/Gson;", "getMGson", "()Lcom/google/gson/Gson;", "setMGson", "(Lcom/google/gson/Gson;)V", "getToken", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/lvideo/bean/UploadTokenResponse;", "path", "", "file", "Lokhttp3/MultipartBody$Part;", "onDestroy", "", "queryHotShortVideoTagList", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/lvideo/mvp/model/entity/TagBean;", "videoTitleCheck", "title", "Lcom/seven/movie/commonservice/lvideo/bean/TitleCheckBean;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes14.dex */
public final class UploadLVideoModel extends HBaseModel implements UploadLVideoContract.Model {
    @Inject
    @NotNull
    public Application mApplication;
    @Inject
    @NotNull
    public Gson mGson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public UploadLVideoModel(@NotNull IRepositoryManager repositoryManager) {
        super(repositoryManager);
        Intrinsics.checkNotNullParameter(repositoryManager, "repositoryManager");
    }

    @NotNull
    public final Gson getMGson() {
        Gson gson = this.mGson;
        if (gson == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGson");
        }
        return gson;
    }

    public final void setMGson(@NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.mGson = gson;
    }

    @NotNull
    public final Application getMApplication() {
        Application application = this.mApplication;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mApplication");
        }
        return application;
    }

    public final void setMApplication(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "<set-?>");
        this.mApplication = application;
    }

    @Override // com.seven.movie.common.model.HBaseModel, com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.Model
    @NotNull
    public Observable<UploadTokenResponse> getToken(@NotNull String path, @NotNull MultipartBody.Part file) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(file, "file");
        Observable<UploadTokenResponse> token = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getToken(path, file);
        Intrinsics.checkNotNullExpressionValue(token, "mRepositoryManager.obtai…java).getToken(path,file)");
        return token;
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.Model
    @NotNull
    public Observable<BaseRep<List<TagBean>>> queryHotShortVideoTagList() {
        Observable<BaseRep<List<TagBean>>> queryHotShortVideoTagList = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryHotShortVideoTagList(convertBaseReq());
        Intrinsics.checkNotNullExpressionValue(queryHotShortVideoTagList, "mRepositoryManager.obtai…st(convertBaseReq<Any>())");
        return queryHotShortVideoTagList;
    }

    @Override // com.seven.movie.lvideo.mvp.contract.UploadLVideoContract.Model
    @NotNull
    public Observable<BaseRep<?>> videoTitleCheck(@NotNull TitleCheckBean title) {
        Intrinsics.checkNotNullParameter(title, "title");
        Observable<BaseRep<?>> videoTitleCheck = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).videoTitleCheck(convertBaseReq(title));
        Intrinsics.checkNotNullExpressionValue(videoTitleCheck, "mRepositoryManager.obtai…ck(convertBaseReq(title))");
        return videoTitleCheck;
    }
}
