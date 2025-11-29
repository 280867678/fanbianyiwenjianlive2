package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.mvp.contract.CommunityDetailContract;
import com.seven.movie.community.mvp.model.api.Api;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.model.entity.req.QueryNextReq;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\"\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u00160\u00152\u0006\u0010\u001d\u001a\u00020\u0019H\u0016J\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00160\u00152\u0006\u0010\u001d\u001a\u00020\u0019H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/community/mvp/model/CommunityDetailModel;", "Lcom/jess/arms/mvp/BaseModel;", "Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$Model;", "repositoryManager", "Lcom/jess/arms/integration/IRepositoryManager;", "(Lcom/jess/arms/integration/IRepositoryManager;)V", "mApplication", "Landroid/app/Application;", "getMApplication", "()Landroid/app/Application;", "setMApplication", "(Landroid/app/Application;)V", "mGson", "Lcom/google/gson/Gson;", "getMGson", "()Lcom/google/gson/Gson;", "setMGson", "(Lcom/google/gson/Gson;)V", "onDestroy", "", "queryBookMenu", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "postsId", "", "queryNext", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "id", "queryPostsDetail", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes11.dex */
public final class CommunityDetailModel extends BaseModel implements CommunityDetailContract.Model {
    @Inject
    @NotNull
    public Application mApplication;
    @Inject
    @NotNull
    public Gson mGson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityDetailModel(@NotNull IRepositoryManager repositoryManager) {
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

    @Override // com.seven.movie.community.mvp.contract.CommunityDetailContract.Model
    @NotNull
    public Observable<BaseRep<PostsMenuRep>> queryBookMenu(int i) {
        BaseReq<Integer> baseReq = new BaseReq<>();
        baseReq.setData(Integer.valueOf(i));
        Observable<BaseRep<PostsMenuRep>> queryBookMenu = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryBookMenu(baseReq);
        Intrinsics.checkNotNullExpressionValue(queryBookMenu, "mRepositoryManager.obtai…a).queryBookMenu(baseReq)");
        return queryBookMenu;
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityDetailContract.Model
    @NotNull
    public Observable<BaseRep<List<PageResponse>>> queryNext(int i) {
        BaseReq<Object> baseReq = new BaseReq<>();
        baseReq.setData(new QueryNextReq(i, 0, 0, 6, null));
        Observable<BaseRep<List<PageResponse>>> queryMenuOrNext = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryMenuOrNext(baseReq);
        Intrinsics.checkNotNullExpressionValue(queryMenuOrNext, "mRepositoryManager.obtai….queryMenuOrNext(baseReq)");
        return queryMenuOrNext;
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityDetailContract.Model
    @NotNull
    public Observable<BaseRep<PageResponse>> queryPostsDetail(int i) {
        BaseReq<Integer> baseReq = new BaseReq<>();
        baseReq.setData(Integer.valueOf(i));
        Observable<BaseRep<PageResponse>> queryPostsDetail = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryPostsDetail(baseReq);
        Intrinsics.checkNotNullExpressionValue(queryPostsDetail, "mRepositoryManager.obtai…queryPostsDetail(baseReq)");
        return queryPostsDetail;
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
    }
}
