package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2557j;

/* renamed from: com.google.android.material.datepicker.g */
/* loaded from: classes.dex */
class C4787g extends BaseAdapter {

    /* renamed from: a */
    private static final int f18583a;

    /* renamed from: b */
    private final Calendar f18584b;

    /* renamed from: c */
    private final int f18585c;

    /* renamed from: d */
    private final int f18586d;

    static {
        f18583a = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C4787g() {
        Calendar m9670k = C4800p.m9670k();
        this.f18584b = m9670k;
        this.f18585c = m9670k.getMaximum(7);
        this.f18586d = m9670k.getFirstDayOfWeek();
    }

    /* renamed from: b */
    private int m9722b(int i) {
        int i2 = i + this.f18586d;
        int i3 = this.f18585c;
        return i2 > i3 ? i2 - i3 : i2;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public Integer getItem(int i) {
        if (i >= this.f18585c) {
            return null;
        }
        return Integer.valueOf(m9722b(i));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f18585c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2555h.f11106w, viewGroup, false);
        }
        this.f18584b.set(7, m9722b(i));
        textView.setText(this.f18584b.getDisplayName(7, f18583a, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(C2557j.f11138x), this.f18584b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
