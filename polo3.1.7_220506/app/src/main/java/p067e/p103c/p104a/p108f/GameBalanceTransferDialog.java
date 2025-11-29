package p067e.p103c.p104a.p108f;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p001v4.app.NotificationCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.SeekBar;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.BalanceInfoBean;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.C4326m;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p135d.WordUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.d0 */
/* loaded from: classes.dex */
public class GameBalanceTransferDialog extends AbsDialog implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {

    /* renamed from: b */
    public String f12738b;

    /* renamed from: c */
    public TextView f12739c;

    /* renamed from: d */
    public TextView f12740d;

    /* renamed from: e */
    public TextView f12741e;

    /* renamed from: f */
    public TextView f12742f;

    /* renamed from: g */
    public TextView f12743g;

    /* renamed from: h */
    public TextView f12744h;

    /* renamed from: i */
    public SeekBar f12745i;

    /* renamed from: j */
    public int f12746j;

    /* renamed from: k */
    public int f12747k;

    /* renamed from: l */
    public String f12748l;

    /* renamed from: m */
    public String f12749m;

    /* renamed from: n */
    public AbstractC4126c f12750n;

    /* renamed from: o */
    public int f12751o;

    /* compiled from: GameBalanceTransferDialog.java */
    /* renamed from: e.c.a.f.d0$a */
    /* loaded from: classes.dex */
    public class C4124a extends HttpCallback {
        public C4124a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            GameBalanceTransferDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9104a(str);
            }
            GameBalanceTransferDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            GameBalanceTransferDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            if (!TextUtils.isEmpty(str)) {
                GameBalanceTransferDialog.this.m9933a((BalanceInfoBean) JSON.parseObject(str, BalanceInfoBean.class));
            }
        }
    }

    /* compiled from: GameBalanceTransferDialog.java */
    /* renamed from: e.c.a.f.d0$b */
    /* loaded from: classes.dex */
    public class C4125b extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ Dialog f12753a;

        public C4125b(Dialog dialog) {
            this.f12753a = dialog;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            this.f12753a.dismiss();
            GameBalanceTransferDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            this.f12753a.dismiss();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9104a(str);
            } else {
                ToastUtil.m9104a(GameBalanceTransferDialog.this.getContext().getString(R.string.str_transfer_fail));
            }
            GameBalanceTransferDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            this.f12753a.dismiss();
            GameBalanceTransferDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            this.f12753a.dismiss();
            if (!TextUtils.isEmpty(str)) {
                String string = JSON.parseObject(str).getString(NotificationCompat.CATEGORY_MESSAGE);
                if (!TextUtils.isEmpty(string)) {
                    ToastUtil.m9104a(string);
                } else {
                    ToastUtil.m9104a(GameBalanceTransferDialog.this.getContext().getString(R.string.str_transfer_success));
                }
            } else {
                ToastUtil.m9104a(GameBalanceTransferDialog.this.getContext().getString(R.string.str_transfer_success));
            }
            if (GameBalanceTransferDialog.this.f12750n != null) {
                GameBalanceTransferDialog.this.f12750n.mo9926a();
            }
            GameBalanceTransferDialog.this.dismiss();
        }
    }

    /* compiled from: GameBalanceTransferDialog.java */
    /* renamed from: e.c.a.f.d0$c */
    /* loaded from: classes.dex */
    public interface AbstractC4126c {
        /* renamed from: a */
        void mo9926a();
    }

    public GameBalanceTransferDialog(@NonNull Context context, String str) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f12738b = str;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        m9928c(window);
        if (!TextUtils.isEmpty(this.f12738b)) {
            String str = this.f12738b;
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != -1198332412) {
                if (hashCode != -184501299) {
                    if (hashCode == 596654499 && str.equals("from_coin_balance")) {
                        c = 1;
                    }
                } else if (str.equals("from_agent_balance")) {
                    c = 2;
                }
            } else if (str.equals("from_game_balance")) {
                c = 0;
            }
            if (c == 0) {
                this.f12748l = "balance";
                this.f12749m = "coins";
                this.f12740d.setText(WordUtil.m9085a((int) R.string.str_game_balance));
                this.f12741e.setText(WordUtil.m9085a((int) R.string.str_app_balance));
                this.f12739c.setText(String.format("%s划转到%s", WordUtil.m9085a((int) R.string.str_game_balance), WordUtil.m9085a((int) R.string.str_app_balance)));
            } else if (c == 1) {
                this.f12748l = "coins";
                this.f12749m = "balance";
                this.f12740d.setText(WordUtil.m9085a((int) R.string.str_app_balance));
                this.f12741e.setText(WordUtil.m9085a((int) R.string.str_game_balance));
                this.f12739c.setText(String.format("%s划转到%s", WordUtil.m9085a((int) R.string.str_app_balance), WordUtil.m9085a((int) R.string.str_game_balance)));
            } else if (c == 2) {
                this.f12748l = "invite_money";
                this.f12749m = "balance";
                this.f12740d.setText(WordUtil.m9085a((int) R.string.str_agent_balance));
                this.f12741e.setText(WordUtil.m9085a((int) R.string.str_game_balance));
                this.f12739c.setText(String.format("%s划转到%s", WordUtil.m9085a((int) R.string.str_agent_balance), WordUtil.m9085a((int) R.string.str_game_balance)));
            }
        }
        m9927h();
    }

    /* renamed from: c */
    public final void m9928c(Window window) {
        this.f12739c = (TextView) window.findViewById(R.id.tv_hint);
        this.f12740d = (TextView) window.findViewById(R.id.tv_from_balance);
        this.f12741e = (TextView) window.findViewById(R.id.tv_to_balance);
        this.f12742f = (TextView) window.findViewById(R.id.tv_from_balance_num);
        this.f12743g = (TextView) window.findViewById(R.id.tv_to_balance_num);
        this.f12744h = (TextView) window.findViewById(R.id.btn_confirm);
        this.f12744h.setOnClickListener(this);
        this.f12745i = (SeekBar) window.findViewById(R.id.seekBar);
        this.f12745i.setOnSeekBarChangeListener(this);
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_game_balance_transfer;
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

    /* renamed from: h */
    public final void m9927h() {
        HttpUtil.m9720c(new C4124a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f12751o == 0) {
            ToastUtil.m9104a("请选择划转金额");
            return;
        }
        Dialog a = C4326m.m9107a(getContext(), getContext().getString(R.string.str_transfer_ing));
        a.show();
        HttpUtil.m9692e(this.f12748l, this.f12749m, String.valueOf(this.f12751o), new C4125b(a));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        try {
            this.f12751o = (int) NumberUtil.m9069a((this.f12746j * i) / 100);
            m9929a(String.valueOf(this.f12746j - this.f12751o), String.valueOf(this.f12747k + this.f12751o));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public GameBalanceTransferDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: a */
    public final void m9933a(BalanceInfoBean balanceInfoBean) {
        if (!TextUtils.isEmpty(this.f12738b)) {
            String str = this.f12738b;
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != -1198332412) {
                if (hashCode != -184501299) {
                    if (hashCode == 596654499 && str.equals("from_coin_balance")) {
                        c = 1;
                    }
                } else if (str.equals("from_agent_balance")) {
                    c = 2;
                }
            } else if (str.equals("from_game_balance")) {
                c = 0;
            }
            if (c == 0) {
                this.f12746j = (int) Double.parseDouble(balanceInfoBean.getBalance());
                this.f12747k = (int) Double.parseDouble(balanceInfoBean.getCoins());
                m9934a(this.f12746j);
                m9929a(String.valueOf(this.f12746j), String.valueOf(this.f12747k));
            } else if (c == 1) {
                this.f12746j = (int) Double.parseDouble(balanceInfoBean.getCoins());
                this.f12747k = (int) Double.parseDouble(balanceInfoBean.getBalance());
                m9934a(this.f12746j);
                m9929a(String.valueOf(this.f12746j), String.valueOf(this.f12747k));
            } else if (c == 2) {
                this.f12746j = (int) Double.parseDouble(balanceInfoBean.getInvite_money());
                this.f12747k = (int) Double.parseDouble(balanceInfoBean.getBalance());
                m9934a(this.f12746j);
                m9929a(String.valueOf(this.f12746j), String.valueOf(this.f12747k));
            }
        }
    }

    /* renamed from: a */
    public final void m9934a(double d) {
        this.f12745i.setEnabled(d >= 1.0d);
    }

    /* renamed from: a */
    public final void m9929a(String str, String str2) {
        this.f12742f.setText(WordUtil.m9084a(str));
        this.f12743g.setText(WordUtil.m9084a(str2));
    }

    /* renamed from: a */
    public void m9932a(AbstractC4126c cVar) {
        this.f12750n = cVar;
    }
}
