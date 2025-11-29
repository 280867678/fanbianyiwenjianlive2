package com.one.cucumber.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.GameTransferBean;
import com.one.cucumber.entity.GameTransferResultBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.utils.C10650ay;
import io.fabric.sdk.android.services.common.IdManager;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.widget.ab */
/* loaded from: classes4.dex */
public class C10991ab extends C11019c {

    /* renamed from: c */
    private TextView f37647c;

    /* renamed from: d */
    private EditText f37648d;

    /* renamed from: e */
    private int f37649e;

    /* renamed from: f */
    private AbstractC10994a f37650f;

    /* renamed from: com.one.cucumber.widget.ab$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10994a {
        /* renamed from: a */
        void mo35090a();
    }

    /* renamed from: a */
    public static C10991ab m35105a(Activity activity, AbstractC10994a aVar) {
        return new C10991ab(activity, aVar);
    }

    public C10991ab(Activity activity, AbstractC10994a aVar) {
        super(activity);
        this.f37650f = aVar;
        m35098d();
    }

    /* renamed from: c */
    public void m35100c() {
        m35095e();
    }

    /* renamed from: d */
    private void m35098d() {
        m35009a(C8607R.C8611layout.dialog_game_money_transfer);
        setWidth(-2);
        this.f37647c = (TextView) m35000c(C8607R.C8610id.tv_balance);
        this.f37648d = (EditText) m35000c(C8607R.C8610id.et_money);
        m35005a(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$ab$XMuvSO-hANSdZRDoT0TmC0p04sc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10991ab.this.m35102b(view);
            }
        }, C8607R.C8610id.tv_cancel, C8607R.C8610id.tv_fast_recharge, C8607R.C8610id.tv_trans_all, C8607R.C8610id.tv_sure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m35102b(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.tv_cancel) {
            m35006a(this.f37720a, this.f37648d);
            dismiss();
        } else if (id == C8607R.C8610id.tv_fast_recharge) {
            m35006a(this.f37720a, this.f37648d);
            dismiss();
            WalletActivity.m38329a((Context) this.f37720a, 1);
        } else if (id == C8607R.C8610id.tv_trans_all) {
            int i = this.f37649e;
            if (i > 0) {
                this.f37648d.setText(String.valueOf(i / 100));
            }
        } else if (id == C8607R.C8610id.tv_sure) {
            m35006a(this.f37720a, this.f37648d);
            String trim = this.f37648d.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                C10650ay.m36467a("请输入整数金额");
                return;
            }
            try {
                int parseInt = Integer.parseInt(trim);
                if (parseInt > 500000) {
                    C10650ay.m36467a("请您输入500000元以内的金额");
                } else if (this.f37649e <= 0 || parseInt * 100 <= this.f37649e) {
                    m35097d(parseInt * 100);
                } else {
                    C10650ay.m36467a("转入金额超过账号余额");
                }
            } catch (Exception unused) {
                C10650ay.m36467a("请您输入500000元以内的金额");
            }
        }
    }

    /* renamed from: d */
    private void m35097d(int i) {
        C8940b.m41302c(C8915i.f29311dU, GameTransferResultBean.class).m41250a("gameCorp", (Object) 6).m41250a("exchange", "1").m41250a("amount", Integer.valueOf(i)).m41253a(new RequestCallback<GameTransferResultBean>() { // from class: com.one.cucumber.widget.ab.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                C10991ab.this.m35093f();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameTransferResultBean> baseModel2, boolean z) {
                C10650ay.m36467a(baseModel2.msg);
                C10991ab.this.dismiss();
                if (C10991ab.this.f37650f != null) {
                    C10991ab.this.f37650f.mo35090a();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameTransferResultBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36467a("额度转换失败");
                } else {
                    C10650ay.m36467a(baseModel2.msg);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                C10991ab.this.m35091g();
            }
        });
    }

    /* renamed from: e */
    private void m35095e() {
        this.f37647c.setText(this.f37720a.getString(C8607R.string.f_game_wali_balance, new Object[]{IdManager.f55882c}));
        this.f37648d.setText("");
        C8940b.m41304b(C8915i.f29299dI, GameTransferBean.class).m41250a("gameCorp", (Object) 6).m41253a(new RequestCallback<GameTransferBean>() { // from class: com.one.cucumber.widget.ab.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                C10991ab.this.m35093f();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameTransferBean> baseModel2, boolean z) {
                ArrayList<GameTransferBean> arrayList = baseModel2.dataList;
                if (arrayList.size() <= 0) {
                    C10650ay.m36467a("余额信息获取失败");
                    return;
                }
                GameTransferBean gameTransferBean = arrayList.get(0);
                if (gameTransferBean == null || gameTransferBean.isGameBalanceIsError()) {
                    C10650ay.m36467a("余额信息获取失败");
                    return;
                }
                C10991ab.this.f37649e = gameTransferBean.getHgBalance();
                C10991ab.this.f37647c.setText(C10991ab.this.f37720a.getString(C8607R.string.f_game_wali_balance, new Object[]{String.valueOf(C10991ab.this.f37649e / 100.0f)}));
                C10991ab.this.m35011a();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameTransferBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a("游戏金额获取异常");
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                C10991ab abVar = C10991ab.this;
                abVar.m35006a(abVar.f37720a, C10991ab.this.f37648d);
                C10991ab.this.m35091g();
                C10991ab.this.f37648d.setHint("请输入整数金额");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m35093f() {
        if (this.f37720a instanceof BaseActivity) {
            ((BaseActivity) this.f37720a).showWaitingDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m35091g() {
        if (this.f37720a instanceof BaseActivity) {
            ((BaseActivity) this.f37720a).hideWaitingDialog();
        }
    }
}
