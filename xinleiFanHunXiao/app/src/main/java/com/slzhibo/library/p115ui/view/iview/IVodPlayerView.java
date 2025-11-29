package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.HJProductUrlEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IVodPlayerView */
/* loaded from: classes11.dex */
public interface IVodPlayerView extends BaseView {
    void alreadyReportSuccess();

    void onVideoPlayerUrlFail();

    void onVideoPlayerUrlSuccess(List<HJProductUrlEntity> list, boolean z);
}
