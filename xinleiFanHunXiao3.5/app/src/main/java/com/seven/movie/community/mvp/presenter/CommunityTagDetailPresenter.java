package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract;
import com.seven.movie.community.mvp.model.entity.CommunityTagPageEntity;
import com.seven.movie.community.mvp.model.entity.rep.TagDetailRep;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityTagDetailPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityTagDetailContract$View;)V", "tagData", "Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "getTagData", "()Lcom/seven/movie/commonservice/community/bean/rep/TagDto;", "setTagData", "(Lcom/seven/movie/commonservice/community/bean/rep/TagDto;)V", "getTagList", "", "initParameter", "", "dataBundle", "Landroid/content/Intent;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes11.dex */
public final class CommunityTagDetailPresenter extends HLWBasePresenter<CommunityTagDetailContract.Model, CommunityTagDetailContract.View> {
    @Nullable
    private TagDto tagData;

    public static final /* synthetic */ CommunityTagDetailContract.View access$getMRootView$p(CommunityTagDetailPresenter communityTagDetailPresenter) {
        return (CommunityTagDetailContract.View) communityTagDetailPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityTagDetailPresenter(@NotNull CommunityTagDetailContract.Model model, @NotNull CommunityTagDetailContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Nullable
    public final TagDto getTagData() {
        return this.tagData;
    }

    public final void setTagData(@Nullable TagDto tagDto) {
        this.tagData = tagDto;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.tagData = (TagDto) dataBundle.getParcelableExtra(EventBusHub.Community.TAG_DATA);
        final ArrayList<CommunityTagPageEntity> arrayList = new ArrayList<>();
        TagDto tagDto = this.tagData;
        if (tagDto != null) {
            arrayList.add(new CommunityTagPageEntity(tagDto.getTagId(), 1, "推荐"));
            arrayList.add(new CommunityTagPageEntity(tagDto.getTagId(), 2, "最新"));
            CommunityTagDetailContract.View view = (CommunityTagDetailContract.View) this.mRootView;
            if (view != null) {
                view.setPageData(arrayList, tagDto);
            }
            ((CommunityTagDetailContract.Model) this.mModel).queryTagById(tagDto.getTagId()).compose(composeHasLoading(this.mRootView)).subscribe(new ResultHandleSubscriber<TagDetailRep>() { // from class: com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter$initParameter$$inlined$apply$lambda$1
                public void onSuccessHandler(@Nullable TagDetailRep tagDetailRep) {
                    CommunityTagDetailContract.View access$getMRootView$p;
                    if (tagDetailRep != null && (access$getMRootView$p = CommunityTagDetailPresenter.access$getMRootView$p(CommunityTagDetailPresenter.this)) != null) {
                        access$getMRootView$p.setTagData(tagDetailRep);
                    }
                }
            });
        }
    }

    @Nullable
    public final int[] getTagList() {
        int[] intArray;
        TagDto tagDto = this.tagData;
        if (tagDto == null) {
            return null;
        }
        Intrinsics.checkNotNull(tagDto);
        intArray = ArraysKt___ArraysKt.toIntArray(new Integer[]{Integer.valueOf(tagDto.getTagId())});
        return intArray;
    }
}
