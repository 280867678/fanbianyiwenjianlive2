package com.seven.movie.community.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0007H&J\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0007H&¨\u0006\r"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$Model;", "Lcom/jess/arms/mvp/IModel;", "queryBookMenu", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "postsId", "", "queryNext", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "id", "queryPostsDetail", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface CommunityDetailContract$Model extends IModel {
    @NotNull
    Observable<BaseRep<PostsMenuRep>> queryBookMenu(int i);

    @NotNull
    Observable<BaseRep<List<PageResponse>>> queryNext(int i);

    @NotNull
    Observable<BaseRep<PageResponse>> queryPostsDetail(int i);
}
