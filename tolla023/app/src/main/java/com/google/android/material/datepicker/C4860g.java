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
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2581j;

/* renamed from: com.google.android.material.datepicker.g */
/* loaded from: classes.dex */
class C4860g extends BaseAdapter {

    /* renamed from: a */
    private static final int f18756a;

    /* renamed from: b */
    private final Calendar f18757b;

    /* renamed from: c */
    private final int f18758c;

    /* renamed from: d */
    private final int f18759d;

    static {
        f18756a = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C4860g() {
        Calendar m10580k = C4873p.m10580k();
        this.f18757b = m10580k;
        this.f18758c = m10580k.getMaximum(7);
        this.f18759d = m10580k.getFirstDayOfWeek();
    }

    /* renamed from: b */
    private int m10632b(int i) {
        int i2 = i + this.f18759d;
        int i3 = this.f18758c;
        return i2 > i3 ? i2 - i3 : i2;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public Integer getItem(int i) {
        if (i >= this.f18758c) {
            return null;
        }
        return Integer.valueOf(m10632b(i));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f18758c;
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
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2579h.f11134w, viewGroup, false);
        }
        this.f18757b.set(7, m10632b(i));
        textView.setText(this.f18757b.getDisplayName(7, f18756a, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(C2581j.f11166x), this.f18757b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
