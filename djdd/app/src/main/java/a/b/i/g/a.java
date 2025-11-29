package a.b.i.g;

import a.b.a.h0;
import a.b.a.o0;
import a.b.a.t0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;

/* compiled from: MaterialResources.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class a {
    private a() {
    }

    @h0
    public static ColorStateList a(Context context, TypedArray typedArray, @t0 int i2) {
        int resourceId;
        ColorStateList b2;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (b2 = a.b.w.c.a.a.b(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : b2;
    }

    @h0
    public static Drawable b(Context context, TypedArray typedArray, @t0 int i2) {
        int resourceId;
        Drawable c2;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (c2 = a.b.w.c.a.a.c(context, resourceId)) == null) ? typedArray.getDrawable(i2) : c2;
    }

    @h0
    public static b c(Context context, TypedArray typedArray, @t0 int i2) {
        int resourceId;
        if (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0) {
            return null;
        }
        return new b(context, resourceId);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @t0
    public static int a(TypedArray typedArray, @t0 int i2, @t0 int i3) {
        return typedArray.hasValue(i2) ? i2 : i3;
    }
}
