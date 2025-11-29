package com.luck.picture.lib.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import com.luck.picture.lib.C3201R;

/* loaded from: classes7.dex */
public class PictureCustomDialog extends Dialog {
    public PictureCustomDialog(Context context, int i) {
        super(context, C3201R.C3209style.Picture_Theme_Dialog);
        setContentView(i);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
    }
}
