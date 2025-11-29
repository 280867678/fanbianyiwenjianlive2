package tencent.p187f8;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.qq.ssw6.R;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: tencent.f8.f */
/* loaded from: classes.dex */
public class DaysOfWeekAdapter extends BaseAdapter {

    /* renamed from: a */
    public final Calendar f9070a;

    /* renamed from: b */
    public final int f9071b;

    /* renamed from: c */
    public final int f9072c;

    public DaysOfWeekAdapter() {
        Calendar e = UtcDates.m8650e();
        this.f9070a = e;
        this.f9071b = e.getMaximum(7);
        this.f9072c = e.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f9071b;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        int i2 = this.f9071b;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.f9072c;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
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
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        Calendar calendar = this.f9070a;
        int i2 = i + this.f9072c;
        int i3 = this.f9071b;
        if (i2 > i3) {
            i2 -= i3;
        }
        calendar.set(7, i2);
        textView.setText(this.f9070a.getDisplayName(7, 4, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), this.f9070a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
