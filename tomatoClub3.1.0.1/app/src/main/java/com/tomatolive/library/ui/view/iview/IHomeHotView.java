package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.LiveEntity;
import java.util.List;

/* loaded from: classes2.dex */
public interface IHomeHotView extends BaseView {
    void onAnchorAuthSuccess(AnchorEntity anchorEntity);

    void onBannerListSuccess(List<BannerEntity> list);

    void onDataListFail(boolean z);

    void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2);

    void onTopListSuccess(List<AnchorEntity> list);
}
