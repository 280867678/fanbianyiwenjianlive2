package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.SJProductEntity;
import com.slzhibo.library.model.SJRankShopEntity;
import java.util.List;

public interface ISJRankingFragmentView extends BaseView {

    /* renamed from: com.slzhibo.library.ui.view.iview.ISJRankingFragmentView$-CC  reason: invalid class name */
    public final /* synthetic */ class CC {
        /* JADX WARN: Incorrect args count in method signature: (Ljava/util/List<Lcom/slzhibo/library/model/SJProductEntity;>;Z)V */
        public static void $default$onRankProductDataListSuccess(ISJRankingFragmentView iSJRankingFragmentView, List list, boolean z) {
        }

        /* JADX WARN: Incorrect args count in method signature: (Ljava/util/List<Lcom/slzhibo/library/model/SJRankShopEntity;>;Z)V */
        public static void $default$onRankShopDataListSuccess(ISJRankingFragmentView iSJRankingFragmentView, List list, boolean z) {
        }
    }

    void onDataListFail(boolean z);

    void onRankProductDataListSuccess(List<SJProductEntity> list, boolean z);

    void onRankShopDataListSuccess(List<SJRankShopEntity> list, boolean z);
}
