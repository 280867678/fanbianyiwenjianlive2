package com.seven.movie.home.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.home.mvp.contract.NewerHomeContract;
import com.seven.movie.home.mvp.model.api.Api;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001a\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u0007H\u0016¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/home/mvp/model/NewerHomeModel;", "Lcom/seven/movie/common/model/HBaseModel;", "Lcom/seven/movie/home/mvp/contract/NewerHomeContract$Model;", "repositoryManager", "Lcom/jess/arms/integration/IRepositoryManager;", "(Lcom/jess/arms/integration/IRepositoryManager;)V", "homepageTabList", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class NewerHomeModel extends HBaseModel implements NewerHomeContract.Model {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public NewerHomeModel(@NotNull IRepositoryManager repositoryManager) {
        super(repositoryManager);
        Intrinsics.checkNotNullParameter(repositoryManager, "repositoryManager");
    }

    @Override // com.seven.movie.home.mvp.contract.NewerHomeContract.Model
    @NotNull
    public Observable<BaseRep<List<HomePageTabRep>>> homepageTabList() {
        Observable<BaseRep<List<HomePageTabRep>>> homepageTabList = ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).homepageTabList(convertBaseRequest());
        Intrinsics.checkNotNullExpressionValue(homepageTabList, "mRepositoryManager.obtai…ist(convertBaseRequest())");
        return homepageTabList;
    }
}
