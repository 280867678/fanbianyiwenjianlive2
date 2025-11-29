package com.seven.movie.pay.mvp.ui.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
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
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigp;
import org.apache.commons.cli.HelpFormatter;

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
        this.isBank = null;
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_bind_bank, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.feedBackServiceBizService = (FeedBackServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
        this.bv_bank_card = (BindView) findViewById(R.id.bv_bank_card);
        this.bv_bank_name = (BindView) findViewById(R.id.bv_bank_name);
        this.tv_name = (TextView) findViewById(R.id.tv_name);
        this.edt_money = (EditText) findViewById(R.id.edt_money);
        this.tv_tips = (TextView) findViewById(R.id.tv_tips);
        this.tv_info = (TextView) findViewById(R.id.tv_info);
        this.tv_pay = (TextView) findViewById(R.id.tv_pay);
        this.tv_pay_free = (TextView) findViewById(R.id.tv_pay_free);
        this.tv_tips_two = (TextView) findViewById(R.id.tv_tips_two);
        initEdtMoneyView();
    }

    public void initEdtMoneyView() {
        this.moneyDialog = new WithDrawMoneyDialog(AppManager.getAppManager().getTopActivity());
        this.moneyDialog.setOnClickListener(new -$$Lambda$BindBankView$FYsLaZFJ78tQaPuspaYbYI5RZHw());
        this.edt_money.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void afterTextChanged(Editable editable) {
                BindBankView.this.setSelectBtn(editable.toString().length() > null ? true : null);
            }
        });
        TextStyleUtils.setSelectStyleText(getContext(), "4.如有疑问，请联系客服", "联系客服", R.color.theme, this.tv_info, new OnClickListener() {
            public void onClick(View view) {
                BindBankView.this.feedBackServiceBizService.validateWorkOrder(5, "提现", true, 0, "", "", 0, "");
            }
        });
        this.tv_pay.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = BindBankView.this;
                view.payInfo(NumberUtils.getStrintToInt(view.edt_money.getText().toString().trim()));
            }
        });
    }

    public /* synthetic */ void lambda$initEdtMoneyView$0$BindBankView(View view) {
        view = this.payOnClickListener;
        if (view != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.moneyDialog.getWithMoney() / 100);
            stringBuilder.append("");
            view.payOnClick(stringBuilder.toString());
        }
        this.moneyDialog.dismiss();
    }

    public void payInfo(int i) {
        String str = "提现功能正在维护中，请稍后再试";
        if (this.incomeResponse == null) {
            ToastUtils.showShort(str);
            return;
        }
        Integer[] unionpay;
        if (this.isBank) {
            unionpay = SessionManager.getDefault().getSessionUser().getUnionpay();
        } else {
            unionpay = SessionManager.getDefault().getSessionUser().getAlipay();
        }
        if (unionpay.length < 2 || TimesUtils.isTimeWithIn(unionpay[0].intValue(), unionpay[1].intValue())) {
            i *= 100;
            LiveConfigp bank = this.isBank ? this.incomeResponse.getBank() : this.incomeResponse.getAlipay();
            if (bank.isSwitch()) {
                if (this.incomeResponse.getWithdrawAmount().longValue() == 0) {
                    str = "无可提现金额";
                } else if (this.incomeResponse.getWithdrawAmount().longValue() < ((long) i)) {
                    str = "可提现金额不足，无法提现";
                } else if (i < bank.getPerMinAmount()) {
                    str = String.format("最低提现金额为%d", new Object[]{Integer.valueOf(bank.getPerMinAmountDollar())});
                } else if (i % bank.getPerCardinalNumber() != 0) {
                    str = String.format("提现金额至少为%d的倍数", new Object[]{Integer.valueOf(bank.getPerCardinalNumberDollar())});
                } else {
                    if (i >= bank.getPerMinAmount()) {
                        if (i <= bank.getPerMaxAmount()) {
                            str = null;
                        }
                    }
                    str = String.format("单笔提现金额需在%d~%d元之间", new Object[]{Integer.valueOf(bank.getPerMinAmountDollar()), Integer.valueOf(bank.getPerMaxAmountDollar())});
                }
            }
            if (str != null) {
                i = new JumpDialog(AppManager.getAppManager().getTopActivity());
                i.setTtitle("温馨提示");
                i.setContent(str);
                i.show();
                i.setStatus(1);
                return;
            }
            this.moneyDialog.show();
            int perTaxRate = (i / 100) * bank.getPerTaxRate();
            this.moneyDialog.setText(i, perTaxRate, i - perTaxRate);
            return;
        }
        i = new StringBuilder();
        i.append("目前仅支持北京时间");
        i.append(unionpay[0]);
        i.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        i.append(unionpay[1]);
        i.append("点提现");
        ToastUtils.showShort(i.toString());
    }

    public void setBindBankData(BindBankAlipayInfop bindBankAlipayInfop) {
        this.mBindBankAlipayInfop = bindBankAlipayInfop;
        this.isBank = true;
        this.bv_bank_card.setTextName(ArmsUtils.getString(getContext(), R.string.bank_card));
        this.bv_bank_name.setTextName(ArmsUtils.getString(getContext(), R.string.bank_name));
        this.bv_bank_card.setText(HideUtils.hideAliAccount(bindBankAlipayInfop.getBankAccount()));
        this.bv_bank_name.setText(StringUtils.emptyString(bindBankAlipayInfop.getBankName()));
        setPayTime();
    }

    public void setAlipayData(BindBankAlipayInfop bindBankAlipayInfop) {
        this.mBindBankAlipayInfop = bindBankAlipayInfop;
        this.isBank = false;
        this.bv_bank_card.setTextName(ArmsUtils.getString(getContext(), R.string.alipay_account));
        this.bv_bank_name.setTextName(ArmsUtils.getString(getContext(), R.string.alipay_name));
        this.bv_bank_card.setText(HideUtils.hideAliAccount(bindBankAlipayInfop.getAlipayAccount()));
        this.bv_bank_name.setText(HideUtils.hideName(bindBankAlipayInfop.getAlipayName()));
        setPayTime();
    }

    public void setIncomeInfo(LiveConfigIncomep liveConfigIncomep) {
        this.incomeResponse = liveConfigIncomep;
        liveConfigIncomep = this.isBank ? liveConfigIncomep.getBank() : liveConfigIncomep.getAlipay();
        setTipsNote(liveConfigIncomep.getPerMinAmountDollar(), liveConfigIncomep.getPerMaxAmountDollar(), liveConfigIncomep.getPerCardinalNumberDollar(), liveConfigIncomep.getPerFrequency(), liveConfigIncomep.getPerTotalAmountDollar(), liveConfigIncomep.getPerTaxRate());
        TextView textView = this.tv_pay_free;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("手续费 ");
        stringBuilder.append(liveConfigIncomep.getPerTaxRate());
        stringBuilder.append("%");
        textView.setText(stringBuilder.toString());
    }

    public void setPayTime() {
        Integer[] unionpay;
        if (this.isBank) {
            unionpay = SessionManager.getDefault().getSessionUser().getUnionpay();
        } else {
            unionpay = SessionManager.getDefault().getSessionUser().getAlipay();
        }
        if (unionpay.length >= 2) {
            this.tv_tips_two.setVisibility(0);
            TextView textView = this.tv_tips_two;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("5.目前仅在北京时间");
            stringBuilder.append(unionpay[0]);
            stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
            stringBuilder.append(unionpay[1]);
            stringBuilder.append("点可以提现，其他时间内无法提现");
            textView.setText(stringBuilder.toString());
            return;
        }
        this.tv_tips_two.setVisibility(8);
    }

    private void setTipsNote(int i, int i2, int i3, int i4, int i5, int i6) {
        i4 = this.tv_tips;
        i5 = getResources().getString(R.string.buy_withraw_tips);
        Object[] objArr = new Object[4];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        i = "";
        stringBuilder.append(i);
        objArr[0] = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(i2);
        stringBuilder.append(i);
        objArr[1] = stringBuilder.toString();
        i2 = new StringBuilder();
        i2.append(i3);
        i2.append(i);
        objArr[2] = i2.toString();
        i2 = new StringBuilder();
        i2.append(i6);
        i2.append(i);
        objArr[3] = i2.toString();
        i4.setText(String.format(i5, objArr));
    }

    public void setSelectBtn(boolean z) {
        this.tv_pay.setEnabled(z);
        this.tv_pay.setBackgroundResource(z ? R.drawable.btn_white_nomal : R.drawable.btn_white_enable_nomal);
        this.tv_pay.setTextColor(ContextCompat.getColor(getContext(), z ? R.color.color_btn_text : R.color.public_white));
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
