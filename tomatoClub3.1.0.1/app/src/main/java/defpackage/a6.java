package defpackage;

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

/* compiled from: SeekBarCompatDontCrash.java */
@TargetApi(21)
/* renamed from: a6  reason: default package */
/* loaded from: classes.dex */
class a6 {

    /* compiled from: SeekBarCompatDontCrash.java */
    /* renamed from: a6$a */
    /* loaded from: classes.dex */
    static class a extends ViewOutlineProvider {
        final /* synthetic */ c6 a;

        a(c6 c6Var) {
            this.a = c6Var;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setConvexPath(this.a.c());
        }
    }

    public static void a(View view, c6 c6Var) {
        view.setOutlineProvider(new a(c6Var));
    }

    public static Drawable a(ColorStateList colorStateList) {
        return new RippleDrawable(colorStateList, null, null);
    }

    public static void a(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void a(TextView textView, int i) {
        textView.setTextDirection(i);
    }

    public static boolean a(ViewParent viewParent) {
        while (viewParent != null && (viewParent instanceof ViewGroup)) {
            if (((ViewGroup) viewParent).shouldDelayChildPressedState()) {
                return true;
            }
            viewParent = viewParent.getParent();
        }
        return false;
    }

    public static boolean a(View view) {
        return view.isHardwareAccelerated();
    }
}
