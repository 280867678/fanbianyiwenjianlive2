package com.seven.movie.pay.mvp.p097ui.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.utils.HideUtils;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.BindView;
import com.seven.movie.commonres.widget.WithDrawMoneyDialog;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigp;
import org.apache.commons.cli.HelpFormatter;

/* renamed from: com.seven.movie.pay.mvp.ui.widget.BindBankView */
/* loaded from: classes2.dex */
public class BindBankView extends LinearLayout {
    private BindView bv_bank_card;
    private BindView bv_bank_name;
    private EditText edt_money;
    private FeedBackServiceBizService feedBackServiceBizService;
    private LiveConfigIncomep incomeResponse;
    private boolean isBank;
    private BindBankAlipayInfop mBindBankAlipayInfop;
    private WithDrawMoneyDialog moneyDialog;
    private PayOnClickListener payOnClickListener;
    private TextView tv_info;
    private TextView tv_name;
    private TextView tv_pay;
    private TextView tv_pay_free;
    private TextView tv_tips;
    private TextView tv_tips_two;

    /* renamed from: com.seven.movie.pay.mvp.ui.widget.BindBankView$PayOnClickListener */
    /* loaded from: classes2.dex */
    public interface PayOnClickListener {
        void payOnClick(String str);
    }

    public BindBankView(Context context) {
        this(context, null);
    }

    public BindBankView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BindBankView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isBank = false;
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_bind_bank, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.feedBackServiceBizService = (FeedBackServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
        this.bv_bank_card = (BindView) findViewById(C5080R.C5085id.bv_bank_card);
        this.bv_bank_name = (BindView) findViewById(C5080R.C5085id.bv_bank_name);
        this.tv_name = (TextView) findViewById(C5080R.C5085id.tv_name);
        this.edt_money = (EditText) findViewById(C5080R.C5085id.edt_money);
        this.tv_tips = (TextView) findViewById(C5080R.C5085id.tv_tips);
        this.tv_info = (TextView) findViewById(C5080R.C5085id.tv_info);
        this.tv_pay = (TextView) findViewById(C5080R.C5085id.tv_pay);
        this.tv_pay_free = (TextView) findViewById(C5080R.C5085id.tv_pay_free);
        this.tv_tips_two = (TextView) findViewById(C5080R.C5085id.tv_tips_two);
        initEdtMoneyView();
    }

    public void initEdtMoneyView() {
        this.moneyDialog = new WithDrawMoneyDialog(AppManager.getAppManager().getTopActivity());
        this.moneyDialog.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.-$$Lambda$BindBankView$FYsLaZFJ78tQaPuspaYbYI5RZHw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindBankView.this.lambda$initEdtMoneyView$0$BindBankView(view);
            }
        });
        this.edt_money.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.pay.mvp.ui.widget.BindBankView.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                BindBankView.this.setSelectBtn(editable.toString().length() > 0);
            }
        });
        TextStyleUtils.setSelectStyleText(getContext(), "4.如有疑问，请联系客服", "联系客服", C5080R.C5083color.theme, this.tv_info, new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.BindBankView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BindBankView.this.feedBackServiceBizService.validateWorkOrder(5, "提现", true, 0, "", "", 0, "");
            }
        });
        this.tv_pay.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.BindBankView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BindBankView bindBankView = BindBankView.this;
                bindBankView.payInfo(NumberUtils.getStrintToInt(bindBankView.edt_money.getText().toString().trim()));
            }
        });
    }

    public /* synthetic */ void lambda$initEdtMoneyView$0$BindBankView(View view) {
        PayOnClickListener payOnClickListener = this.payOnClickListener;
        if (payOnClickListener != null) {
            payOnClickListener.payOnClick((this.moneyDialog.getWithMoney() / 100) + "");
        }
        this.moneyDialog.dismiss();
    }

    public void payInfo(int i) {
        String str = "提现功能正在维护中，请稍后再试";
        if (this.incomeResponse == null) {
            ToastUtils.showShort(str);
            return;
        }
        Integer[] unionpay = this.isBank ? SessionManager.getDefault().getSessionUser().getUnionpay() : SessionManager.getDefault().getSessionUser().getAlipay();
        if (unionpay.length < 2 || TimesUtils.isTimeWithIn(unionpay[0].intValue(), unionpay[1].intValue())) {
            str = null;
            int i2 = i * 100;
            LiveConfigp bank = this.isBank ? this.incomeResponse.getBank() : this.incomeResponse.getAlipay();
            if (bank.isSwitch()) {
                if (this.incomeResponse.getWithdrawAmount().longValue() == 0) {
                    str = "无可提现金额";
                } else if (this.incomeResponse.getWithdrawAmount().longValue() < i2) {
                    str = "可提现金额不足，无法提现";
                } else if (i2 < bank.getPerMinAmount()) {
                    str = String.format("最低提现金额为%d", Integer.valueOf(bank.getPerMinAmountDollar()));
                } else if (i2 % bank.getPerCardinalNumber() != 0) {
                    str = String.format("提现金额至少为%d的倍数", Integer.valueOf(bank.getPerCardinalNumberDollar()));
                } else if (i2 < bank.getPerMinAmount() || i2 > bank.getPerMaxAmount()) {
                    str = String.format("单笔提现金额需在%d~%d元之间", Integer.valueOf(bank.getPerMinAmountDollar()), Integer.valueOf(bank.getPerMaxAmountDollar()));
                }
            }
            if (str != null) {
                JumpDialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
                jumpDialog.setTtitle("温馨提示");
                jumpDialog.setContent(str);
                jumpDialog.show();
                jumpDialog.setStatus(1);
                return;
            }
            this.moneyDialog.show();
            int perTaxRate = (i2 / 100) * bank.getPerTaxRate();
            this.moneyDialog.setText(i2, perTaxRate, i2 - perTaxRate);
            return;
        }
        ToastUtils.showShort("目前仅支持北京时间" + unionpay[0] + HelpFormatter.DEFAULT_OPT_PREFIX + unionpay[1] + "点提现");
    }

    public void setBindBankData(BindBankAlipayInfop bindBankAlipayInfop) {
        this.mBindBankAlipayInfop = bindBankAlipayInfop;
        this.isBank = true;
        this.bv_bank_card.setTextName(ArmsUtils.getString(getContext(), C5080R.string.bank_card));
        this.bv_bank_name.setTextName(ArmsUtils.getString(getContext(), C5080R.string.bank_name));
        this.bv_bank_card.setText(HideUtils.hideAliAccount(bindBankAlipayInfop.getBankAccount()));
        this.bv_bank_name.setText(StringUtils.emptyString(bindBankAlipayInfop.getBankName()));
        setPayTime();
    }

    public void setAlipayData(BindBankAlipayInfop bindBankAlipayInfop) {
        this.mBindBankAlipayInfop = bindBankAlipayInfop;
        this.isBank = false;
        this.bv_bank_card.setTextName(ArmsUtils.getString(getContext(), C5080R.string.alipay_account));
        this.bv_bank_name.setTextName(ArmsUtils.getString(getContext(), C5080R.string.alipay_name));
        this.bv_bank_card.setText(HideUtils.hideAliAccount(bindBankAlipayInfop.getAlipayAccount()));
        this.bv_bank_name.setText(HideUtils.hideName(bindBankAlipayInfop.getAlipayName()));
        setPayTime();
    }

    public void setIncomeInfo(LiveConfigIncomep liveConfigIncomep) {
        this.incomeResponse = liveConfigIncomep;
        LiveConfigp bank = this.isBank ? liveConfigIncomep.getBank() : liveConfigIncomep.getAlipay();
        setTipsNote(bank.getPerMinAmountDollar(), bank.getPerMaxAmountDollar(), bank.getPerCardinalNumberDollar(), bank.getPerFrequency(), bank.getPerTotalAmountDollar(), bank.getPerTaxRate());
        TextView textView = this.tv_pay_free;
        textView.setText("手续费 " + bank.getPerTaxRate() + "%");
    }

    public void setPayTime() {
        Integer[] unionpay = this.isBank ? SessionManager.getDefault().getSessionUser().getUnionpay() : SessionManager.getDefault().getSessionUser().getAlipay();
        if (unionpay.length >= 2) {
            this.tv_tips_two.setVisibility(0);
            TextView textView = this.tv_tips_two;
            textView.setText("5.目前仅在北京时间" + unionpay[0] + HelpFormatter.DEFAULT_OPT_PREFIX + unionpay[1] + "点可以提现，其他时间内无法提现");
            return;
        }
        this.tv_tips_two.setVisibility(8);
    }

    private void setTipsNote(int i, int i2, int i3, int i4, int i5, int i6) {
        TextView textView = this.tv_tips;
        String string = getResources().getString(C5080R.string.buy_withraw_tips);
        textView.setText(String.format(string, i + "", i2 + "", i3 + "", i6 + ""));
    }

    public void setSelectBtn(boolean z) {
        this.tv_pay.setEnabled(z);
        this.tv_pay.setBackgroundResource(z ? C5080R.C5084drawable.btn_white_nomal : C5080R.C5084drawable.btn_white_enable_nomal);
        this.tv_pay.setTextColor(ContextCompat.getColor(getContext(), z ? C5080R.C5083color.color_btn_text : C5080R.C5083color.public_white));
    }

    public void setPayOnClickListener(PayOnClickListener payOnClickListener) {
        this.payOnClickListener = payOnClickListener;
    }

    public String getBinkAccount() {
        return this.mBindBankAlipayInfop.getBankAccount();
    }

    public String getBankName() {
        return this.mBindBankAlipayInfop.getBankUserName();
    }

    public String getAlipayAccount() {
        return this.mBindBankAlipayInfop.getAlipayAccount();
    }

    public String getAlipayName() {
        return this.mBindBankAlipayInfop.getAlipayName();
    }
}
