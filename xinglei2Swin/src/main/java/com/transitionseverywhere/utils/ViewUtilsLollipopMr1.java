package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;

@TargetApi(22)
class ViewUtilsLollipopMr1 extends ViewUtilsLollipop {
    private static final Property<View, PointF> BOTTOM_RIGHT_PROPERTY = getChangeBoundsProperty("BOTTOM_RIGHT_ONLY_PROPERTY");
    private static final Property<View, PointF> POSITION_PROPERTY = getChangeBoundsProperty("POSITION_PROPERTY");
    private static final PointF TEMP_POINT_F = new PointF();

    ViewUtilsLollipopMr1() {
    }

    private static android.util.Property<android.view.View, android.graphics.PointF> getChangeBoundsProperty(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.transition.ChangeBounds.class;
        r2 = com.transitionseverywhere.utils.ReflectionUtils.getPrivateField(r0, r2);
        r0 = 0;
        r2 = com.transitionseverywhere.utils.ReflectionUtils.getFieldValue(r0, r0, r2);
        r1 = r2 instanceof android.util.Property;
        if (r1 == 0) goto L_0x001c;
    L_0x000f:
        r2 = (android.util.Property) r2;
        r1 = new android.graphics.PointF;	 Catch:{ NullPointerException -> 0x001b, Exception -> 0x001a }
        r1.<init>();	 Catch:{ NullPointerException -> 0x001b, Exception -> 0x001a }
        r2.set(r0, r1);	 Catch:{ NullPointerException -> 0x001b, Exception -> 0x001a }
        goto L_0x001b;
    L_0x001a:
        r2 = r0;
    L_0x001b:
        return r2;
    L_0x001c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.utils.ViewUtilsLollipopMr1.getChangeBoundsProperty(java.lang.String):android.util.Property<android.view.View, android.graphics.PointF>");
    }

    public void setLeftTopRightBottom(View view, int i, int i2, int i3, int i4) {
        if (POSITION_PROPERTY == null || BOTTOM_RIGHT_PROPERTY == null) {
            super.setLeftTopRightBottom(view, i, i2, i3, i4);
            return;
        }
        TEMP_POINT_F.set((float) i, (float) i2);
        POSITION_PROPERTY.set(view, TEMP_POINT_F);
        TEMP_POINT_F.set((float) i3, (float) i4);
        BOTTOM_RIGHT_PROPERTY.set(view, TEMP_POINT_F);
    }
}
