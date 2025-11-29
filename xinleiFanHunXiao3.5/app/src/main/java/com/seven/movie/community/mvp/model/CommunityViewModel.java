package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.mvp.contract.CommunityViewContract;
import com.seven.movie.community.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0016J(\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J(\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J(\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J(\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J(\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006 "}, m104d2 = {"Lcom/seven/movie/community/mvp/model/CommunityViewModel;", "Lcom/jess/arms/mvp/BaseModel;", "Lcom/seven/movie/community/mvp/contract/CommunityViewContract$Model;", "repositoryManager", "Lcom/jess/arms/integration/IRepositoryManager;", "(Lcom/jess/arms/integration/IRepositoryManager;)V", "mApplication", "Landroid/app/Application;", "getMApplication", "()Landroid/app/Application;", "setMApplication", "(Landroid/app/Application;)V", "mGson", "Lcom/google/gson/Gson;", "getMGson", "()Lcom/google/gson/Gson;", "setMGson", "(Lcom/google/gson/Gson;)V", "onDestroy", "", "queryMenu", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "", "queryNewPage", "queryPage", "queryPostsByTagId", "queryUpPosts", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityViewModel extends BaseModel implements CommunityViewContract.Model {
    @Inject
    @NotNull
    public Application mApplication;
    @Inject
    @NotNull
    public Gson mGson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityViewModel(@NotNull IRepositoryManager repositoryManager) {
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

    @Override // com.seven.movie.community.mvp.contract.CommunityViewContract.Model
    @NotNull
    public Observable<BaseRep<List<PageResponse>>> queryPage(@NotNull BasePageReq<Object> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<BaseRep<List<PageResponse>>> queryPage = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryPage(request);
        Intrinsics.checkNotNullExpressionValue(queryPage, "mRepositoryManager.obtai….java).queryPage(request)");
        return queryPage;
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityViewContract.Model
    @NotNull
    public Observable<BaseRep<List<PageResponse>>> queryPostsByTagId(@NotNull BasePageReq<Object> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<BaseRep<List<PageResponse>>> queryPostsByTagId = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryPostsByTagId(request);
        Intrinsics.checkNotNullExpressionValue(queryPostsByTagId, "mRepositoryManager.obtai…ueryPostsByTagId(request)");
        return queryPostsByTagId;
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityViewContract.Model
    @NotNull
    public Observable<BaseRep<List<PageResponse>>> queryMenu(@NotNull BasePageReq<Object> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<BaseRep<List<PageResponse>>> queryMenuOrNext = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryMenuOrNext(request);
        Intrinsics.checkNotNullExpressionValue(queryMenuOrNext, "mRepositoryManager.obtai….queryMenuOrNext(request)");
        return queryMenuOrNext;
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityViewContract.Model
    @NotNull
    public Observable<BaseRep<List<PageResponse>>> queryUpPosts(@NotNull BasePageReq<Object> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<BaseRep<List<PageResponse>>> queryUpPosts = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryUpPosts(request);
        Intrinsics.checkNotNullExpressionValue(queryUpPosts, "mRepositoryManager.obtai…va).queryUpPosts(request)");
        return queryUpPosts;
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityViewContract.Model
    @NotNull
    public Observable<BaseRep<List<PageResponse>>> queryNewPage(@NotNull BasePageReq<Object> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<BaseRep<List<PageResponse>>> queryNewPage = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryNewPage(request);
        Intrinsics.checkNotNullExpressionValue(queryNewPage, "mRepositoryManager.obtai…va).queryNewPage(request)");
        return queryNewPage;
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
    }
}
