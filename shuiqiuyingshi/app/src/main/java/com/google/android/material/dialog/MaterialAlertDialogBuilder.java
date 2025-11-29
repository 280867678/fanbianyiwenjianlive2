package com.google.android.material.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* loaded from: classes7.dex */
public class MaterialAlertDialogBuilder extends AlertDialog.Builder {
    private static final int DEF_STYLE_ATTR = R.attr.alertDialogStyle;
    private static final int DEF_STYLE_RES = R.style.MaterialAlertDialog_MaterialComponents;
    private static final int MATERIAL_ALERT_DIALOG_THEME_OVERLAY = R.attr.materialAlertDialogTheme;
    private Drawable background;
    private final Rect backgroundInsets;

    private static int getMaterialAlertDialogThemeOverlay(Context context) {
        TypedValue resolve = MaterialAttributes.resolve(context, MATERIAL_ALERT_DIALOG_THEME_OVERLAY);
        if (resolve == null) {
            return 0;
        }
        return resolve.data;
    }

    private static Context createMaterialAlertDialogThemedContext(Context context) {
        int materialAlertDialogThemeOverlay = getMaterialAlertDialogThemeOverlay(context);
        Context wrap = MaterialThemeOverlay.wrap(context, null, DEF_STYLE_ATTR, DEF_STYLE_RES);
        return materialAlertDialogThemeOverlay == 0 ? wrap : new ContextThemeWrapper(wrap, materialAlertDialogThemeOverlay);
    }

    private static int getOverridingThemeResId(Context context, int i) {
        return i == 0 ? getMaterialAlertDialogThemeOverlay(context) : i;
    }

    public MaterialAlertDialogBuilder(Context context) {
        this(context, 0);
    }

    public MaterialAlertDialogBuilder(Context context, int i) {
        super(createMaterialAlertDialogThemedContext(context), getOverridingThemeResId(context, i));
        Context context2 = getContext();
        Resources.Theme theme = context2.getTheme();
        int i2 = DEF_STYLE_ATTR;
        int i3 = DEF_STYLE_RES;
        this.backgroundInsets = MaterialDialogs.getDialogBackgroundInsets(context2, i2, i3);
        int color = MaterialColors.getColor(context2, R.attr.colorSurface, getClass().getCanonicalName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context2, null, i2, i3);
        materialShapeDrawable.initializeElevationOverlay(context2);
        materialShapeDrawable.setFillColor(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(16844145, typedValue, true);
            float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                materialShapeDrawable.setCornerSize(dimension);
            }
        }
        this.background = materialShapeDrawable;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog create() {
        AlertDialog create = super.create();
        Window window = create.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.background;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).setElevation(ViewCompat.getElevation(decorView));
        }
        window.setBackgroundDrawable(MaterialDialogs.insetDrawable(this.background, this.backgroundInsets));
        decorView.setOnTouchListener(new InsetDialogOnTouchListener(create, this.backgroundInsets));
        return create;
    }

    public Drawable getBackground() {
        return this.background;
    }

    public MaterialAlertDialogBuilder setBackground(Drawable drawable) {
        this.background = drawable;
        return this;
    }

    public MaterialAlertDialogBuilder setBackgroundInsetStart(int i) {
        if (Build.VERSION.SDK_INT >= 17 && getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.backgroundInsets.right = i;
        } else {
            this.backgroundInsets.left = i;
        }
        return this;
    }

    public MaterialAlertDialogBuilder setBackgroundInsetTop(int i) {
        this.backgroundInsets.top = i;
        return this;
    }

    public MaterialAlertDialogBuilder setBackgroundInsetEnd(int i) {
        if (Build.VERSION.SDK_INT >= 17 && getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.backgroundInsets.left = i;
        } else {
            this.backgroundInsets.right = i;
        }
        return this;
    }

    public MaterialAlertDialogBuilder setBackgroundInsetBottom(int i) {
        this.backgroundInsets.bottom = i;
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo510setTitle(int i) {
        return (MaterialAlertDialogBuilder) super.mo510setTitle(i);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo511setTitle(CharSequence charSequence) {
        return (MaterialAlertDialogBuilder) super.mo511setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setCustomTitle  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo482setCustomTitle(View view) {
        return (MaterialAlertDialogBuilder) super.mo482setCustomTitle(view);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setMessage  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo488setMessage(int i) {
        return (MaterialAlertDialogBuilder) super.mo488setMessage(i);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setMessage  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo489setMessage(CharSequence charSequence) {
        return (MaterialAlertDialogBuilder) super.mo489setMessage(charSequence);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setIcon  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo483setIcon(int i) {
        return (MaterialAlertDialogBuilder) super.mo483setIcon(i);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setIcon  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo484setIcon(Drawable drawable) {
        return (MaterialAlertDialogBuilder) super.mo484setIcon(drawable);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setIconAttribute  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo485setIconAttribute(int i) {
        return (MaterialAlertDialogBuilder) super.mo485setIconAttribute(i);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setPositiveButton  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo503setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo503setPositiveButton(i, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setPositiveButton  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo504setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo504setPositiveButton(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setPositiveButtonIcon  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo505setPositiveButtonIcon(Drawable drawable) {
        return (MaterialAlertDialogBuilder) super.mo505setPositiveButtonIcon(drawable);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setNegativeButton  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo493setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo493setNegativeButton(i, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setNegativeButton  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo494setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo494setNegativeButton(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setNegativeButtonIcon  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo495setNegativeButtonIcon(Drawable drawable) {
        return (MaterialAlertDialogBuilder) super.mo495setNegativeButtonIcon(drawable);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setNeutralButton  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo496setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo496setNeutralButton(i, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setNeutralButton  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo497setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo497setNeutralButton(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setNeutralButtonIcon  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo498setNeutralButtonIcon(Drawable drawable) {
        return (MaterialAlertDialogBuilder) super.mo498setNeutralButtonIcon(drawable);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setCancelable  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo480setCancelable(boolean z) {
        return (MaterialAlertDialogBuilder) super.mo480setCancelable(z);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setOnCancelListener  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo499setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        return (MaterialAlertDialogBuilder) super.mo499setOnCancelListener(onCancelListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setOnDismissListener  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo500setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        return (MaterialAlertDialogBuilder) super.mo500setOnDismissListener(onDismissListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setOnKeyListener  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo502setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        return (MaterialAlertDialogBuilder) super.mo502setOnKeyListener(onKeyListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setItems  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo486setItems(int i, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo486setItems(i, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setItems  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo487setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo487setItems(charSequenceArr, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setAdapter  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo479setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo479setAdapter(listAdapter, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setCursor  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo481setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
        return (MaterialAlertDialogBuilder) super.mo481setCursor(cursor, onClickListener, str);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setMultiChoiceItems  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo490setMultiChoiceItems(int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (MaterialAlertDialogBuilder) super.mo490setMultiChoiceItems(i, zArr, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setMultiChoiceItems  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo492setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (MaterialAlertDialogBuilder) super.mo492setMultiChoiceItems(charSequenceArr, zArr, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setMultiChoiceItems  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo491setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (MaterialAlertDialogBuilder) super.mo491setMultiChoiceItems(cursor, str, str2, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setSingleChoiceItems  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo506setSingleChoiceItems(int i, int i2, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo506setSingleChoiceItems(i, i2, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setSingleChoiceItems  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo507setSingleChoiceItems(Cursor cursor, int i, String str, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo507setSingleChoiceItems(cursor, i, str, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setSingleChoiceItems  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo509setSingleChoiceItems(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo509setSingleChoiceItems(charSequenceArr, i, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setSingleChoiceItems  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo508setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder) super.mo508setSingleChoiceItems(listAdapter, i, onClickListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setOnItemSelectedListener  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo501setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        return (MaterialAlertDialogBuilder) super.mo501setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setView  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo512setView(int i) {
        return (MaterialAlertDialogBuilder) super.mo512setView(i);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setView  reason: collision with other method in class */
    public MaterialAlertDialogBuilder mo513setView(View view) {
        return (MaterialAlertDialogBuilder) super.mo513setView(view);
    }
}
