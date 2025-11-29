package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.LivePreNoticeEntity;

/* renamed from: com.slzhibo.library.ui.view.iview.ILivePreNoticeView */
public interface ILivePreNoticeView extends BaseView {
    void onDataSuccess(LivePreNoticeEntity livePreNoticeEntity);

    void onSaveSuccess();
}
