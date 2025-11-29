package com.seven.movie.community.mvp.presenter;

import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.community.mvp.model.entity.rep.PageEditRep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0018\u00010\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, m104d2 = {"com/seven/movie/community/mvp/presenter/CommunityEditListPresenter$initEditHelper$1", "Lcom/seven/movie/common/helper/HEditHelper$IEditListener;", "deleteAll", "", "list", "", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", C1065j.f703l, "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityEditListPresenter$initEditHelper$1 implements HEditHelper.IEditListener {
    final /* synthetic */ CommunityEditListPresenter this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CommunityEditListPresenter$initEditHelper$1(CommunityEditListPresenter communityEditListPresenter) {
        this.this$0 = communityEditListPresenter;
    }

    @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
    public void deleteAll(@Nullable List<? extends HEditBean<?>> list) {
        PopupWindowService popupWindowService;
        if (list != null && !list.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            int size = list.size();
            while (true) {
                size--;
                if (size >= 0) {
                    Object data = ((HEditBean) list.get(size)).getData();
                    if (data != null) {
                        arrayList.add(Integer.valueOf(((PageEditRep) data).getId()));
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.model.entity.rep.PageEditRep");
                    }
                } else {
                    popupWindowService = this.this$0.mPopupWindowService;
                    if (popupWindowService != null) {
                        AppManager appManager = AppManager.getAppManager();
                        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                        popupWindowService.centerPopupConfirm(appManager.getTopActivity(), "删除后无法复原\n确认删除作品？", new OnConfirm() { // from class: com.seven.movie.community.mvp.presenter.CommunityEditListPresenter$initEditHelper$1$deleteAll$1
                            @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                            public final void onConfirm() {
                                CommunityEditListPresenter$initEditHelper$1.this.this$0.deleteVideo(arrayList);
                            }
                        });
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
    public void refresh() {
        BaseQuickAdapter baseQuickAdapter;
        baseQuickAdapter = ((HLWBasePagePresenter) this.this$0).mAdapter;
        baseQuickAdapter.notifyDataSetChanged();
    }
}
