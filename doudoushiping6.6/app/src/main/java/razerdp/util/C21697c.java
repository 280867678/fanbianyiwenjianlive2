package razerdp.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.List;
import razerdp.basepopup.C21649d;

/* renamed from: razerdp.util.c */
/* loaded from: classes.dex */
public class C21697c {
    /* renamed from: a */
    public static boolean m471a(Drawable drawable) {
        return drawable == null || ((drawable instanceof ColorDrawable) && ((ColorDrawable) drawable).getColor() == 0);
    }

    /* renamed from: a */
    public static View m470a(View view) {
        if (view == null) {
            return view;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        return view;
    }

    /* renamed from: a */
    public static boolean m469a(List<?> list) {
        return list == null || list.size() <= 0;
    }

    /* renamed from: a */
    public static Activity m472a(Context context, int i) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        int i2 = 0;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (i2 > i) {
                return C21649d.m671c().m680a();
            }
            context = ((ContextWrapper) context).getBaseContext();
            i2++;
        }
        return C21649d.m671c().m680a();
    }

    /* renamed from: a */
    public static float m475a(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    /* renamed from: a */
    public static double m476a(double d, double d2, double d3) {
        return Math.max(d2, Math.min(d, d3));
    }

    /* renamed from: a */
    public static int m474a(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    /* renamed from: a */
    public static long m473a(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
    }
}
