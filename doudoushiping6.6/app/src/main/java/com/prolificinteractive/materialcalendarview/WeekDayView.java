package com.prolificinteractive.materialcalendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.support.p022v7.widget.AppCompatTextView;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11340h;
import java.util.Calendar;

@AbstractC11350i
@SuppressLint({"ViewConstructor"})
/* loaded from: classes4.dex */
class WeekDayView extends AppCompatTextView {

    /* renamed from: a */
    private AbstractC11340h f38839a = AbstractC11340h.f38850a;

    /* renamed from: b */
    private int f38840b;

    public WeekDayView(Context context, int i) {
        super(context);
        setGravity(17);
        if (Build.VERSION.SDK_INT >= 17) {
            setTextAlignment(4);
        }
        m33836a(i);
    }

    /* renamed from: a */
    public void m33835a(AbstractC11340h hVar) {
        if (hVar == null) {
            hVar = AbstractC11340h.f38850a;
        }
        this.f38839a = hVar;
        m33836a(this.f38840b);
    }

    /* renamed from: a */
    public void m33836a(int i) {
        this.f38840b = i;
        setText(this.f38839a.mo33824a(i));
    }

    /* renamed from: a */
    public void m33834a(Calendar calendar) {
        m33836a(C11344d.m33790e(calendar));
    }
}
