package com.applandeo.materialcalendarview.p097c;

import android.graphics.PorterDuff;
import android.widget.TextView;
import com.applandeo.materialcalendarview.C3232R;
import java.util.Calendar;

/* renamed from: com.applandeo.materialcalendarview.c.e */
/* loaded from: classes2.dex */
public class C3261e {
    /* renamed from: a */
    public static void m61140a(TextView textView, int i, int i2, int i3) {
        if (textView != null) {
            textView.setTypeface(null, i2);
            textView.setTextColor(i);
            textView.setBackgroundResource(i3);
        }
    }

    /* renamed from: a */
    public static void m61139a(TextView textView, C3258b bVar) {
        m61140a(textView, bVar.m61199A(), 0, C3232R.C3234drawable.background_color_circle_selector);
        textView.getBackground().setColorFilter(bVar.m61175h(), PorterDuff.Mode.MULTIPLY);
    }

    /* renamed from: a */
    public static void m61138a(Calendar calendar, Calendar calendar2, TextView textView, C3258b bVar) {
        if (calendar2.equals(calendar)) {
            m61140a(textView, bVar.m61173i(), 1, C3232R.C3234drawable.background_transparent);
        } else {
            m61140a(textView, bVar.m61150z(), 0, C3232R.C3234drawable.background_transparent);
        }
    }
}
