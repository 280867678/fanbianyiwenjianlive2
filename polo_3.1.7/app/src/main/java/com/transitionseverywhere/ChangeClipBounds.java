package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import e.v.g.k;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeClipBounds extends Transition {
    public static final Property<View, Rect> I;

    /* loaded from: classes2.dex */
    public static class a extends Property<View, Rect> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public void set(View view, Rect rect) {
            k.a(view, rect);
        }

        /* renamed from: a */
        public Rect get(View view) {
            return k.a(view);
        }
    }

    static {
        new String[]{android.support.transition.ChangeClipBounds.PROPNAME_CLIP};
        if (Build.VERSION.SDK_INT >= 14) {
            I = new a(Rect.class, "clipBounds");
        } else {
            I = null;
        }
    }
}
