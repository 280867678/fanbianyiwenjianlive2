package com.seven.movie.community.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\n"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieContract$Model;", "Lcom/jess/arms/mvp/IModel;", "queryPage", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface CommunityApplyMovieContract$Model extends IModel {
    @NotNull
    Observable<BaseRep<List<ApplyMoviePage>>> queryPage(@NotNull BasePageReq<Object> basePageReq);
}
