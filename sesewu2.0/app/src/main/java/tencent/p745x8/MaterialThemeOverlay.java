package tencent.p745x8;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.qq.ssw6.R;
import tencent.p426n.ContextThemeWrapper;

/* renamed from: tencent.x8.a */
/* loaded from: classes.dex */
public class MaterialThemeOverlay {

    /* renamed from: a */
    public static final int[] f25350a = {16842752, R.attr.theme};

    /* renamed from: b */
    public static final int[] f25351b = {R.attr.materialThemeOverlay};

    /* renamed from: a */
    public static Context m1260a(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f25351b, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        boolean z = (context instanceof ContextThemeWrapper) && ((ContextThemeWrapper) context).f14077a == resourceId;
        if (resourceId == 0 || z) {
            return context;
        }
        ContextThemeWrapper cVar = new ContextThemeWrapper(context, resourceId);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f25350a);
        int resourceId2 = obtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = obtainStyledAttributes2.getResourceId(1, 0);
        obtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            cVar.getTheme().applyStyle(resourceId2, true);
        }
        return cVar;
    }
}
