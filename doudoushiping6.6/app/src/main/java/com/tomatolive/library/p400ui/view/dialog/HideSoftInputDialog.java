package com.tomatolive.library.p400ui.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* renamed from: com.tomatolive.library.ui.view.dialog.HideSoftInputDialog */
/* loaded from: classes5.dex */
public class HideSoftInputDialog extends Dialog {
    public HideSoftInputDialog(@AbstractC0208af Context context) {
        super(context);
    }

    public HideSoftInputDialog(@AbstractC0208af Context context, int i) {
        super(context, i);
    }

    protected HideSoftInputDialog(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View currentFocus = getCurrentFocus();
        if (currentFocus instanceof EditText) {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.dismiss();
    }
}
