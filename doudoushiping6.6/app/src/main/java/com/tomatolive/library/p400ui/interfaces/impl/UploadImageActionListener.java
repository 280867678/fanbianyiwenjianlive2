package com.tomatolive.library.p400ui.interfaces.impl;

import android.support.p019v4.app.FragmentActivity;
import com.blankj.utilcode.util.C3654ba;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.MenuEntity;
import com.tomatolive.library.p400ui.view.widget.ActionSheetView;
import com.tomatolive.library.p400ui.view.widget.matisse.Matisse;
import com.tomatolive.library.p400ui.view.widget.matisse.MimeType;
import com.tomatolive.library.p400ui.view.widget.matisse.engine.impl.GlideEngine;
import com.tomatolive.library.p400ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;

/* renamed from: com.tomatolive.library.ui.interfaces.impl.UploadImageActionListener */
/* loaded from: classes5.dex */
public class UploadImageActionListener implements ActionSheetView.ActionSheetOperateListener {
    private FragmentActivity mActivity;
    private RxPermissions mRxPermissions;
    private MediaStoreCompat mediaStoreCompat;

    @Override // com.tomatolive.library.p400ui.view.widget.ActionSheetView.ActionSheetOperateListener
    public void onCancel() {
    }

    public UploadImageActionListener(FragmentActivity fragmentActivity, MediaStoreCompat mediaStoreCompat) {
        this.mActivity = fragmentActivity;
        this.mRxPermissions = new RxPermissions(this.mActivity);
        this.mediaStoreCompat = mediaStoreCompat;
    }

    @Override // com.tomatolive.library.p400ui.view.widget.ActionSheetView.ActionSheetOperateListener
    public void onOperateListener(MenuEntity menuEntity, int i) {
        if (i == 0) {
            this.mRxPermissions.request("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new SimpleRxObserver<Boolean>() { // from class: com.tomatolive.library.ui.interfaces.impl.UploadImageActionListener.1
                public void accept(Boolean bool) {
                    if (!bool.booleanValue()) {
                        C3654ba.m58841e(C14375R.string.fq_no_permission);
                    } else if (!bool.booleanValue()) {
                        C3654ba.m58841e(C14375R.string.fq_no_permission);
                    } else if (UploadImageActionListener.this.mediaStoreCompat != null) {
                        UploadImageActionListener.this.mediaStoreCompat.dispatchCaptureIntent(UploadImageActionListener.this.mActivity, ConstantUtils.REQUEST_CAMERA);
                    }
                }
            });
        } else if (i == 1) {
            this.mRxPermissions.request("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE").subscribe(new SimpleRxObserver<Boolean>() { // from class: com.tomatolive.library.ui.interfaces.impl.UploadImageActionListener.2
                public void accept(Boolean bool) {
                    if (bool.booleanValue()) {
                        Matisse.from(UploadImageActionListener.this.mActivity).choose(MimeType.m25260of(MimeType.JPEG, MimeType.PNG)).showSingleMediaType(true).capture(false).thumbnailScale(0.85f).imageEngine(new GlideEngine()).forResult(ConstantUtils.REQUEST_ALBUM);
                    } else {
                        C3654ba.m58841e(C14375R.string.fq_no_permission_write);
                    }
                }
            });
        }
    }
}
