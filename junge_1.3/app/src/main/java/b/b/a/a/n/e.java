package b.b.a.a.n;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.junge.algorithmAide.R;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes.dex */
public class e extends BaseAdapter {

    /* renamed from: e  reason: collision with root package name */
    public static final int f2160e;

    /* renamed from: b  reason: collision with root package name */
    public final Calendar f2161b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2162c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2163d;

    static {
        f2160e = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public e() {
        Calendar d2 = w.d();
        this.f2161b = d2;
        this.f2162c = d2.getMaximum(7);
        this.f2163d = d2.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2162c;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        int i2 = this.f2162c;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.f2163d;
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
        Calendar calendar = this.f2161b;
        int i2 = i + this.f2163d;
        int i3 = this.f2162c;
        if (i2 > i3) {
            i2 -= i3;
        }
        calendar.set(7, i2);
        textView.setText(this.f2161b.getDisplayName(7, f2160e, Locale.getDefault()));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), this.f2161b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
