package com.seven.movie.community.mvp.presenter;

import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditNewHelper;
import com.seven.movie.common.mvp.model.entity.HEditNewBean;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.listener.EditListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, m104d2 = {"com/seven/movie/community/mvp/presenter/CommunityApplyMovieEditItemPresenter$initEditHelper$1", "Lcom/seven/movie/common/helper/HEditNewHelper$IEditListener;", "deleteAll", "", "list", "", "Lcom/seven/movie/common/mvp/model/entity/HEditNewBean;", C1065j.f703l, "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityApplyMovieEditItemPresenter$initEditHelper$1 implements HEditNewHelper.IEditListener {
    final /* synthetic */ CommunityApplyMovieEditItemPresenter this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CommunityApplyMovieEditItemPresenter$initEditHelper$1(CommunityApplyMovieEditItemPresenter communityApplyMovieEditItemPresenter) {
        this.this$0 = communityApplyMovieEditItemPresenter;
    }

    @Override // com.seven.movie.common.helper.HEditNewHelper.IEditListener
    public void deleteAll(@Nullable List<HEditNewBean> list) {
        PopupWindowService mPopupWindowService;
        int i;
        if (list != null && !list.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            int size = list.size();
            while (true) {
                size--;
                if (size >= 0) {
                    EditListener data = list.get(size).getData();
                    if (data != null) {
                        ApplyMoviePage applyMoviePage = (ApplyMoviePage) data;
                        i = this.this$0.type;
                        if (i == 0) {
                            arrayList.add(Integer.valueOf(applyMoviePage.getId()));
                        } else {
                            arrayList.add(new OperationRep(applyMoviePage.getId(), 1, 0));
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage");
                    }
                } else {
                    mPopupWindowService = this.this$0.getMPopupWindowService();
                    if (mPopupWindowService != null) {
                        AppManager appManager = AppManager.getAppManager();
                        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                        mPopupWindowService.centerPopupConfirm(appManager.getTopActivity(), "删除后无法复原\n确认删除？", new OnConfirm() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter$initEditHelper$1$deleteAll$1
                            @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                            public final void onConfirm() {
                                int i2;
                                i2 = CommunityApplyMovieEditItemPresenter$initEditHelper$1.this.this$0.type;
                                if (i2 == 0) {
                                    CommunityApplyMovieEditItemPresenter communityApplyMovieEditItemPresenter = CommunityApplyMovieEditItemPresenter$initEditHelper$1.this.this$0;
                                    List list2 = arrayList;
                                    if (list2 != null) {
                                        communityApplyMovieEditItemPresenter.deleteVideo((ArrayList) list2);
                                        return;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<kotlin.Int> /* = java.util.ArrayList<kotlin.Int> */");
                                }
                                CommunityApplyMovieEditItemPresenter communityApplyMovieEditItemPresenter2 = CommunityApplyMovieEditItemPresenter$initEditHelper$1.this.this$0;
                                List list3 = arrayList;
                                if (list3 != null) {
                                    communityApplyMovieEditItemPresenter2.deleteMyVideo((ArrayList) list3);
                                    return;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commonservice.community.bean.OperationRep> /* = java.util.ArrayList<com.seven.movie.commonservice.community.bean.OperationRep> */");
                            }
                        });
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.seven.movie.common.helper.HEditNewHelper.IEditListener
    public void refresh() {
        BaseQuickAdapter baseQuickAdapter;
        baseQuickAdapter = ((HLWBasePagePresenter) this.this$0).mAdapter;
        baseQuickAdapter.notifyDataSetChanged();
    }
}
