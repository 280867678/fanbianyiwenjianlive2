package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import p067e.p471v.p472g.ViewUtils;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeClipBounds extends Transition {

    /* renamed from: I */
    public static final Property<View, Rect> f11574I;

    /* renamed from: com.transitionseverywhere.ChangeClipBounds$a */
    /* loaded from: classes2.dex */
    public static class C3855a extends Property<View, Rect> {
        public C3855a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public void set(View view, Rect rect) {
            ViewUtils.m860a(view, rect);
        }

        /* renamed from: a */
        public Rect get(View view) {
            return ViewUtils.m864a(view);
        }
    }

    static {
        new String[]{android.support.transition.ChangeClipBounds.PROPNAME_CLIP};
        if (Build.VERSION.SDK_INT >= 14) {
            f11574I = new C3855a(Rect.class, "clipBounds");
        } else {
            f11574I = null;
        }
    }
}
