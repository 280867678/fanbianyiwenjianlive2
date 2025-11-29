package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.community.mvp.contract.CommunityEditListContract$Model;
import com.seven.movie.community.mvp.model.api.Api;
import com.seven.movie.community.mvp.model.entity.rep.PageEditRep;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J(\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00140\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/seven/movie/community/mvp/model/CommunityEditListModel;", "Lcom/jess/arms/mvp/BaseModel;", "Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$Model;", "repositoryManager", "Lcom/jess/arms/integration/IRepositoryManager;", "(Lcom/jess/arms/integration/IRepositoryManager;)V", "mApplication", "Landroid/app/Application;", "getMApplication", "()Landroid/app/Application;", "setMApplication", "(Landroid/app/Application;)V", "mGson", "Lcom/google/gson/Gson;", "getMGson", "()Lcom/google/gson/Gson;", "setMGson", "(Lcom/google/gson/Gson;)V", "batchPostsDel", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "list", "", "onDestroy", "", "queryAppPostsList", "Lcom/seven/movie/community/mvp/model/entity/rep/PageEditRep;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityEditListModel extends BaseModel implements CommunityEditListContract$Model {
    @Inject
    @NotNull
    public Application mApplication;
    @Inject
    @NotNull
    public Gson mGson;

    @Inject
    public CommunityEditListModel(@NotNull IRepositoryManager iRepositoryManager) {
        Intrinsics.checkNotNullParameter(iRepositoryManager, "repositoryManager");
        super(iRepositoryManager);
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

    @NotNull
    public Observable<BaseRep<List<PageEditRep>>> queryAppPostsList(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "request");
        basePageReq = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryAppPostsList(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mRepositoryManager.obtai…ueryAppPostsList(request)");
        return basePageReq;
    }

    @NotNull
    public Observable<BaseRep<Integer>> batchPostsDel(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        BaseReq baseReq = new BaseReq();
        baseReq.setData(list);
        list = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).batchPostsDel(baseReq);
        Intrinsics.checkNotNullExpressionValue(list, "mRepositoryManager.obtai…a).batchPostsDel(request)");
        return list;
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
