package com.bigkoo.pickerview.p115f;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.C3495R;
import com.bigkoo.pickerview.p112c.C3505a;
import com.bigkoo.pickerview.p113d.AbstractC3507b;
import java.text.ParseException;
import java.util.Calendar;

/* renamed from: com.bigkoo.pickerview.f.c */
/* loaded from: classes2.dex */
public class View$OnClickListenerC3524c extends C3516a implements View.OnClickListener {

    /* renamed from: f */
    private static final String f10530f = "submit";

    /* renamed from: g */
    private static final String f10531g = "cancel";

    /* renamed from: e */
    private C3533e f10532e;

    public View$OnClickListenerC3524c(C3505a aVar) {
        super(aVar.f10444S);
        this.f10506b = aVar;
        m60172a(aVar.f10444S);
    }

    /* renamed from: a */
    private void m60172a(Context context) {
        m60191h();
        m60210a();
        m60202b();
        if (this.f10506b.f10473h == null) {
            LayoutInflater.from(context).inflate(C3495R.C3499layout.pickerview_time, this.f10505a);
            TextView textView = (TextView) m60209a(C3495R.C3498id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) m60209a(C3495R.C3498id.rv_topbar);
            Button button = (Button) m60209a(C3495R.C3498id.btnSubmit);
            Button button2 = (Button) m60209a(C3495R.C3498id.btnCancel);
            button.setTag(f10530f);
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            button.setText(TextUtils.isEmpty(this.f10506b.f10445T) ? context.getResources().getString(C3495R.string.pickerview_submit) : this.f10506b.f10445T);
            button2.setText(TextUtils.isEmpty(this.f10506b.f10446U) ? context.getResources().getString(C3495R.string.pickerview_cancel) : this.f10506b.f10446U);
            textView.setText(TextUtils.isEmpty(this.f10506b.f10447V) ? "" : this.f10506b.f10447V);
            button.setTextColor(this.f10506b.f10448W);
            button2.setTextColor(this.f10506b.f10449X);
            textView.setTextColor(this.f10506b.f10450Y);
            relativeLayout.setBackgroundColor(this.f10506b.f10452aa);
            button.setTextSize(this.f10506b.f10453ab);
            button2.setTextSize(this.f10506b.f10453ab);
            textView.setTextSize(this.f10506b.f10454ac);
        } else {
            this.f10506b.f10473h.m60240a(LayoutInflater.from(context).inflate(this.f10506b.f10441P, this.f10505a));
        }
        LinearLayout linearLayout = (LinearLayout) m60209a(C3495R.C3498id.timepicker);
        linearLayout.setBackgroundColor(this.f10506b.f10451Z);
        m60171a(linearLayout);
    }

    /* renamed from: a */
    private void m60171a(LinearLayout linearLayout) {
        this.f10532e = new C3533e(linearLayout, this.f10506b.f10487v, this.f10506b.f10443R, this.f10506b.f10455ad);
        if (this.f10506b.f10471f != null) {
            this.f10532e.m60120a(new AbstractC3507b() { // from class: com.bigkoo.pickerview.f.c.1
                @Override // com.bigkoo.pickerview.p113d.AbstractC3507b
                /* renamed from: a */
                public void mo60159a() {
                    try {
                        View$OnClickListenerC3524c.this.f10506b.f10471f.m60237a(C3533e.f10552a.parse(View$OnClickListenerC3524c.this.f10532e.m60111b()));
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
        this.f10532e.m60112a(this.f10506b.f10428C);
        if (!(this.f10506b.f10491z == 0 || this.f10506b.f10426A == 0 || this.f10506b.f10491z > this.f10506b.f10426A)) {
            m60163o();
        }
        if (this.f10506b.f10489x == null || this.f10506b.f10490y == null) {
            if (this.f10506b.f10489x != null) {
                if (this.f10506b.f10489x.get(1) >= 1900) {
                    m60162p();
                } else {
                    throw new IllegalArgumentException("The startDate can not as early as 1900");
                }
            } else if (this.f10506b.f10490y == null) {
                m60162p();
            } else if (this.f10506b.f10490y.get(1) <= 2100) {
                m60162p();
            } else {
                throw new IllegalArgumentException("The endDate should not be later than 2100");
            }
        } else if (this.f10506b.f10489x.getTimeInMillis() <= this.f10506b.f10490y.getTimeInMillis()) {
            m60162p();
        } else {
            throw new IllegalArgumentException("startDate can't be later than endDate");
        }
        m60160r();
        this.f10532e.m60114a(this.f10506b.f10429D, this.f10506b.f10430E, this.f10506b.f10431F, this.f10506b.f10432G, this.f10506b.f10433H, this.f10506b.f10434I);
        this.f10532e.m60109b(this.f10506b.f10435J, this.f10506b.f10436K, this.f10506b.f10437L, this.f10506b.f10438M, this.f10506b.f10439N, this.f10506b.f10440O);
        this.f10532e.m60093f(this.f10506b.f10466ao);
        this.f10532e.m60098d(this.f10506b.f10467ap);
        m60196c(this.f10506b.f10462ak);
        this.f10532e.m60107b(this.f10506b.f10427B);
        this.f10532e.m60105c(this.f10506b.f10458ag);
        this.f10532e.m60116a(this.f10506b.f10465an);
        this.f10532e.m60126a(this.f10506b.f10460ai);
        this.f10532e.m60096e(this.f10506b.f10456ae);
        this.f10532e.m60100d(this.f10506b.f10457af);
        this.f10532e.m60102c(this.f10506b.f10463al);
    }

    /* renamed from: a */
    public void m60168a(Calendar calendar) {
        this.f10506b.f10488w = calendar;
        m60160r();
    }

    /* renamed from: o */
    private void m60163o() {
        this.f10532e.m60125a(this.f10506b.f10491z);
        this.f10532e.m60110b(this.f10506b.f10426A);
    }

    /* renamed from: p */
    private void m60162p() {
        this.f10532e.m60113a(this.f10506b.f10489x, this.f10506b.f10490y);
        m60161q();
    }

    /* renamed from: q */
    private void m60161q() {
        if (this.f10506b.f10489x == null || this.f10506b.f10490y == null) {
            if (this.f10506b.f10489x != null) {
                this.f10506b.f10488w = this.f10506b.f10489x;
            } else if (this.f10506b.f10490y != null) {
                this.f10506b.f10488w = this.f10506b.f10490y;
            }
        } else if (this.f10506b.f10488w == null || this.f10506b.f10488w.getTimeInMillis() < this.f10506b.f10489x.getTimeInMillis() || this.f10506b.f10488w.getTimeInMillis() > this.f10506b.f10490y.getTimeInMillis()) {
            this.f10506b.f10488w = this.f10506b.f10489x;
        }
    }

    /* renamed from: r */
    private void m60160r() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Calendar calendar = Calendar.getInstance();
        if (this.f10506b.f10488w == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            i5 = calendar.get(1);
            i = calendar.get(2);
            i2 = calendar.get(5);
            i3 = calendar.get(11);
            i4 = calendar.get(12);
            i6 = calendar.get(13);
        } else {
            i5 = this.f10506b.f10488w.get(1);
            i = this.f10506b.f10488w.get(2);
            i2 = this.f10506b.f10488w.get(5);
            i3 = this.f10506b.f10488w.get(11);
            i4 = this.f10506b.f10488w.get(12);
            i6 = this.f10506b.f10488w.get(13);
        }
        int i7 = i3;
        int i8 = i2;
        int i9 = i;
        C3533e eVar = this.f10532e;
        eVar.m60123a(i5, i9, i8, i7, i4, i6);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = (String) view.getTag();
        if (str.equals(f10530f)) {
            m60165m();
        } else if (str.equals("cancel") && this.f10506b.f10470e != null) {
            this.f10506b.f10470e.onClick(view);
        }
        m60193f();
    }

    /* renamed from: m */
    public void m60165m() {
        if (this.f10506b.f10469d != null) {
            try {
                this.f10506b.f10469d.onTimeSelect(C3533e.f10552a.parse(this.f10532e.m60111b()), this.f10508d);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m60169a(String str) {
        TextView textView = (TextView) m60209a(C3495R.C3498id.tvTitle);
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: d */
    public void m60167d(boolean z) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(C3533e.f10552a.parse(this.f10532e.m60111b()));
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            int i4 = calendar.get(11);
            int i5 = calendar.get(12);
            int i6 = calendar.get(13);
            this.f10532e.m60112a(z);
            this.f10532e.m60114a(this.f10506b.f10429D, this.f10506b.f10430E, this.f10506b.f10431F, this.f10506b.f10432G, this.f10506b.f10433H, this.f10506b.f10434I);
            this.f10532e.m60123a(i, i2, i3, i4, i5, i6);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: n */
    public boolean m60164n() {
        return this.f10532e.m60127a();
    }

    @Override // com.bigkoo.pickerview.p115f.C3516a
    /* renamed from: l */
    public boolean mo60166l() {
        return this.f10506b.f10461aj;
    }
}
