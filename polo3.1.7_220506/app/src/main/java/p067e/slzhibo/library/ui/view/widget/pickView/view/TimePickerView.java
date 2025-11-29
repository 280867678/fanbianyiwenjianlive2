package p067e.slzhibo.library.ui.view.widget.pickView.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import java.text.ParseException;
import java.util.Calendar;
import p067e.slzhibo.library.ui.view.widget.pickView.configure.PickerOptions;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.CustomListener;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.ISelectTimeCallback;

/* renamed from: e.t.a.h.f.k.x.h.c */
/* loaded from: classes2.dex */
public class TimePickerView extends BasePickerView implements View.OnClickListener {

    /* renamed from: r */
    public WheelTime f19856r;

    /* compiled from: TimePickerView.java */
    /* renamed from: e.t.a.h.f.k.x.h.c$a */
    /* loaded from: classes2.dex */
    public class C5926a implements ISelectTimeCallback {
        public C5926a() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.ISelectTimeCallback
        /* renamed from: a */
        public void mo1886a() {
            try {
                TimePickerView.this.f19837f.f19782d.m1938a(WheelTime.f19872t.parse(TimePickerView.this.f19856r.m1845b()));
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    public TimePickerView(PickerOptions aVar) {
        super(aVar.f19766Q);
        this.f19837f = aVar;
        m1896a(aVar.f19766Q);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p422h.BasePickerView
    /* renamed from: k */
    public boolean mo1892k() {
        return this.f19837f.f19791h0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            m1890q();
        } else if (str.equals("cancel") && (onClickListener = this.f19837f.f19780c) != null) {
            onClickListener.onClick(view);
        }
        m1917b();
    }

    /* renamed from: p */
    public final void m1891p() {
        PickerOptions aVar = this.f19837f;
        if (aVar.f19811v == null || aVar.f19812w == null) {
            PickerOptions aVar2 = this.f19837f;
            Calendar calendar = aVar2.f19811v;
            if (calendar != null) {
                aVar2.f19810u = calendar;
                return;
            }
            Calendar calendar2 = aVar2.f19812w;
            if (calendar2 != null) {
                aVar2.f19810u = calendar2;
                return;
            }
            return;
        }
        Calendar calendar3 = aVar.f19810u;
        if (calendar3 == null || calendar3.getTimeInMillis() < this.f19837f.f19811v.getTimeInMillis() || this.f19837f.f19810u.getTimeInMillis() > this.f19837f.f19812w.getTimeInMillis()) {
            PickerOptions aVar3 = this.f19837f;
            aVar3.f19810u = aVar3.f19811v;
        }
    }

    /* renamed from: q */
    public void m1890q() {
        if (this.f19837f.f19778b != null) {
            try {
                this.f19837f.f19778b.mo1937a(WheelTime.f19872t.parse(this.f19856r.m1845b()), this.f19845n);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: r */
    public final void m1889r() {
        WheelTime eVar = this.f19856r;
        PickerOptions aVar = this.f19837f;
        eVar.m1847a(aVar.f19811v, aVar.f19812w);
        m1891p();
    }

    /* renamed from: s */
    public final void m1888s() {
        this.f19856r.m1835d(this.f19837f.f19813x);
        this.f19856r.m1844b(this.f19837f.f19814y);
    }

    /* renamed from: t */
    public final void m1887t() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Calendar instance = Calendar.getInstance();
        Calendar calendar = this.f19837f.f19810u;
        if (calendar == null) {
            instance.setTimeInMillis(System.currentTimeMillis());
            i5 = instance.get(1);
            i = instance.get(2);
            i2 = instance.get(5);
            i3 = instance.get(11);
            i4 = instance.get(12);
            i6 = instance.get(13);
        } else {
            i5 = calendar.get(1);
            i = this.f19837f.f19810u.get(2);
            i2 = this.f19837f.f19810u.get(5);
            i3 = this.f19837f.f19810u.get(11);
            i4 = this.f19837f.f19810u.get(12);
            i6 = this.f19837f.f19810u.get(13);
        }
        this.f19856r.m1857a(i5, i, i2, i3, i4, i6);
    }

    /* renamed from: a */
    public final void m1896a(Context context) {
        m1904m();
        m1906j();
        m1908h();
        CustomListener aVar = this.f19837f.f19786f;
        if (aVar == null) {
            LayoutInflater.from(context).inflate(R$layout.fq_pickerview_time, this.f19834c);
            TextView textView = (TextView) m1922a(R$id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) m1922a(R$id.rv_topbar);
            Button button = (Button) m1922a(R$id.btnSubmit);
            Button button2 = (Button) m1922a(R$id.btnCancel);
            button.setTag("submit");
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            button.setText(TextUtils.isEmpty(this.f19837f.f19767R) ? context.getResources().getString(R$string.fq_btn_sure) : this.f19837f.f19767R);
            button2.setText(TextUtils.isEmpty(this.f19837f.f19768S) ? context.getResources().getString(R$string.fq_btn_cancel) : this.f19837f.f19768S);
            textView.setText(TextUtils.isEmpty(this.f19837f.f19769T) ? "" : this.f19837f.f19769T);
            button.setTextColor(this.f19837f.f19770U);
            button2.setTextColor(this.f19837f.f19771V);
            textView.setTextColor(this.f19837f.f19772W);
            relativeLayout.setBackgroundColor(this.f19837f.f19774Y);
            button.setTextSize(this.f19837f.f19775Z);
            button2.setTextSize(this.f19837f.f19775Z);
            textView.setTextSize(this.f19837f.f19777a0);
        } else {
            aVar.m1943a(LayoutInflater.from(context).inflate(this.f19837f.f19763N, this.f19834c));
        }
        LinearLayout linearLayout = (LinearLayout) m1922a(R$id.timepicker);
        linearLayout.setBackgroundColor(this.f19837f.f19773X);
        m1895a(linearLayout);
    }

    /* renamed from: a */
    public final void m1895a(LinearLayout linearLayout) {
        int i;
        PickerOptions aVar = this.f19837f;
        this.f19856r = new WheelTime(linearLayout, aVar.f19809t, aVar.f19765P, aVar.f19779b0);
        if (this.f19837f.f19782d != null) {
            this.f19856r.m1852a(new C5926a());
        }
        this.f19856r.m1833d(this.f19837f.f19750A);
        PickerOptions aVar2 = this.f19837f;
        int i2 = aVar2.f19813x;
        if (!(i2 == 0 || (i = aVar2.f19814y) == 0 || i2 > i)) {
            m1888s();
        }
        PickerOptions aVar3 = this.f19837f;
        Calendar calendar = aVar3.f19811v;
        if (calendar == null || aVar3.f19812w == null) {
            PickerOptions aVar4 = this.f19837f;
            Calendar calendar2 = aVar4.f19811v;
            if (calendar2 == null) {
                Calendar calendar3 = aVar4.f19812w;
                if (calendar3 == null) {
                    m1889r();
                } else if (calendar3.get(1) <= 2100) {
                    m1889r();
                } else {
                    throw new IllegalArgumentException("The endDate should not be later than 2100");
                }
            } else if (calendar2.get(1) >= 1900) {
                m1889r();
            } else {
                throw new IllegalArgumentException("The startDate can not as early as 1900");
            }
        } else if (calendar.getTimeInMillis() <= this.f19837f.f19812w.getTimeInMillis()) {
            m1889r();
        } else {
            throw new IllegalArgumentException("startDate can't be later than endDate");
        }
        m1887t();
        WheelTime eVar = this.f19856r;
        PickerOptions aVar5 = this.f19837f;
        eVar.m1848a(aVar5.f19751B, aVar5.f19752C, aVar5.f19753D, aVar5.f19754E, aVar5.f19755F, aVar5.f19756G);
        WheelTime eVar2 = this.f19856r;
        PickerOptions aVar6 = this.f19837f;
        eVar2.m1838c(aVar6.f19757H, aVar6.f19758I, aVar6.f19759J, aVar6.f19760K, aVar6.f19761L, aVar6.f19762M);
        this.f19856r.m1839c(this.f19837f.f19801m0);
        this.f19856r.m1841b(this.f19837f.f19803n0);
        m1914b(this.f19837f.f19793i0);
        this.f19856r.m1836c(this.f19837f.f19815z);
        this.f19856r.m1858a(this.f19837f.f19785e0);
        this.f19856r.m1854a(this.f19837f.f19799l0);
        this.f19856r.m1859a(this.f19837f.f19789g0);
        this.f19856r.m1830f(this.f19837f.f19781c0);
        this.f19856r.m1832e(this.f19837f.f19783d0);
        this.f19856r.m1846a(this.f19837f.f19795j0);
    }

    /* renamed from: a */
    public void m1893a(Calendar calendar) {
        this.f19837f.f19810u = calendar;
        m1887t();
    }
}
