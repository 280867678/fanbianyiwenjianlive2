package com.seven.movie.community.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.community.mvp.model.entity.rep.TagDetailRep;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$Model;", "Lcom/jess/arms/mvp/IModel;", "queryTagById", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/community/mvp/model/entity/rep/TagDetailRep;", "tagId", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface CommunityTagDetailContract$Model extends IModel {
    @NotNull
    Observable<BaseRep<TagDetailRep>> queryTagById(int i);
}
