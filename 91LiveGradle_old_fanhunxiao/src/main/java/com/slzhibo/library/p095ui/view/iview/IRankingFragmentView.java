package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.AnchorEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IRankingFragmentView */
public interface IRankingFragmentView extends BaseView {
    void onAttentionSuccess();

    void onDataListSuccess(List<AnchorEntity> list, boolean z);
}
