package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.annotation.NonNull;
import android.view.Window;
import android.widget.CalendarView;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p132a.AbsDialog;

/* renamed from: e.c.a.f.b0 */
/* loaded from: classes.dex */
public class DatePickerDialog extends AbsDialog {

    /* renamed from: b */
    public CalendarView f12730b;

    /* renamed from: c */
    public AbstractC4121a f12731c;

    /* compiled from: DatePickerDialog.java */
    /* renamed from: e.c.a.f.b0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4121a {
        /* renamed from: a */
        void mo9939a(String str);
    }

    public DatePickerDialog(@NonNull Context context) {
        this(context, R.style.TopSlideDialog);
    }

    /* renamed from: a */
    public /* synthetic */ void m9940a(CalendarView calendarView, int i, int i2, int i3) {
        AbstractC4121a aVar = this.f12731c;
        if (aVar != null) {
            aVar.mo9939a(String.format("%s-%s-%s", String.valueOf(i), String.valueOf(i2 + 1), String.valueOf(i3)));
        }
        dismiss();
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        if (window != null && window.getAttributes() != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            this.f12730b = (CalendarView) window.findViewById(R.id.calendarView);
            this.f12730b.setOnDateChangeListener(new CalendarView.OnDateChangeListener() { // from class: e.c.a.f.f
                @Override // android.widget.CalendarView.OnDateChangeListener
                public final void onSelectedDayChange(CalendarView calendarView, int i, int i2, int i3) {
                    DatePickerDialog.this.m9940a(calendarView, i, i2, i3);
                }
            });
        }
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: c */
    public int mo9242c() {
        return 48;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_date_picker;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: e */
    public int mo9240e() {
        return -2;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: f */
    public int mo9239f() {
        return -1;
    }

    public void setOnPickerListener(AbstractC4121a aVar) {
        this.f12731c = aVar;
    }

    public DatePickerDialog(@NonNull Context context, int i) {
        super(context, i);
    }
}
