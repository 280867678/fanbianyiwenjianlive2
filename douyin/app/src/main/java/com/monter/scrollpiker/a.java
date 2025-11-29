package com.monter.scrollpiker;

import android.app.Dialog;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;

/* compiled from: BottomFullWidthDialog.java */
/* loaded from: classes2.dex */
public class a extends Dialog {
    private Context o0;
    private float p0;

    public a(Context context, float f) {
        this(context, f, R.style.BottomFullWidthDialog);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            DisplayMetrics displayMetrics = this.o0.getResources().getDisplayMetrics();
            attributes.width = displayMetrics.widthPixels;
            int i2 = (int) (displayMetrics.heightPixels * this.p0);
            if (i2 <= 0) {
                i2 = -2;
            }
            attributes.height = i2;
            attributes.gravity = 80;
            window.setAttributes(attributes);
        }
    }

    private a(Context context, float f, int i) {
        super(context, i);
        this.o0 = context;
        this.p0 = f;
    }
}
