package e.t.a.h.f.k.x.h;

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

/* compiled from: TimePickerView.java */
/* loaded from: classes2.dex */
public class c extends e.t.a.h.f.k.x.h.a implements View.OnClickListener {
    public e r;

    /* compiled from: TimePickerView.java */
    /* loaded from: classes2.dex */
    public class a implements e.t.a.h.f.k.x.d.c {
        public a() {
        }

        @Override // e.t.a.h.f.k.x.d.c
        public void a() {
            try {
                c.this.f13699f.f13672d.a(e.t.parse(c.this.r.b()));
            } catch (ParseException e2) {
                e2.printStackTrace();
            }
        }
    }

    public c(e.t.a.h.f.k.x.c.a aVar) {
        super(aVar.Q);
        this.f13699f = aVar;
        a(aVar.Q);
    }

    @Override // e.t.a.h.f.k.x.h.a
    public boolean k() {
        return this.f13699f.h0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            q();
        } else if (str.equals("cancel") && (onClickListener = this.f13699f.f13671c) != null) {
            onClickListener.onClick(view);
        }
        b();
    }

    public final void p() {
        e.t.a.h.f.k.x.c.a aVar = this.f13699f;
        if (aVar.v == null || aVar.w == null) {
            e.t.a.h.f.k.x.c.a aVar2 = this.f13699f;
            Calendar calendar = aVar2.v;
            if (calendar != null) {
                aVar2.u = calendar;
                return;
            }
            Calendar calendar2 = aVar2.w;
            if (calendar2 != null) {
                aVar2.u = calendar2;
                return;
            }
            return;
        }
        Calendar calendar3 = aVar.u;
        if (calendar3 == null || calendar3.getTimeInMillis() < this.f13699f.v.getTimeInMillis() || this.f13699f.u.getTimeInMillis() > this.f13699f.w.getTimeInMillis()) {
            e.t.a.h.f.k.x.c.a aVar3 = this.f13699f;
            aVar3.u = aVar3.v;
        }
    }

    public void q() {
        if (this.f13699f.f13670b != null) {
            try {
                this.f13699f.f13670b.a(e.t.parse(this.r.b()), this.n);
            } catch (ParseException e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void r() {
        e eVar = this.r;
        e.t.a.h.f.k.x.c.a aVar = this.f13699f;
        eVar.a(aVar.v, aVar.w);
        p();
    }

    public final void s() {
        this.r.d(this.f13699f.x);
        this.r.b(this.f13699f.y);
    }

    public final void t() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Calendar instance = Calendar.getInstance();
        Calendar calendar = this.f13699f.u;
        if (calendar == null) {
            instance.setTimeInMillis(System.currentTimeMillis());
            i6 = instance.get(1);
            i2 = instance.get(2);
            i3 = instance.get(5);
            i4 = instance.get(11);
            i5 = instance.get(12);
            i7 = instance.get(13);
        } else {
            i6 = calendar.get(1);
            i2 = this.f13699f.u.get(2);
            i3 = this.f13699f.u.get(5);
            i4 = this.f13699f.u.get(11);
            i5 = this.f13699f.u.get(12);
            i7 = this.f13699f.u.get(13);
        }
        this.r.a(i6, i2, i3, i4, i5, i7);
    }

    public final void a(Context context) {
        m();
        j();
        h();
        e.t.a.h.f.k.x.d.a aVar = this.f13699f.f13674f;
        if (aVar == null) {
            LayoutInflater.from(context).inflate(R$layout.fq_pickerview_time, this.f13696c);
            TextView textView = (TextView) a(R$id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) a(R$id.rv_topbar);
            Button button = (Button) a(R$id.btnSubmit);
            Button button2 = (Button) a(R$id.btnCancel);
            button.setTag("submit");
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            button.setText(TextUtils.isEmpty(this.f13699f.R) ? context.getResources().getString(R$string.fq_btn_sure) : this.f13699f.R);
            button2.setText(TextUtils.isEmpty(this.f13699f.S) ? context.getResources().getString(R$string.fq_btn_cancel) : this.f13699f.S);
            textView.setText(TextUtils.isEmpty(this.f13699f.T) ? "" : this.f13699f.T);
            button.setTextColor(this.f13699f.U);
            button2.setTextColor(this.f13699f.V);
            textView.setTextColor(this.f13699f.W);
            relativeLayout.setBackgroundColor(this.f13699f.Y);
            button.setTextSize(this.f13699f.Z);
            button2.setTextSize(this.f13699f.Z);
            textView.setTextSize(this.f13699f.a0);
        } else {
            aVar.a(LayoutInflater.from(context).inflate(this.f13699f.N, this.f13696c));
        }
        LinearLayout linearLayout = (LinearLayout) a(R$id.timepicker);
        linearLayout.setBackgroundColor(this.f13699f.X);
        a(linearLayout);
    }

    public final void a(LinearLayout linearLayout) {
        int i2;
        e.t.a.h.f.k.x.c.a aVar = this.f13699f;
        this.r = new e(linearLayout, aVar.t, aVar.P, aVar.b0);
        if (this.f13699f.f13672d != null) {
            this.r.a(new a());
        }
        this.r.d(this.f13699f.A);
        e.t.a.h.f.k.x.c.a aVar2 = this.f13699f;
        int i3 = aVar2.x;
        if (!(i3 == 0 || (i2 = aVar2.y) == 0 || i3 > i2)) {
            s();
        }
        e.t.a.h.f.k.x.c.a aVar3 = this.f13699f;
        Calendar calendar = aVar3.v;
        if (calendar == null || aVar3.w == null) {
            e.t.a.h.f.k.x.c.a aVar4 = this.f13699f;
            Calendar calendar2 = aVar4.v;
            if (calendar2 == null) {
                Calendar calendar3 = aVar4.w;
                if (calendar3 == null) {
                    r();
                } else if (calendar3.get(1) <= 2100) {
                    r();
                } else {
                    throw new IllegalArgumentException("The endDate should not be later than 2100");
                }
            } else if (calendar2.get(1) >= 1900) {
                r();
            } else {
                throw new IllegalArgumentException("The startDate can not as early as 1900");
            }
        } else if (calendar.getTimeInMillis() <= this.f13699f.w.getTimeInMillis()) {
            r();
        } else {
            throw new IllegalArgumentException("startDate can't be later than endDate");
        }
        t();
        e eVar = this.r;
        e.t.a.h.f.k.x.c.a aVar5 = this.f13699f;
        eVar.a(aVar5.B, aVar5.C, aVar5.D, aVar5.E, aVar5.F, aVar5.G);
        e eVar2 = this.r;
        e.t.a.h.f.k.x.c.a aVar6 = this.f13699f;
        eVar2.c(aVar6.H, aVar6.I, aVar6.J, aVar6.K, aVar6.L, aVar6.M);
        this.r.c(this.f13699f.m0);
        this.r.b(this.f13699f.n0);
        b(this.f13699f.i0);
        this.r.c(this.f13699f.z);
        this.r.a(this.f13699f.e0);
        this.r.a(this.f13699f.l0);
        this.r.a(this.f13699f.g0);
        this.r.f(this.f13699f.c0);
        this.r.e(this.f13699f.d0);
        this.r.a(this.f13699f.j0);
    }

    public void a(Calendar calendar) {
        this.f13699f.u = calendar;
        t();
    }
}
