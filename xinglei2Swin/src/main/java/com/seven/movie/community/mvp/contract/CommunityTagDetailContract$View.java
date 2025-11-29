package com.seven.movie.community.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import com.seven.movie.community.mvp.model.entity.CommunityTagPageEntity;
import com.seven.movie.community.mvp.model.entity.rep.TagDetailRep;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$View;", "Lcom/jess/arms/mvp/IView;", "setPageData", "", "dataList", "Ljava/util/ArrayList;", "Lcom/seven/movie/community/mvp/model/entity/CommunityTagPageEntity;", "Lkotlin/collections/ArrayList;", "tagDto", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "setTagData", "tagData", "Lcom/seven/movie/community/mvp/model/entity/rep/TagDetailRep;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface CommunityTagDetailContract$View extends IView {
    void setPageData(@NotNull ArrayList<CommunityTagPageEntity> arrayList, @NotNull TagDto tagDto);

    void setTagData(@NotNull TagDetailRep tagDetailRep);
}
