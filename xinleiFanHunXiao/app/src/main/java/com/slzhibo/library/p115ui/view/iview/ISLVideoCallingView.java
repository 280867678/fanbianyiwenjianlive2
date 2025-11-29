package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.MyAccountEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.ISLVideoCallingView */
/* loaded from: classes11.dex */
public interface ISLVideoCallingView {
    void onEndVideoCallFail();

    void onEndVideoCallSuccess();

    void onGiftListFail();

    void onGiftListSuccess(List<GiftDownloadItemEntity> list);

    void onUserOverFail();

    void onUserOverSuccess(MyAccountEntity myAccountEntity);
}
