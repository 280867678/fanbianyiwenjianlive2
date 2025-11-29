package e.c.a.f;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.annotation.NonNull;
import android.view.Window;
import android.widget.CalendarView;
import me.pzyhe.gdlrup.R;

/* compiled from: DatePickerDialog.java */
/* loaded from: classes.dex */
public class b0 extends e.f.a.a.a {

    /* renamed from: b  reason: collision with root package name */
    public CalendarView f8322b;

    /* renamed from: c  reason: collision with root package name */
    public a f8323c;

    /* compiled from: DatePickerDialog.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(String str);
    }

    public b0(@NonNull Context context) {
        this(context, R.style.TopSlideDialog);
    }

    public /* synthetic */ void a(CalendarView calendarView, int i2, int i3, int i4) {
        a aVar = this.f8323c;
        if (aVar != null) {
            aVar.a(String.format("%s-%s-%s", String.valueOf(i2), String.valueOf(i3 + 1), String.valueOf(i4)));
        }
        dismiss();
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        if (window != null && window.getAttributes() != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            this.f8322b = (CalendarView) window.findViewById(R.id.calendarView);
            this.f8322b.setOnDateChangeListener(new CalendarView.OnDateChangeListener() { // from class: e.c.a.f.f
                @Override // android.widget.CalendarView.OnDateChangeListener
                public final void onSelectedDayChange(CalendarView calendarView, int i2, int i3, int i4) {
                    b0.this.a(calendarView, i2, i3, i4);
                }
            });
        }
    }

    @Override // e.f.a.a.a
    public int c() {
        return 48;
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_date_picker;
    }

    @Override // e.f.a.a.a
    public int e() {
        return -2;
    }

    @Override // e.f.a.a.a
    public int f() {
        return -1;
    }

    public void setOnPickerListener(a aVar) {
        this.f8323c = aVar;
    }

    public b0(@NonNull Context context, int i2) {
        super(context, i2);
    }
}
