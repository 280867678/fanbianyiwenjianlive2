package e.c.a.f;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.SeekBar;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.BalanceInfoBean;
import e.c.a.i.d;
import e.f.a.d.m;
import e.f.a.d.m0;
import e.f.a.d.q0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: GameBalanceTransferDialog.java */
/* loaded from: classes.dex */
public class d0 extends e.f.a.a.a implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public String f8330b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f8331c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f8332d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f8333e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f8334f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f8335g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8336h;

    /* renamed from: i  reason: collision with root package name */
    public SeekBar f8337i;
    public int j;
    public int k;
    public String l;
    public String m;
    public c n;
    public int o;

    /* compiled from: GameBalanceTransferDialog.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            d0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.a(str);
            }
            d0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            d0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            if (!TextUtils.isEmpty(str)) {
                d0.this.a((BalanceInfoBean) JSON.parseObject(str, BalanceInfoBean.class));
            }
        }
    }

    /* compiled from: GameBalanceTransferDialog.java */
    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Dialog f8339a;

        public b(Dialog dialog) {
            this.f8339a = dialog;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            this.f8339a.dismiss();
            d0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            this.f8339a.dismiss();
            if (!TextUtils.isEmpty(str)) {
                m0.a(str);
            } else {
                m0.a(d0.this.getContext().getString(R.string.str_transfer_fail));
            }
            d0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            this.f8339a.dismiss();
            d0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            this.f8339a.dismiss();
            if (!TextUtils.isEmpty(str)) {
                String string = JSON.parseObject(str).getString(NotificationCompat.CATEGORY_MESSAGE);
                if (!TextUtils.isEmpty(string)) {
                    m0.a(string);
                } else {
                    m0.a(d0.this.getContext().getString(R.string.str_transfer_success));
                }
            } else {
                m0.a(d0.this.getContext().getString(R.string.str_transfer_success));
            }
            if (d0.this.n != null) {
                d0.this.n.a();
            }
            d0.this.dismiss();
        }
    }

    /* compiled from: GameBalanceTransferDialog.java */
    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    public d0(@NonNull Context context, String str) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f8330b = str;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        c(window);
        if (!TextUtils.isEmpty(this.f8330b)) {
            String str = this.f8330b;
            char c2 = 65535;
            int hashCode = str.hashCode();
            if (hashCode != -1198332412) {
                if (hashCode != -184501299) {
                    if (hashCode == 596654499 && str.equals("from_coin_balance")) {
                        c2 = 1;
                    }
                } else if (str.equals("from_agent_balance")) {
                    c2 = 2;
                }
            } else if (str.equals("from_game_balance")) {
                c2 = 0;
            }
            if (c2 == 0) {
                this.l = "balance";
                this.m = "coins";
                this.f8332d.setText(q0.a((int) R.string.str_game_balance));
                this.f8333e.setText(q0.a((int) R.string.str_app_balance));
                this.f8331c.setText(String.format("%s划转到%s", q0.a((int) R.string.str_game_balance), q0.a((int) R.string.str_app_balance)));
            } else if (c2 == 1) {
                this.l = "coins";
                this.m = "balance";
                this.f8332d.setText(q0.a((int) R.string.str_app_balance));
                this.f8333e.setText(q0.a((int) R.string.str_game_balance));
                this.f8331c.setText(String.format("%s划转到%s", q0.a((int) R.string.str_app_balance), q0.a((int) R.string.str_game_balance)));
            } else if (c2 == 2) {
                this.l = "invite_money";
                this.m = "balance";
                this.f8332d.setText(q0.a((int) R.string.str_agent_balance));
                this.f8333e.setText(q0.a((int) R.string.str_game_balance));
                this.f8331c.setText(String.format("%s划转到%s", q0.a((int) R.string.str_agent_balance), q0.a((int) R.string.str_game_balance)));
            }
        }
        h();
    }

    public final void c(Window window) {
        this.f8331c = (TextView) window.findViewById(R.id.tv_hint);
        this.f8332d = (TextView) window.findViewById(R.id.tv_from_balance);
        this.f8333e = (TextView) window.findViewById(R.id.tv_to_balance);
        this.f8334f = (TextView) window.findViewById(R.id.tv_from_balance_num);
        this.f8335g = (TextView) window.findViewById(R.id.tv_to_balance_num);
        this.f8336h = (TextView) window.findViewById(R.id.btn_confirm);
        this.f8336h.setOnClickListener(this);
        this.f8337i = (SeekBar) window.findViewById(R.id.seekBar);
        this.f8337i.setOnSeekBarChangeListener(this);
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_game_balance_transfer;
    }

    @Override // e.f.a.a.a
    public int e() {
        return -2;
    }

    @Override // e.f.a.a.a
    public int f() {
        return -1;
    }

    public final void h() {
        d.c(new a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.o == 0) {
            m0.a("请选择划转金额");
            return;
        }
        Dialog a2 = m.a(getContext(), getContext().getString(R.string.str_transfer_ing));
        a2.show();
        d.e(this.l, this.m, String.valueOf(this.o), new b(a2));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        try {
            this.o = (int) z.a((this.j * i2) / 100);
            a(String.valueOf(this.j - this.o), String.valueOf(this.k + this.o));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public d0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public final void a(BalanceInfoBean balanceInfoBean) {
        if (!TextUtils.isEmpty(this.f8330b)) {
            String str = this.f8330b;
            char c2 = 65535;
            int hashCode = str.hashCode();
            if (hashCode != -1198332412) {
                if (hashCode != -184501299) {
                    if (hashCode == 596654499 && str.equals("from_coin_balance")) {
                        c2 = 1;
                    }
                } else if (str.equals("from_agent_balance")) {
                    c2 = 2;
                }
            } else if (str.equals("from_game_balance")) {
                c2 = 0;
            }
            if (c2 == 0) {
                this.j = (int) Double.parseDouble(balanceInfoBean.getBalance());
                this.k = (int) Double.parseDouble(balanceInfoBean.getCoins());
                a(this.j);
                a(String.valueOf(this.j), String.valueOf(this.k));
            } else if (c2 == 1) {
                this.j = (int) Double.parseDouble(balanceInfoBean.getCoins());
                this.k = (int) Double.parseDouble(balanceInfoBean.getBalance());
                a(this.j);
                a(String.valueOf(this.j), String.valueOf(this.k));
            } else if (c2 == 2) {
                this.j = (int) Double.parseDouble(balanceInfoBean.getInvite_money());
                this.k = (int) Double.parseDouble(balanceInfoBean.getBalance());
                a(this.j);
                a(String.valueOf(this.j), String.valueOf(this.k));
            }
        }
    }

    public final void a(double d2) {
        this.f8337i.setEnabled(d2 >= 1.0d);
    }

    public final void a(String str, String str2) {
        this.f8334f.setText(q0.a(str));
        this.f8335g.setText(q0.a(str2));
    }

    public void a(c cVar) {
        this.n = cVar;
    }
}
