package com.google.android.material.internal;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public class ToolbarUtils {
    @Nullable
    /* renamed from: a */
    public static TextView m20493a(@NonNull Toolbar toolbar, CharSequence charSequence) {
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    return textView;
                }
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static TextView m20492b(@NonNull Toolbar toolbar) {
        return m20493a(toolbar, toolbar.getSubtitle());
    }

    @Nullable
    /* renamed from: c */
    public static TextView m20491c(@NonNull Toolbar toolbar) {
        return m20493a(toolbar, toolbar.getTitle());
    }

    @Nullable
    /* renamed from: a */
    public static ActionMenuView m20495a(@NonNull Toolbar toolbar) {
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static ActionMenuItemView m20494a(@NonNull Toolbar toolbar, @IdRes int i) {
        ActionMenuView a = m20495a(toolbar);
        if (a == null) {
            return null;
        }
        for (int i2 = 0; i2 < a.getChildCount(); i2++) {
            View childAt = a.getChildAt(i2);
            if (childAt instanceof ActionMenuItemView) {
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) childAt;
                if (actionMenuItemView.getItemData().getItemId() == i) {
                    return actionMenuItemView;
                }
            }
        }
        return null;
    }
}
