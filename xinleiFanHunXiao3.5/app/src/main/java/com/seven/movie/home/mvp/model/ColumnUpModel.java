package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.home.mvp.contract.ColumnUpContract;
import com.seven.movie.home.mvp.model.api.Api;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0012\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J(\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u00140\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001eH\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/home/mvp/model/ColumnUpModel;", "Lcom/jess/arms/mvp/BaseModel;", "Lcom/seven/movie/home/mvp/contract/ColumnUpContract$Model;", "repositoryManager", "Lcom/jess/arms/integration/IRepositoryManager;", "(Lcom/jess/arms/integration/IRepositoryManager;)V", "mApplication", "Landroid/app/Application;", "getMApplication", "()Landroid/app/Application;", "setMApplication", "(Landroid/app/Application;)V", "mGson", "Lcom/google/gson/Gson;", "getMGson", "()Lcom/google/gson/Gson;", "setMGson", "(Lcom/google/gson/Gson;)V", "addHistory", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "historyInfoq", "Lcom/seven/movie/player/mvp/model/entity/req/HistoryInfoq;", "onDestroy", "", "queryUpFilmFlow", "", "Lcom/seven/movie/commondata/entity/rep/UpFilePoster;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class ColumnUpModel extends BaseModel implements ColumnUpContract.Model {
    @Inject
    @NotNull
    public Application mApplication;
    @Inject
    @NotNull
    public Gson mGson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ColumnUpModel(@NotNull IRepositoryManager repositoryManager) {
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

    @Override // com.seven.movie.home.mvp.contract.ColumnUpContract.Model
    @NotNull
    public Observable<BaseRep<List<UpFilePoster>>> queryUpFilmFlow(@NotNull BasePageReq<Object> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<BaseRep<List<UpFilePoster>>> queryUpFilmFlow = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryUpFilmFlow(request);
        Intrinsics.checkNotNullExpressionValue(queryUpFilmFlow, "mRepositoryManager.obtai….queryUpFilmFlow(request)");
        return queryUpFilmFlow;
    }

    @Override // com.seven.movie.home.mvp.contract.ColumnUpContract.Model
    @Nullable
    public Observable<BaseRep<Object>> addHistory(@Nullable HistoryInfoq historyInfoq) {
        BaseReq<HistoryInfoq> baseReq = new BaseReq<>();
        baseReq.setData(historyInfoq);
        return ((com.seven.movie.player.mvp.model.api.Api) this.mRepositoryManager.obtainRetrofitService(com.seven.movie.player.mvp.model.api.Api.class)).addHistory(baseReq);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
    }
}
