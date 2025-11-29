package com.google.android.material.dialog;

import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.annotation.AttrRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.shape.MaterialShapeDrawable;

/* loaded from: classes.dex */
public class MaterialAlertDialogBuilder extends AlertDialog.Builder {
    @AttrRes

    /* renamed from: c */
    public static final int f22792c = C3162R.attr.alertDialogStyle;
    @StyleRes

    /* renamed from: d */
    public static final int f22793d = C3162R.C3169style.MaterialAlertDialog_MaterialComponents;
    @AttrRes

    /* renamed from: e */
    public static final int f22794e = C3162R.attr.materialAlertDialogTheme;
    @Nullable

    /* renamed from: f */
    public Drawable f22795f;
    @NonNull
    @Dimension

    /* renamed from: g */
    public final Rect f22796g;

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public AlertDialog create() {
        AlertDialog create = super.create();
        Window window = create.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.f22795f;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).m20185b(ViewCompat.m39596m(decorView));
        }
        window.setBackgroundDrawable(MaterialDialogs.m20868a(this.f22795f, this.f22796g));
        decorView.setOnTouchListener(new InsetDialogOnTouchListener(create, this.f22796g));
        return create;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public MaterialAlertDialogBuilder setNegativeButton(@StringRes int i, @Nullable DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(i, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public MaterialAlertDialogBuilder setPositiveButton(@StringRes int i, @Nullable DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(i, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public MaterialAlertDialogBuilder setTitle(@Nullable CharSequence charSequence) {
        super.setTitle(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public MaterialAlertDialogBuilder setView(@Nullable View view) {
        super.setView(view);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    /* renamed from: a */
    public MaterialAlertDialogBuilder mo20872a(@Nullable View view) {
        super.mo20872a(view);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    /* renamed from: a */
    public MaterialAlertDialogBuilder mo20869a(@Nullable CharSequence charSequence) {
        super.mo20869a(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    /* renamed from: a */
    public MaterialAlertDialogBuilder mo20873a(@Nullable Drawable drawable) {
        super.mo20873a(drawable);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    /* renamed from: a */
    public MaterialAlertDialogBuilder mo20874a(@Nullable DialogInterface.OnKeyListener onKeyListener) {
        super.mo20874a(onKeyListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    /* renamed from: a */
    public MaterialAlertDialogBuilder mo20870a(@Nullable ListAdapter listAdapter, @Nullable DialogInterface.OnClickListener onClickListener) {
        super.mo20870a(listAdapter, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    /* renamed from: a */
    public MaterialAlertDialogBuilder mo20871a(@Nullable ListAdapter listAdapter, int i, @Nullable DialogInterface.OnClickListener onClickListener) {
        super.mo20871a(listAdapter, i, onClickListener);
        return this;
    }
}
