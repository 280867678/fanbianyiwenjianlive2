package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.ImpressionEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IAnchorImpressionView */
public interface IAnchorImpressionView extends BaseView {
    void onImpressionListFail();

    void onImpressionListSuccess(List<ImpressionEntity> list);

    void onImpressionListUpdateSuccess(List<ImpressionEntity> list, String str);
}
