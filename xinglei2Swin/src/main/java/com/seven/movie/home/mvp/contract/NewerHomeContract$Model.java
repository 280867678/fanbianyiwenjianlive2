package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/home/mvp/contract/NewerHomeContract$Model;", "Lcom/jess/arms/mvp/IModel;", "homepageTabList", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface NewerHomeContract$Model extends IModel {
    @NotNull
    Observable<BaseRep<List<HomePageTabRep>>> homepageTabList();
}
