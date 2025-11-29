package com.niming.weipa.ui.exchange;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.niming.framework.b.d;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.CodeInfoModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.utils.q;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class ExchangeCentreActivity extends BaseActivity {
    @BindView(R.id.exchange_code)
    EditText exchangeCode;
    @BindView(R.id.ll_exchange_info)
    LinearLayout llExchangeInfo;
    private CodeInfoModel o0;
    private TextWatcher p0 = new a();
    private boolean q0;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.tv_exchange)
    TextView tvExchange;
    @BindView(R.id.tv_exchange_code)
    TextView tvExchangeCode;
    @BindView(R.id.tv_exchange_status)
    TextView tvExchangeStatus;
    @BindView(R.id.tv_exchange_value)
    TextView tvExchangeValue;

    /* loaded from: classes2.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ExchangeCentreActivity.this.q0 = false;
            ExchangeCentreActivity.this.b();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes2.dex */
    class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                ExchangeCentreActivity.this.o0 = (CodeInfoModel) g.b(result.getData(), CodeInfoModel.class);
                ExchangeCentreActivity exchangeCentreActivity = ExchangeCentreActivity.this;
                exchangeCentreActivity.a(exchangeCentreActivity.o0);
                return;
            }
            ToastUtils.d(result.getMessage());
        }
    }

    /* loaded from: classes2.dex */
    class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                q.b().b("兑换中心-兑换成功");
                ToastUtils.d("兑换成功");
                d.b(new RefreshEvent(9));
                ExchangeCentreActivity.this.finish();
                return;
            }
            q.b().b("兑换中心-兑换失败");
            ToastUtils.d(result.getMessage());
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_exchange_centre;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "兑换中心");
        this.exchangeCode.addTextChangedListener(this.p0);
        b();
    }

    @OnClick({R.id.tv_exchange})
    public void onViewClicked() {
        String obj = this.exchangeCode.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.d("请输入兑换码");
            return;
        }
        q.b().c("兑换中心-点击兑换");
        if (!this.q0) {
            com.niming.weipa.e.c.b().b(obj, new b().setLoadingListener(this, "获取信息中"));
        } else if (!k0.b(this.o0)) {
            if (this.o0.getIs_exchange() == 1) {
                ToastUtils.d("兑换码已被使用");
            } else {
                com.niming.weipa.e.c.b().a(obj, new c().setLoadingListener(this, "兑换中"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.q0) {
            this.llExchangeInfo.setVisibility(0);
            this.tvExchange.setText("确认兑换");
            return;
        }
        this.llExchangeInfo.setVisibility(8);
        this.tvExchange.setText("兑换");
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, ExchangeCentreActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CodeInfoModel codeInfoModel) {
        if (k0.c(codeInfoModel)) {
            this.tvExchangeCode.setText(codeInfoModel.getCode());
            this.tvExchangeValue.setText(codeInfoModel.getTitle());
            this.tvExchangeStatus.setText(codeInfoModel.getIs_exchange() == 0 ? "未兑换" : "已兑换");
            this.q0 = true;
            b();
        }
    }
}
