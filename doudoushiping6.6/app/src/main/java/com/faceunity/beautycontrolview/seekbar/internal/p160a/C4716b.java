package com.faceunity.beautycontrolview.seekbar.internal.p160a;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import com.faceunity.beautycontrolview.seekbar.internal.p161b.C4719a;
import com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b;

/* renamed from: com.faceunity.beautycontrolview.seekbar.internal.a.b */
/* loaded from: classes4.dex */
public class C4716b {
    /* renamed from: a */
    public static void m54969a(View view, C4721b bVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            C4717c.m54963a(view, bVar);
        }
    }

    /* renamed from: a */
    public static Drawable m54974a(ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            return C4717c.m54966a(colorStateList);
        }
        return new C4719a(colorStateList);
    }

    /* renamed from: a */
    public static void m54972a(@AbstractC0208af Drawable drawable, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            ((RippleDrawable) drawable).setColor(colorStateList);
        } else {
            ((C4719a) drawable).m54956a(colorStateList);
        }
    }

    /* renamed from: a */
    public static void m54973a(Drawable drawable, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 21) {
            int i5 = (i3 - i) / 8;
            DrawableCompat.setHotspotBounds(drawable, i + i5, i2 + i5, i3 - i5, i4 - i5);
            return;
        }
        drawable.setBounds(i, i2, i3, i4);
    }

    /* renamed from: a */
    public static void m54970a(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            C4717c.m54964a(view, drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: a */
    public static void m54967a(TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            C4717c.m54961a(textView, i);
        }
    }

    /* renamed from: a */
    public static boolean m54968a(ViewParent viewParent) {
        if (Build.VERSION.SDK_INT >= 14) {
            return C4717c.m54962a(viewParent);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m54971a(View view) {
        if (Build.VERSION.SDK_INT >= 11) {
            return C4717c.m54965a(view);
        }
        return false;
    }
}
