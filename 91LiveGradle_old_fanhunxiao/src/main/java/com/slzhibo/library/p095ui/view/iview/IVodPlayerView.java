package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.HJProductUrlEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IVodPlayerView */
public interface IVodPlayerView extends BaseView {
    void alreadyReportSuccess();

    void onUrlFail();

    void onUrlSuccess(List<HJProductUrlEntity> list, boolean z);
}
