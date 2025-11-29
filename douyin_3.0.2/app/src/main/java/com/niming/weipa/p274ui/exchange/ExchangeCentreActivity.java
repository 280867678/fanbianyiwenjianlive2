package com.niming.weipa.p274ui.exchange;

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
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.CodeInfoModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.utils.FireBaseUtil;

/* renamed from: com.niming.weipa.ui.exchange.ExchangeCentreActivity */
/* loaded from: classes2.dex */
public class ExchangeCentreActivity extends BaseActivity {

    /* renamed from: a */
    private CodeInfoModel f27279a;

    /* renamed from: b */
    private TextWatcher f27280b = new TextWatcher() { // from class: com.niming.weipa.ui.exchange.ExchangeCentreActivity.1
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ExchangeCentreActivity.this.f27281c = false;
            ExchangeCentreActivity.this.m8594a();
        }
    };

    /* renamed from: c */
    private boolean f27281c;
    @BindView(R.id.exchange_code)
    EditText exchangeCode;
    @BindView(R.id.ll_exchange_info)
    LinearLayout llExchangeInfo;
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

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_exchange_centre;
    }

    /* renamed from: a */
    public static void m8593a(Context context) {
        context.startActivity(new Intent(context, ExchangeCentreActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "兌換中心");
        this.exchangeCode.addTextChangedListener(this.f27280b);
        m8594a();
    }

    @OnClick({R.id.tv_exchange})
    public void onViewClicked() {
        String obj = this.exchangeCode.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m26597a("請輸入兌換碼");
            return;
        }
        FireBaseUtil.m6407a().m6404a("兑换中心-点击兑换");
        if (!this.f27281c) {
            HttpHelper2.m8877a().m8832f(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.exchange.ExchangeCentreActivity.2
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        ExchangeCentreActivity.this.f27279a = (CodeInfoModel) JSONUtil.m9779a(result.getData(), CodeInfoModel.class);
                        ExchangeCentreActivity exchangeCentreActivity = ExchangeCentreActivity.this;
                        exchangeCentreActivity.m8592a(exchangeCentreActivity.f27279a);
                        return;
                    }
                    ToastUtils.m26597a(result.getMessage());
                }
            }.setLoadingListener(this, "获取信息中"));
        } else if (!ObjectUtils.m27085a(this.f27279a)) {
            if (this.f27279a.getIs_exchange() == 1) {
                ToastUtils.m26597a("兑换码已被使用");
            } else {
                HttpHelper2.m8877a().m8828g(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.exchange.ExchangeCentreActivity.3
                    @Override // com.niming.weipa.p272d.AbsHttpCallback
                    protected void onSuccess(Result result) {
                        if (result.isOk()) {
                            FireBaseUtil.m6407a().m6401b("兑换中心-兑换成功");
                            ToastUtils.m26597a("兑换成功");
                            EventUtils.m9790c(new RefreshEvent(9));
                            ExchangeCentreActivity.this.finish();
                            return;
                        }
                        FireBaseUtil.m6407a().m6401b("兑换中心-兑换失败");
                        ToastUtils.m26597a(result.getMessage());
                    }
                }.setLoadingListener(this, "兑换中"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8592a(CodeInfoModel codeInfoModel) {
        if (ObjectUtils.m27072b(codeInfoModel)) {
            this.tvExchangeCode.setText(codeInfoModel.getCode());
            this.tvExchangeValue.setText(codeInfoModel.getTitle());
            this.tvExchangeStatus.setText(codeInfoModel.getIs_exchange() == 0 ? "未兑换" : "已兑换");
            this.f27281c = true;
            m8594a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8594a() {
        if (this.f27281c) {
            this.llExchangeInfo.setVisibility(0);
            this.tvExchange.setText("确认兑换");
            return;
        }
        this.llExchangeInfo.setVisibility(8);
        this.tvExchange.setText("兑换");
    }
}
