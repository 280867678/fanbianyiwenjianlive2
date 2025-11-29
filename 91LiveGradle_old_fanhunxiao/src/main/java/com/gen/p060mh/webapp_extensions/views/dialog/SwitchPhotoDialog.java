package com.gen.p060mh.webapp_extensions.views.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.view.View;
import com.gen.p060mh.webapp_extensions.R$id;
import com.gen.p060mh.webapp_extensions.R$layout;
import com.gen.p060mh.webapp_extensions.R$style;
import com.gen.p060mh.webapps.listener.PhotoSwitchListener;

/* renamed from: com.gen.mh.webapp_extensions.views.dialog.SwitchPhotoDialog */
public class SwitchPhotoDialog extends Dialog implements DialogInterface.OnCancelListener {
    PhotoSwitchListener photoSwitchListener;

    private void setupView() {
    }

    public SwitchPhotoDialog(@NonNull Context context, PhotoSwitchListener photoSwitchListener2) {
        super(context, R$style.clear_dialog_theme);
        this.photoSwitchListener = photoSwitchListener2;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_web_sdk_switch_photo);
        getWindow().setLayout(-1, -2);
        getWindow().setGravity(80);
        getWindow().setWindowAnimations(R$style.sdk_dialogWindowAnim);
        initView();
        setupView();
        setCanceledOnTouchOutside(true);
        setOnCancelListener(this);
    }

    private void initView() {
        findViewById(R$id.tv_camera).setOnClickListener(new View.OnClickListener() {
            /* class com.gen.p060mh.webapp_extensions.views.dialog.SwitchPhotoDialog.View$OnClickListenerC16851 */

            public void onClick(View view) {
                SwitchPhotoDialog.this.dismiss();
                SwitchPhotoDialog.this.photoSwitchListener.onCamera();
            }
        });
        findViewById(R$id.tv_album).setOnClickListener(new View.OnClickListener() {
            /* class com.gen.p060mh.webapp_extensions.views.dialog.SwitchPhotoDialog.View$OnClickListenerC16862 */

            public void onClick(View view) {
                SwitchPhotoDialog.this.dismiss();
                SwitchPhotoDialog.this.photoSwitchListener.onAlbum();
            }
        });
        findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.gen.p060mh.webapp_extensions.views.dialog.SwitchPhotoDialog.View$OnClickListenerC16873 */

            public void onClick(View view) {
                SwitchPhotoDialog.this.dismiss();
                SwitchPhotoDialog.this.photoSwitchListener.cancel();
            }
        });
    }

    public void onCancel(DialogInterface dialogInterface) {
        this.photoSwitchListener.cancel();
    }
}
