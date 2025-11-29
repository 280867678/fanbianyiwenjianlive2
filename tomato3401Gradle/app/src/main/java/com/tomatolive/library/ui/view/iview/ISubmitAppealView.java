package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.UploadFileEntity;

/* loaded from: classes4.dex */
public interface ISubmitAppealView extends BaseView {
    void onSubmitAppealFailure(int i, String str);

    void onSubmitAppealSuccess();

    void onUploadFail();

    void onUploadSuc(UploadFileEntity uploadFileEntity, int i);
}
