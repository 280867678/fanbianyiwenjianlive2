package com.monter.scrollpiker;

import android.app.Dialog;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;

/* renamed from: com.monter.scrollpiker.a */
/* loaded from: classes2.dex */
public class BottomFullWidthDialog extends Dialog {

    /* renamed from: a */
    private Context f28585a;

    /* renamed from: b */
    private float f28586b;

    public BottomFullWidthDialog(Context context, float f) {
        this(context, f, C5087R.style.BottomFullWidthDialog);
    }

    private BottomFullWidthDialog(Context context, float f, int i) {
        super(context, i);
        this.f28585a = context;
        this.f28586b = f;
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            DisplayMetrics displayMetrics = this.f28585a.getResources().getDisplayMetrics();
            attributes.width = displayMetrics.widthPixels;
            int i2 = (int) (displayMetrics.heightPixels * this.f28586b);
            if (i2 <= 0) {
                i2 = -2;
            }
            attributes.height = i2;
            attributes.gravity = 80;
            window.setAttributes(attributes);
        }
    }
}
