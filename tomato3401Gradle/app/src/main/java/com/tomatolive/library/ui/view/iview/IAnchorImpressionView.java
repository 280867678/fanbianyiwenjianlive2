package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.ImpressionEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface IAnchorImpressionView extends BaseView {
    void onImpressionListFail();

    void onImpressionListSuccess(List<ImpressionEntity> list);

    void onImpressionListUpdateSuccess(List<ImpressionEntity> list, String str);
}
