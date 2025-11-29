package com.seven.movie.community.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.community.mvp.model.entity.rep.PageEditRep;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J(\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00070\u00040\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¨\u0006\r"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$Model;", "Lcom/jess/arms/mvp/IModel;", "batchPostsDel", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "list", "", "queryAppPostsList", "Lcom/seven/movie/community/mvp/model/entity/rep/PageEditRep;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface CommunityEditListContract$Model extends IModel {
    @NotNull
    Observable<BaseRep<Integer>> batchPostsDel(@NotNull List<Integer> list);

    @NotNull
    Observable<BaseRep<List<PageEditRep>>> queryAppPostsList(@NotNull BasePageReq<Object> basePageReq);
}
