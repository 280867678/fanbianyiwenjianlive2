package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.C3162R;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes.dex */
public class DaysOfWeekAdapter extends BaseAdapter {

    /* renamed from: a */
    public static final int f22688a;
    @NonNull

    /* renamed from: b */
    public final Calendar f22689b = UtcDates.m20882f();

    /* renamed from: c */
    public final int f22690c = this.f22689b.getMaximum(7);

    /* renamed from: d */
    public final int f22691d = this.f22689b.getFirstDayOfWeek();

    static {
        f22688a = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    /* renamed from: a */
    public final int m21011a(int i) {
        int i2 = i + this.f22691d;
        int i3 = this.f22690c;
        return i2 > i3 ? i2 - i3 : i2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f22690c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @Nullable
    @SuppressLint({"WrongConstant"})
    public View getView(int i, @Nullable View view, @NonNull ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C3162R.C3168layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.f22689b.set(7, m21011a(i));
        textView.setText(this.f22689b.getDisplayName(7, f22688a, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(C3162R.string.mtrl_picker_day_of_week_column_header), this.f22689b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    @Override // android.widget.Adapter
    @Nullable
    public Integer getItem(int i) {
        if (i >= this.f22690c) {
            return null;
        }
        return Integer.valueOf(m21011a(i));
    }
}
