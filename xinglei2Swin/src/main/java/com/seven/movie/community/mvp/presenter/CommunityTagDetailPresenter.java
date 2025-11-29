package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$Model;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$View;
import com.seven.movie.community.mvp.model.entity.CommunityTagPageEntity;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityTagDetailPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$View;)V", "tagData", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "getTagData", "()Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "setTagData", "(Lcom/seven/movie/commonservice/community/bean/rep/TagDto;)V", "getTagList", "", "initParameter", "", "dataBundle", "Landroid/content/Intent;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityTagDetailPresenter extends HLWBasePresenter<CommunityTagDetailContract$Model, CommunityTagDetailContract$View> {
    @Nullable
    private TagDto tagData;

    @Inject
    public CommunityTagDetailPresenter(@NotNull CommunityTagDetailContract$Model communityTagDetailContract$Model, @NotNull CommunityTagDetailContract$View communityTagDetailContract$View) {
        Intrinsics.checkNotNullParameter(communityTagDetailContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityTagDetailContract$View, "rootView");
        super(communityTagDetailContract$Model, communityTagDetailContract$View);
    }

    @Nullable
    public final TagDto getTagData() {
        return this.tagData;
    }

    public final void setTagData(@Nullable TagDto tagDto) {
        this.tagData = tagDto;
    }

    protected void initParameter(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "dataBundle");
        this.tagData = (TagDto) intent.getParcelableExtra(Community.TAG_DATA);
        intent = new ArrayList();
        TagDto tagDto = this.tagData;
        if (tagDto != null) {
            intent.add(new CommunityTagPageEntity(tagDto.getTagId(), 1, "推荐"));
            intent.add(new CommunityTagPageEntity(tagDto.getTagId(), 2, "最新"));
            CommunityTagDetailContract$View communityTagDetailContract$View = (CommunityTagDetailContract$View) this.mRootView;
            if (communityTagDetailContract$View != null) {
                communityTagDetailContract$View.setPageData(intent, tagDto);
            }
            ((CommunityTagDetailContract$Model) this.mModel).queryTagById(tagDto.getTagId()).compose(composeHasLoading(this.mRootView)).subscribe(new CommunityTagDetailPresenter$initParameter$$inlined$apply$lambda$1(this, intent));
        }
    }

    @Nullable
    public final int[] getTagList() {
        TagDto tagDto = this.tagData;
        if (tagDto == null) {
            return null;
        }
        Integer[] numArr = new Integer[1];
        Intrinsics.checkNotNull(tagDto);
        numArr[0] = Integer.valueOf(tagDto.getTagId());
        return ArraysKt.toIntArray(numArr);
    }
}
