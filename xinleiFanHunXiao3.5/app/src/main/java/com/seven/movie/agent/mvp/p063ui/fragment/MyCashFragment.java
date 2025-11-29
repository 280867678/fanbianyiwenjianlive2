package com.seven.movie.agent.mvp.p063ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.contract.MyCashContract;
import com.seven.movie.agent.mvp.presenter.MyCashPresenter;
import com.seven.movie.agent.p062di.component.DaggerMyCashComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.OtherAppLinkUtils;
import com.seven.movie.commonres.utils.MathUtils;
import com.seven.movie.commonres.widget.dialog.PasswordKeyboardDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import org.apache.commons.cli.HelpFormatter;
import org.slf4j.Marker;

@Route(path = RouterHub.AGENT_MYCASH)
/* renamed from: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment */
/* loaded from: classes9.dex */
public class MyCashFragment extends HLWBaseFragment<MyCashPresenter> implements MyCashContract.View {
    @BindView(2131427512)
    EditText etInputAmount;
    @BindView(2131427513)
    TextView etInputPotato;
    @BindView(2131427604)
    ImageView ivAmountClear;
    @BindView(2131427613)
    ImageView ivCodeIcon;
    @BindView(2131428231)
    TextView mTvExchange;
    @BindView(2131428144)
    TextView mTvMoneyMark;
    PasswordKeyboardDialog pDialog;
    private SessionSysConfig sysConfig;
    @BindView(2131428056)
    TextView tvActualAmount;
    @BindView(2131428070)
    TextView tvBalance;
    @BindView(2131428082)
    TextView tvCodeAmount;
    @BindView(2131428083)
    TextView tvCodeName;
    @BindView(2131428092)
    TextView tvDefine;
    @BindView(2131428126)
    TextView tvInputAdd;
    @BindView(2131428151)
    TextView tvNum;
    @BindView(2131428165)
    TextView tvOutAll;
    @BindView(2131428174)
    TextView tvPoundage;
    @BindView(2131428178)
    TextView tvPrompt;
    @BindView(2131428179)
    TextView tvPromptTwo;
    @BindView(2131428183)
    TextView tvRates;
    @BindView(2131428230)
    TextView tvWalletDown;
    @BindView(2131428233)
    TextView tvWhiteBook;
    public boolean isAmount = false;
    private String country = "中国大陆";
    private String countryCode = "86";

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void hidePotatoClear() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void showPotatoClear() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyCashComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(getString(C3715R.string.cash_title));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        super.onRightTitleClick();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3715R.C3722layout.activity_my_new_cash, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initLoadingView();
        initView();
    }

    public void initView() {
        initEdit();
        this.tvNum.setText(SessionManager.getDefault().getSessionUser().getCountryCode());
        this.etInputPotato.setText(StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getCellphone()));
        this.sysConfig = SessionManager.getDefault().getSessionSysConfig();
        this.tvWhiteBook.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (TextUtils.isEmpty(MyCashFragment.this.sysConfig.getBlockChainWhiteUrl())) {
                    MyCashFragment.this.showMessage("正在获取数据中");
                } else {
                    OtherAppLinkUtils.openURL(MyCashFragment.this.getActivity(), MyCashFragment.this.getActivity(), MyCashFragment.this.sysConfig.getBlockChainWhiteUrl());
                }
            }
        });
        this.ivAmountClear.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                MyCashFragment.this.etInputAmount.setText("");
            }
        });
        this.tvOutAll.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ((MyCashPresenter) ((BaseFragment) MyCashFragment.this).mPresenter).setOnClickOutAllEvent();
            }
        });
        this.mTvExchange.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((MyCashPresenter) ((BaseFragment) MyCashFragment.this).mPresenter).getPromotionOTCToken();
            }
        });
        this.tvDefine.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ((MyCashPresenter) ((BaseFragment) MyCashFragment.this).mPresenter).setOnClickWithDrawEvent();
            }
        });
        Integer[] otc = SessionManager.getDefault().getSessionUser().getOtc();
        if (otc.length >= 2) {
            this.tvPromptTwo.setVisibility(0);
            TextView textView = this.tvPromptTwo;
            textView.setText("9.目前仅在北京时间" + otc[0] + HelpFormatter.DEFAULT_OPT_PREFIX + otc[1] + "点可以提现，其他时间内无法提现");
            return;
        }
        this.tvPromptTwo.setVisibility(8);
    }

    public void inputPassword() {
        if (this.pDialog == null) {
            this.pDialog = new PasswordKeyboardDialog(getActivity());
        }
        this.pDialog.setPasswordKeyBoardListener(new PasswordKeyboardDialog.PasswordKeyBoardListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment.6
            @Override // com.seven.movie.commonres.widget.dialog.PasswordKeyboardDialog.PasswordKeyBoardListener
            public void inputFinish() {
                ((MyCashPresenter) ((BaseFragment) MyCashFragment.this).mPresenter).setOnClickinputFinishEvent(MyCashFragment.this.pDialog.getPassword());
            }

            @Override // com.seven.movie.commonres.widget.dialog.PasswordKeyboardDialog.PasswordKeyBoardListener
            public void forgetPassword() {
                MyCashFragment.this.disimissDialog();
                Bundle bundle = new Bundle();
                bundle.putBoolean("type", true);
                SessionManager.getDefault().setModifyPayPasswordStatus(12);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_MODIF_YPAY_PASSWORD, bundle);
            }
        });
        this.pDialog.show();
    }

    private void initEdit() {
        this.etInputPotato.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment.7
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                ((MyCashPresenter) ((BaseFragment) MyCashFragment.this).mPresenter).inputPotato(editable);
                MyCashFragment.this.setDefineState();
            }
        });
        this.etInputAmount.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.agent.mvp.ui.fragment.MyCashFragment.8
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                ((MyCashPresenter) ((BaseFragment) MyCashFragment.this).mPresenter).inputAmount(editable);
                MyCashFragment.this.setDefineState();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefineState() {
        this.tvDefine.setSelected(this.isAmount);
        this.tvDefine.setEnabled(this.isAmount);
    }

    private void setAmountWithInput(String str) {
        try {
            if (((MyCashPresenter) this.mPresenter).cashConfigp != null) {
                double parseDouble = Double.parseDouble(str);
                String div = MathUtils.div(parseDouble, ((MyCashPresenter) this.mPresenter).cashConfigp.getExchangeRate(), 4);
                String mul = MathUtils.mul(parseDouble, ((MyCashPresenter) this.mPresenter).cashConfigp.getHandlingFeeRate(), 4);
                String sub = MathUtils.sub(div, mul, 4);
                this.tvCodeAmount.setText(String.format(getString(C3715R.string.cash_code_amount), div, ((MyCashPresenter) this.mPresenter).cashConfigp.getCoinTypeEnum()));
                this.tvPoundage.setText(String.format(getString(C3715R.string.cash_poundage), mul, ((MyCashPresenter) this.mPresenter).cashConfigp.getCoinTypeEnum()));
                this.tvActualAmount.setText(String.format(getString(C3715R.string.cash_actual_amount), sub, ((MyCashPresenter) this.mPresenter).cashConfigp.getCoinTypeEnum()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void setValue(CashConfigp cashConfigp) {
        this.tvCodeName.setText(String.format(getString(C3715R.string.cash_poc_coin), cashConfigp.getCoinTypeEnum()));
        this.tvWhiteBook.setText(String.format(getString(C3715R.string.cash_white_book), cashConfigp.getCoinTypeEnum()));
        this.etInputAmount.setHint(String.format(getString(C3715R.string.cash_min_amount), Integer.toString(cashConfigp.getMinExchangeMoney())));
        this.tvPrompt.setText(String.format(getString(C3715R.string.cash_prompt), cashConfigp.getCoinTypeEnum()));
        this.tvCodeAmount.setText(String.format(getString(C3715R.string.cash_code_amount), "0", cashConfigp.getCoinTypeEnum()));
        this.tvPoundage.setText(String.format(getString(C3715R.string.cash_poundage), "0", cashConfigp.getCoinTypeEnum()));
        this.tvActualAmount.setText(String.format(getString(C3715R.string.cash_actual_amount), "0", cashConfigp.getCoinTypeEnum()));
        this.tvRates.setText(String.format(getString(C3715R.string.cash_rates), MathUtils.round(Double.toString(cashConfigp.getExchangeRate()), 4), cashConfigp.getCoinTypeEnum()));
        this.mTvExchange.getPaint().setFlags(8);
        this.mTvExchange.getPaint().setAntiAlias(true);
        this.mTvExchange.setText(cashConfigp.getOtcName());
        this.tvInputAdd.setText(String.format(getResources().getString(C3715R.string.wallet_exchange_account), cashConfigp.getOtcName()));
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void setBalance(String str) {
        this.tvBalance.setText(String.format(getString(C3715R.string.cash_balance), str));
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void startOTCActivity() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 5);
        bundle.putString(ApiConstant.SMALL_WEB.ALIAS, SessionManager.getDefault().getSessionSysConfig().getOTCTAppId());
        Utils.navigation(getActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void setCountry(String str) {
        this.country = str;
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void setCountryCode(String str) {
        this.countryCode = str;
        TextView textView = this.tvNum;
        textView.setText(Marker.ANY_NON_NULL_MARKER + str);
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void setAccountSuccess() {
        inputPassword();
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void setInputAmount(int i) {
        this.etInputAmount.setText(Integer.toString(i));
        this.etInputAmount.setSelection(Integer.toString(i).length());
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public String getPotato() {
        return this.etInputPotato.getText().toString();
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public String getCountryCode() {
        return this.countryCode;
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public String getAmount() {
        return this.etInputAmount.getText().toString();
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void disimissDialog() {
        PasswordKeyboardDialog passwordKeyboardDialog = this.pDialog;
        if (passwordKeyboardDialog != null && passwordKeyboardDialog.isShowing()) {
            this.pDialog.dismiss();
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void showInputAmount(Editable editable) {
        this.ivAmountClear.setVisibility(0);
        this.isAmount = true;
        setAmountWithInput(editable.toString());
        this.mTvMoneyMark.setVisibility(0);
        this.etInputAmount.setTextSize(2, 20.0f);
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void hideInputAmount() {
        this.ivAmountClear.setVisibility(4);
        this.isAmount = false;
        setAmountWithInput("0");
        this.mTvMoneyMark.setVisibility(8);
        this.etInputAmount.setTextSize(2, 14.0f);
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.View
    public void refreshSysConfig() {
        this.sysConfig = SessionManager.getDefault().getSessionSysConfig();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        getActivity().finish();
    }
}
