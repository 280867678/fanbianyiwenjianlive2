package android.support.design.p020e;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.p036v7.p039c.p040a.AppCompatResources;

/* renamed from: android.support.design.e.a */
/* loaded from: classes.dex */
public class MaterialResources {
    /* renamed from: a */
    public static ColorStateList m25514a(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList a;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (a = AppCompatResources.m23189a(context, resourceId)) == null) ? typedArray.getColorStateList(i) : a;
    }

    /* renamed from: b */
    public static Drawable m25513b(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (b = AppCompatResources.m23187b(context, resourceId)) == null) ? typedArray.getDrawable(i) : b;
    }
}
