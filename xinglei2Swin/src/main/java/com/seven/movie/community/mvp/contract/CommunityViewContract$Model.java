package com.seven.movie.community.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J(\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J(\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J(\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J(\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityViewContract$Model;", "Lcom/jess/arms/mvp/IModel;", "queryMenu", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "", "queryNewPage", "queryPage", "queryPostsByTagId", "queryUpPosts", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface CommunityViewContract$Model extends IModel {
    @NotNull
    Observable<BaseRep<List<PageResponse>>> queryMenu(@NotNull BasePageReq<Object> basePageReq);

    @NotNull
    Observable<BaseRep<List<PageResponse>>> queryNewPage(@NotNull BasePageReq<Object> basePageReq);

    @NotNull
    Observable<BaseRep<List<PageResponse>>> queryPage(@NotNull BasePageReq<Object> basePageReq);

    @NotNull
    Observable<BaseRep<List<PageResponse>>> queryPostsByTagId(@NotNull BasePageReq<Object> basePageReq);

    @NotNull
    Observable<BaseRep<List<PageResponse>>> queryUpPosts(@NotNull BasePageReq<Object> basePageReq);
}
