package com.seven.movie.pay.mvp.p097ui.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.BankCardNumEditText;
import com.seven.movie.commonres.widget.BuyView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.AddressListener;
import com.seven.movie.commonservice.dialog.service.BankInfoListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.req.BindBankInfoq;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.seven.movie.pay.mvp.ui.widget.UnbindBankView */
/* loaded from: classes2.dex */
public class UnbindBankView extends LinearLayout {
    BuyView bv_bank_account;
    BuyView bv_bank_area;
    BuyView bv_bank_name;
    BuyView bv_bank_open;
    BuyView bv_bank_user_name;
    private FeedBackServiceBizService feedBackServiceBizService;
    private boolean[] isTrue;
    private List<BankInfop> listps;
    private String mCity;
    private View.OnClickListener mOnClickListener;
    PopupWindowService mPopupWindowService;
    private String mProvince;
    private OnScrollToTopListener onScrollTopListener;
    private BankInfop selectedBankInfo;
    TextView text_apply;
    TextView tv_pay;
    TextView tv_tips_three;

    /* renamed from: com.seven.movie.pay.mvp.ui.widget.UnbindBankView$OnScrollToTopListener */
    /* loaded from: classes2.dex */
    public interface OnScrollToTopListener {
        void scrollTop();
    }

    public UnbindBankView(Context context) {
        this(context, null);
    }

    public UnbindBankView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UnbindBankView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isTrue = new boolean[5];
        initView();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_unbind_bank, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.feedBackServiceBizService = (FeedBackServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
        this.bv_bank_account = (BuyView) findViewById(C5080R.C5085id.bv_bank_account);
        this.bv_bank_name = (BuyView) findViewById(C5080R.C5085id.bv_bank_name);
        this.bv_bank_user_name = (BuyView) findViewById(C5080R.C5085id.bv_bank_user_name);
        this.bv_bank_area = (BuyView) findViewById(C5080R.C5085id.bv_bank_area);
        this.bv_bank_open = (BuyView) findViewById(C5080R.C5085id.bv_bank_open);
        this.text_apply = (TextView) findViewById(C5080R.C5085id.text_apply);
        this.tv_pay = (TextView) findViewById(C5080R.C5085id.tv_pay);
        this.tv_tips_three = (TextView) findViewById(C5080R.C5085id.tv_tips_three);
        Integer[] unionpay = SessionManager.getDefault().getSessionUser().getUnionpay();
        if (unionpay.length >= 2) {
            this.tv_tips_three.setVisibility(0);
            TextView textView = this.tv_tips_three;
            textView.setText("3.目前仅在北京时间" + unionpay[0] + HelpFormatter.DEFAULT_OPT_PREFIX + unionpay[1] + "点可以提现，其他时间内无法提现");
        } else {
            this.tv_tips_three.setVisibility(8);
        }
        setOnTextChange();
    }

    public void setOnTextChange() {
        TextStyleUtils.setSelectStyleText(getContext(), "2.一旦提交后不能修改，如需要修改请联系客服", "联系客服", C5080R.C5083color.theme, this.text_apply, new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.UnbindBankView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UnbindBankView.this.feedBackServiceBizService.validateWorkOrder(5, "提现", true, 0, "", "", 0, "");
            }
        });
        this.bv_bank_account.setTextChangeListener(new BankCardNumEditText.OnWatcherListener() { // from class: com.seven.movie.pay.mvp.ui.widget.-$$Lambda$UnbindBankView$tlLXaGP60KLUxrCbZgL8_x-XK5A
            @Override // com.seven.movie.commonres.widget.BankCardNumEditText.OnWatcherListener
            public final void setSelectListener(boolean z) {
                UnbindBankView.this.lambda$setOnTextChange$0$UnbindBankView(z);
            }
        });
        this.bv_bank_user_name.getEditTextView().addTextChangedListener(new BankTextWatcher(1));
        this.bv_bank_open.getEditTextView().addTextChangedListener(new BankTextWatcher(2));
        this.bv_bank_name.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.-$$Lambda$UnbindBankView$2cJtw0x5WtaT2K7Qwn9Gc2q4xJA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnbindBankView.this.lambda$setOnTextChange$1$UnbindBankView(view);
            }
        });
        this.bv_bank_area.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.-$$Lambda$UnbindBankView$lxoX356DdRn6ZK2dcEnouTCAtgk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnbindBankView.this.lambda$setOnTextChange$2$UnbindBankView(view);
            }
        });
        this.tv_pay.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.-$$Lambda$UnbindBankView$I1bDUfp19ngLhaTJy2AaMTMxZu8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnbindBankView.this.lambda$setOnTextChange$3$UnbindBankView(view);
            }
        });
    }

    public /* synthetic */ void lambda$setOnTextChange$0$UnbindBankView(boolean z) {
        this.isTrue[0] = z;
        enableBindBtn();
    }

    public /* synthetic */ void lambda$setOnTextChange$1$UnbindBankView(View view) {
        List<BankInfop> list = this.listps;
        if (list == null || list.size() <= 0) {
            ToastUtils.showShort("银行信息不存在");
            return;
        }
        OnScrollToTopListener onScrollToTopListener = this.onScrollTopListener;
        if (onScrollToTopListener != null) {
            onScrollToTopListener.scrollTop();
        }
        this.mPopupWindowService.bankView(AppManager.getAppManager().getTopActivity(), this.listps, new BankInfoListener() { // from class: com.seven.movie.pay.mvp.ui.widget.UnbindBankView.2
            @Override // com.seven.movie.commonservice.dialog.service.BankInfoListener
            public void onSelect(@Nullable BankInfop bankInfop) {
                UnbindBankView.this.selectedBankInfo = bankInfop;
                UnbindBankView.this.bv_bank_name.setTextView(bankInfop.getBankName());
                UnbindBankView.this.isTrue[3] = true;
                UnbindBankView.this.enableBindBtn();
            }
        });
    }

    public /* synthetic */ void lambda$setOnTextChange$2$UnbindBankView(View view) {
        OnScrollToTopListener onScrollToTopListener = this.onScrollTopListener;
        if (onScrollToTopListener != null) {
            onScrollToTopListener.scrollTop();
        }
        this.mPopupWindowService.addressShowView(AppManager.getAppManager().getTopActivity(), new AddressListener() { // from class: com.seven.movie.pay.mvp.ui.widget.UnbindBankView.3
            @Override // com.seven.movie.commonservice.dialog.service.AddressListener
            public void getAddress(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                if (str.equals(str2)) {
                    BuyView buyView = UnbindBankView.this.bv_bank_area;
                    buyView.setTextView(str2 + str3);
                } else {
                    BuyView buyView2 = UnbindBankView.this.bv_bank_area;
                    buyView2.setTextView(str + str2 + str3);
                }
                UnbindBankView.this.mProvince = str;
                UnbindBankView.this.mCity = str2;
                UnbindBankView.this.isTrue[4] = true;
                UnbindBankView.this.enableBindBtn();
            }
        });
    }

    public /* synthetic */ void lambda$setOnTextChange$3$UnbindBankView(View view) {
        View.OnClickListener onClickListener = this.mOnClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        OnScrollToTopListener onScrollToTopListener = this.onScrollTopListener;
        if (onScrollToTopListener != null) {
            onScrollToTopListener.scrollTop();
        }
    }

    public void setList(List<BankInfop> list) {
        this.listps = list;
    }

    /* renamed from: com.seven.movie.pay.mvp.ui.widget.UnbindBankView$BankTextWatcher */
    /* loaded from: classes2.dex */
    public class BankTextWatcher implements TextWatcher {
        private int position;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public BankTextWatcher(int i) {
            this.position = i;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().trim().length() > 0) {
                UnbindBankView.this.isTrue[this.position] = true;
            } else {
                UnbindBankView.this.isTrue[this.position] = false;
            }
            UnbindBankView.this.enableBindBtn();
        }
    }

    public boolean getEnableBtn() {
        int i = 0;
        while (true) {
            boolean[] zArr = this.isTrue;
            if (i >= zArr.length) {
                return true;
            }
            if (!zArr[i]) {
                return false;
            }
            i++;
        }
    }

    public void enableBindBtn() {
        this.tv_pay.setEnabled(getEnableBtn());
        this.tv_pay.setBackgroundResource(getEnableBtn() ? C5080R.C5084drawable.btn_white_nomal : C5080R.C5084drawable.btn_white_enable_nomal);
        this.tv_pay.setTextColor(ContextCompat.getColor(getContext(), getEnableBtn() ? C5080R.C5083color.color_btn_text : C5080R.C5083color.public_white));
    }

    public void setOnScrollTopListener(OnScrollToTopListener onScrollToTopListener) {
        this.onScrollTopListener = onScrollToTopListener;
    }

    public void setPayClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public BindBankInfoq getBankInfo() {
        BindBankInfoq bindBankInfoq = new BindBankInfoq();
        bindBankInfoq.setBankAccount(this.bv_bank_account.getEditText());
        bindBankInfoq.setBankCity(StringUtils.emptyString(this.mCity));
        bindBankInfoq.setBankCode(StringUtils.emptyString(this.selectedBankInfo.getBankCode()));
        bindBankInfoq.setBankName(StringUtils.emptyString(this.selectedBankInfo.getBankName()));
        bindBankInfoq.setBankOpen(this.bv_bank_open.getEditText());
        bindBankInfoq.setBankProvince(StringUtils.emptyString(this.mProvince));
        bindBankInfoq.setBankUserName(this.bv_bank_user_name.getEditText());
        return bindBankInfoq;
    }
}
