package com.applandeo.materialcalendarview.p097c;

import android.graphics.drawable.Drawable;
import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import com.applandeo.materialcalendarview.C3232R;

/* renamed from: com.applandeo.materialcalendarview.c.a */
/* loaded from: classes2.dex */
public final class C3257a {
    /* renamed from: a */
    public static void m61206a(View view, int i) {
        if (i != 0) {
            ((TextView) view.findViewById(C3232R.C3235id.mondayLabel)).setTextColor(i);
            ((TextView) view.findViewById(C3232R.C3235id.tuesdayLabel)).setTextColor(i);
            ((TextView) view.findViewById(C3232R.C3235id.wednesdayLabel)).setTextColor(i);
            ((TextView) view.findViewById(C3232R.C3235id.thursdayLabel)).setTextColor(i);
            ((TextView) view.findViewById(C3232R.C3235id.fridayLabel)).setTextColor(i);
            ((TextView) view.findViewById(C3232R.C3235id.saturdayLabel)).setTextColor(i);
            ((TextView) view.findViewById(C3232R.C3235id.sundayLabel)).setTextColor(i);
        }
    }

    /* renamed from: b */
    public static void m61204b(View view, int i) {
        if (i != 0) {
            ((ConstraintLayout) view.findViewById(C3232R.C3235id.calendarHeader)).setBackgroundColor(i);
        }
    }

    /* renamed from: c */
    public static void m61202c(View view, int i) {
        if (i != 0) {
            ((TextView) view.findViewById(C3232R.C3235id.currentDateLabel)).setTextColor(i);
        }
    }

    /* renamed from: d */
    public static void m61201d(View view, int i) {
        if (i != 0) {
            view.findViewById(C3232R.C3235id.abbreviationsBar).setBackgroundColor(i);
        }
    }

    /* renamed from: e */
    public static void m61200e(View view, int i) {
        if (i != 0) {
            view.findViewById(C3232R.C3235id.calendarViewPager).setBackgroundColor(i);
        }
    }

    private C3257a() {
    }

    /* renamed from: a */
    public static void m61205a(View view, Drawable drawable) {
        if (drawable != null) {
            ((ImageButton) view.findViewById(C3232R.C3235id.previousButton)).setImageDrawable(drawable);
        }
    }

    /* renamed from: b */
    public static void m61203b(View view, Drawable drawable) {
        if (drawable != null) {
            ((ImageButton) view.findViewById(C3232R.C3235id.forwardButton)).setImageDrawable(drawable);
        }
    }
}
