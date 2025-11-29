package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.AppUtils;
import java.util.Calendar;
import java.util.Date;
import p067e.blankj.utilcode.util.BarUtils;
import p067e.slzhibo.library.ui.view.widget.pickView.builder.TimePickerBuilder;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener;
import p067e.slzhibo.library.ui.view.widget.pickView.view.TimePickerView;
import p067e.slzhibo.library.utils.C5991i;

/* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView */
/* loaded from: classes2.dex */
public class IncomeListHeadView extends LinearLayout {

    /* renamed from: b */
    public Context f7831b;

    /* renamed from: c */
    public TextView f7832c;

    /* renamed from: d */
    public TextView f7833d;

    /* renamed from: e */
    public TextView f7834e;

    /* renamed from: f */
    public TextView f7835f;

    /* renamed from: g */
    public TextView f7836g;

    /* renamed from: h */
    public TextView f7837h;

    /* renamed from: i */
    public RelativeLayout f7838i;

    /* renamed from: j */
    public int f7839j;

    /* renamed from: k */
    public boolean f7840k = true;

    /* renamed from: l */
    public Date f7841l;

    /* renamed from: m */
    public TimePickerView f7842m;

    /* renamed from: n */
    public AbstractC2810f f7843n;

    /* renamed from: o */
    public AbstractC2811g f7844o;

    /* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2805a implements View.OnClickListener {
        public View$OnClickListenerC2805a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IncomeListHeadView.this.f7842m != null) {
                IncomeListHeadView.this.f7842m.m1903n();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2806b implements View.OnClickListener {
        public View$OnClickListenerC2806b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IncomeListHeadView.this.f7842m != null) {
                IncomeListHeadView.this.f7842m.m1903n();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2807c implements View.OnClickListener {
        public View$OnClickListenerC2807c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IncomeListHeadView.this.m14533a(true);
            if (IncomeListHeadView.this.f7844o != null) {
                if (IncomeListHeadView.this.f7841l == null) {
                    IncomeListHeadView.this.f7841l = Calendar.getInstance().getTime();
                }
                IncomeListHeadView.this.f7844o.mo4309a(IncomeListHeadView.this.f7841l, IncomeListHeadView.this.f7840k);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2808d implements View.OnClickListener {
        public View$OnClickListenerC2808d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IncomeListHeadView.this.m14533a(false);
            if (IncomeListHeadView.this.f7844o != null) {
                if (IncomeListHeadView.this.f7841l == null) {
                    IncomeListHeadView.this.f7841l = Calendar.getInstance().getTime();
                }
                IncomeListHeadView.this.f7844o.mo4309a(IncomeListHeadView.this.f7841l, IncomeListHeadView.this.f7840k);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView$e */
    /* loaded from: classes2.dex */
    public class C2809e implements OnTimeSelectListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f7849a;

        public C2809e(boolean z) {
            this.f7849a = z;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener
        /* renamed from: a */
        public void mo1937a(Date date, View view) {
            IncomeListHeadView.this.f7841l = date;
            if (this.f7849a) {
                IncomeListHeadView.this.f7834e.setText(C5991i.m1489a(date, "yyyy年MM月dd日"));
                if (IncomeListHeadView.this.f7844o != null) {
                    IncomeListHeadView.this.f7844o.mo4309a(date, IncomeListHeadView.this.f7840k);
                    return;
                }
                return;
            }
            IncomeListHeadView.this.f7833d.setText(C5991i.m1489a(date, "yyyy年MM月dd日"));
            if (IncomeListHeadView.this.f7843n != null) {
                IncomeListHeadView.this.f7843n.mo4291a(date);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView$f */
    /* loaded from: classes2.dex */
    public interface AbstractC2810f {
        /* renamed from: a */
        void mo4291a(Date date);
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.IncomeListHeadView$g */
    /* loaded from: classes2.dex */
    public interface AbstractC2811g {
        /* renamed from: a */
        void mo4309a(Date date, boolean z);
    }

    public IncomeListHeadView(Context context) {
        super(context);
        m14537a(context);
    }

    public void setCurrentGold(String str) {
        if (this.f7839j == 7) {
            this.f7832c.setText(str);
        } else {
            this.f7832c.setText(AppUtils.formatDisplayPrice(str, true));
        }
    }

    public void setOnDateSelectedListener(AbstractC2810f fVar) {
        this.f7843n = fVar;
    }

    public void setOnPropsDateSelectedListener(AbstractC2811g gVar) {
        this.f7844o = gVar;
    }

    public void setSelectDate(String str) {
        String[] split = str.split("-");
        this.f7833d.setText(String.format("%s年%s月%s日", split[0], split[1], split[2]));
        this.f7834e.setText(String.format("%s年%s月%s日", split[0], split[1], split[2]));
        this.f7841l = C5991i.m1492a(str).getTime();
        this.f7842m.m1893a(C5991i.m1492a(str));
    }

    /* renamed from: b */
    public final void m14531b(boolean z) {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        if (z) {
            this.f7834e.setText(C5991i.m1480c("yyyy年MM月dd日"));
        } else {
            this.f7833d.setText(C5991i.m1480c("yyyy年MM月dd日"));
        }
        TimePickerBuilder bVar = new TimePickerBuilder(this.f7831b, new C2809e(z));
        bVar.m1953a(new boolean[]{true, true, true, false, false, false});
        bVar.m1958a(this.f7831b.getString(R$string.fq_btn_cancel));
        bVar.m1951b(this.f7831b.getString(R$string.fq_done));
        bVar.m1947c(true);
        bVar.m1954a(false);
        bVar.m1944f(ContextCompat.getColor(this.f7831b, R$color.fq_text_black));
        bVar.m1946d(ContextCompat.getColor(this.f7831b, R$color.fq_colorRed));
        bVar.m1952b(ContextCompat.getColor(this.f7831b, R$color.fq_text_black));
        bVar.m1945e(ContextCompat.getColor(this.f7831b, R$color.fq_colorWhite));
        bVar.m1959a(ContextCompat.getColor(this.f7831b, R$color.fq_colorWhite));
        bVar.m1949c(20);
        bVar.m1956a(instance);
        bVar.m1955a(instance2, instance3);
        bVar.m1957a(m14539a(0), m14539a(1), m14539a(2), m14539a(3), m14539a(4), m14539a(5));
        this.f7842m = bVar.m1960a();
        if (BarUtils.m10409b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f7842m.m1911e().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.m10412a();
            this.f7842m.m1911e().setLayoutParams(layoutParams);
        }
    }

    public IncomeListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14537a(context);
    }

    /* renamed from: a */
    public final void m14537a(Context context) {
        this.f7831b = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_income, this);
        this.f7832c = (TextView) findViewById(R$id.tv_gold);
        this.f7833d = (TextView) findViewById(R$id.tv_calendar);
        this.f7834e = (TextView) findViewById(R$id.tv_calendar_props);
        this.f7835f = (TextView) findViewById(R$id.tv_free);
        this.f7836g = (TextView) findViewById(R$id.tv_settle);
        this.f7837h = (TextView) findViewById(R$id.tv_unit);
        this.f7838i = (RelativeLayout) findViewById(R$id.rl_props_bg);
        this.f7833d.setOnClickListener(new View$OnClickListenerC2805a());
        this.f7834e.setOnClickListener(new View$OnClickListenerC2806b());
        this.f7835f.setOnClickListener(new View$OnClickListenerC2807c());
        this.f7836g.setOnClickListener(new View$OnClickListenerC2808d());
    }

    /* renamed from: a */
    public void m14538a(int i, boolean z) {
        this.f7839j = i;
        int i2 = 4;
        boolean z2 = i == 4;
        this.f7838i.setVisibility(z2 ? 0 : 4);
        TextView textView = this.f7833d;
        if (!z2) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        m14533a(true);
        m14531b(z2);
        if (i == 7) {
            this.f7837h.setVisibility(0);
            if (z) {
                this.f7837h.setText(R$string.fq_score);
            } else {
                this.f7837h.setText(R$string.fq_popularity);
            }
        } else {
            this.f7837h.setVisibility(8);
        }
    }

    /* renamed from: a */
    public final void m14533a(boolean z) {
        this.f7840k = z;
        this.f7835f.setSelected(z);
        this.f7836g.setSelected(!z);
    }

    /* renamed from: a */
    public final String m14539a(int i) {
        return AppUtils.getTimePickerTimeLabel(this.f7831b, i);
    }
}
