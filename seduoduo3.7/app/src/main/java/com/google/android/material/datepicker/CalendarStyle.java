package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.google.android.material.C3162R;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;

/* loaded from: classes.dex */
public final class CalendarStyle {
    @NonNull

    /* renamed from: a */
    public final CalendarItemStyle f22666a;
    @NonNull

    /* renamed from: b */
    public final CalendarItemStyle f22667b;
    @NonNull

    /* renamed from: c */
    public final CalendarItemStyle f22668c;
    @NonNull

    /* renamed from: d */
    public final CalendarItemStyle f22669d;
    @NonNull

    /* renamed from: e */
    public final CalendarItemStyle f22670e;
    @NonNull

    /* renamed from: f */
    public final CalendarItemStyle f22671f;
    @NonNull

    /* renamed from: g */
    public final CalendarItemStyle f22672g;
    @NonNull

    /* renamed from: h */
    public final Paint f22673h = new Paint();

    public CalendarStyle(@NonNull Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(MaterialAttributes.m20260a(context, C3162R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), C3162R.styleable.MaterialCalendar);
        this.f22666a = CalendarItemStyle.m21037a(context, obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialCalendar_dayStyle, 0));
        this.f22672g = CalendarItemStyle.m21037a(context, obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialCalendar_dayInvalidStyle, 0));
        this.f22667b = CalendarItemStyle.m21037a(context, obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialCalendar_daySelectedStyle, 0));
        this.f22668c = CalendarItemStyle.m21037a(context, obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList a = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.MaterialCalendar_rangeFillColor);
        this.f22669d = CalendarItemStyle.m21037a(context, obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialCalendar_yearStyle, 0));
        this.f22670e = CalendarItemStyle.m21037a(context, obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialCalendar_yearSelectedStyle, 0));
        this.f22671f = CalendarItemStyle.m21037a(context, obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialCalendar_yearTodayStyle, 0));
        this.f22673h.setColor(a.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
