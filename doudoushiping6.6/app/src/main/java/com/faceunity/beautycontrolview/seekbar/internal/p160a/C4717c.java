package com.faceunity.beautycontrolview.seekbar.internal.p160a;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.TextView;
import com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b;

@TargetApi(21)
/* renamed from: com.faceunity.beautycontrolview.seekbar.internal.a.c */
/* loaded from: classes4.dex */
class C4717c {
    C4717c() {
    }

    /* renamed from: a */
    public static void m54963a(View view, final C4721b bVar) {
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.faceunity.beautycontrolview.seekbar.internal.a.c.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                outline.setConvexPath(C4721b.this.m54948a());
            }
        });
    }

    /* renamed from: a */
    public static Drawable m54966a(ColorStateList colorStateList) {
        return new RippleDrawable(colorStateList, null, null);
    }

    /* renamed from: a */
    public static void m54964a(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* renamed from: a */
    public static void m54961a(TextView textView, int i) {
        textView.setTextDirection(i);
    }

    /* renamed from: a */
    public static boolean m54962a(ViewParent viewParent) {
        while (viewParent != null && (viewParent instanceof ViewGroup)) {
            if (((ViewGroup) viewParent).shouldDelayChildPressedState()) {
                return true;
            }
            viewParent = viewParent.getParent();
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m54965a(View view) {
        return view.isHardwareAccelerated();
    }
}
