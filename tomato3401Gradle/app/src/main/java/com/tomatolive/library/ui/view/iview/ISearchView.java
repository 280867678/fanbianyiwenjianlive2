package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.LabelEntity;
import com.tomatolive.library.model.LiveEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface ISearchView extends BaseView {
    void onAutoKeyListSuccess(String str, List<LabelEntity> list);

    void onHotKeyListSuccess(List<LabelEntity> list);

    void onLiveListSuccess(List<LiveEntity> list);
}
