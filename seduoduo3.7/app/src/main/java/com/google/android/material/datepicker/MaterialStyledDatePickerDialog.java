package com.google.android.material.datepicker;

import android.app.DatePickerDialog;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import com.google.android.material.C3162R;
import com.google.android.material.dialog.InsetDialogOnTouchListener;

/* loaded from: classes.dex */
public class MaterialStyledDatePickerDialog extends DatePickerDialog {
    @StyleRes

    /* renamed from: a */
    public static final int f22739a = C3162R.C3169style.MaterialAlertDialog_MaterialComponents_Picker_Date_Spinner;
    @NonNull

    /* renamed from: b */
    public final Drawable f22740b;
    @NonNull

    /* renamed from: c */
    public final Rect f22741c;

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(this.f22740b);
        getWindow().getDecorView().setOnTouchListener(new InsetDialogOnTouchListener(this, this.f22741c));
    }
}
