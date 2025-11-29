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
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2539j;

/* renamed from: com.google.android.material.datepicker.g */
/* loaded from: classes.dex */
class C4764g extends BaseAdapter {

    /* renamed from: a */
    private static final int f18570a;

    /* renamed from: b */
    private final Calendar f18571b;

    /* renamed from: c */
    private final int f18572c;

    /* renamed from: d */
    private final int f18573d;

    static {
        f18570a = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C4764g() {
        Calendar m21291k = C4777p.m21291k();
        this.f18571b = m21291k;
        this.f18572c = m21291k.getMaximum(7);
        this.f18573d = m21291k.getFirstDayOfWeek();
    }

    /* renamed from: b */
    private int m21237b(int i) {
        int i2 = i + this.f18573d;
        int i3 = this.f18572c;
        return i2 > i3 ? i2 - i3 : i2;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public Integer getItem(int i) {
        if (i >= this.f18572c) {
            return null;
        }
        return Integer.valueOf(m21237b(i));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f18572c;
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
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2537h.f11100w, viewGroup, false);
        }
        this.f18571b.set(7, m21237b(i));
        textView.setText(this.f18571b.getDisplayName(7, f18570a, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(C2539j.f11132x), this.f18571b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
