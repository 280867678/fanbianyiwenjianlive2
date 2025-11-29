package com.google.android.material.p207f;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import androidx.appcompat.p009a.p010a.AppCompatResources;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.f.a */
/* loaded from: classes.dex */
public class MaterialResources {
    private MaterialResources() {
    }

    @Nullable
    /* renamed from: a */
    public static ColorStateList m14973a(Context context, TypedArray typedArray, @StyleableRes int i) {
        int resourceId;
        ColorStateList a;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (a = AppCompatResources.m38903a(context, resourceId)) == null) ? typedArray.getColorStateList(i) : a;
    }

    @Nullable
    /* renamed from: b */
    public static Drawable m14971b(Context context, TypedArray typedArray, @StyleableRes int i) {
        int resourceId;
        Drawable b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (b = AppCompatResources.m38901b(context, resourceId)) == null) ? typedArray.getDrawable(i) : b;
    }

    @Nullable
    /* renamed from: c */
    public static TextAppearance m14970c(Context context, TypedArray typedArray, @StyleableRes int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return new TextAppearance(context, resourceId);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @StyleableRes
    /* renamed from: a */
    public static int m14972a(TypedArray typedArray, @StyleableRes int i, @StyleableRes int i2) {
        return typedArray.hasValue(i) ? i : i2;
    }
}
