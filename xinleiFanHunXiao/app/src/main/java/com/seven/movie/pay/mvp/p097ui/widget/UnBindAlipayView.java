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
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.BuyView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.C5080R;
import org.apache.commons.cli.HelpFormatter;

/* renamed from: com.seven.movie.pay.mvp.ui.widget.UnBindAlipayView */
/* loaded from: classes2.dex */
public class UnBindAlipayView extends LinearLayout {
    BuyView bv_alipay_account;
    BuyView bv_alipay_name;
    private FeedBackServiceBizService feedBackServiceBizService;
    private boolean[] isTrue;
    private View.OnClickListener onClickListener;
    private OnScrollToTopListener onScrollTopListener;
    TextView text_apply;
    TextView tv_pay;
    TextView tv_tips_time;

    /* renamed from: com.seven.movie.pay.mvp.ui.widget.UnBindAlipayView$OnScrollToTopListener */
    /* loaded from: classes2.dex */
    public interface OnScrollToTopListener {
        void scrollTop();
    }

    public UnBindAlipayView(Context context) {
        this(context, null);
    }

    public UnBindAlipayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UnBindAlipayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isTrue = new boolean[2];
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_unbind_alipay_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.feedBackServiceBizService = (FeedBackServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
        this.bv_alipay_account = (BuyView) findViewById(C5080R.C5085id.bv_alipay_account);
        this.bv_alipay_name = (BuyView) findViewById(C5080R.C5085id.bv_alipay_name);
        this.text_apply = (TextView) findViewById(C5080R.C5085id.text_apply);
        this.tv_pay = (TextView) findViewById(C5080R.C5085id.tv_pay);
        this.tv_tips_time = (TextView) findViewById(C5080R.C5085id.tv_tips_time);
        initData();
    }

    public void initData() {
        Integer[] alipay = SessionManager.getDefault().getSessionUser().getAlipay();
        if (alipay.length >= 2) {
            this.tv_tips_time.setVisibility(0);
            TextView textView = this.tv_tips_time;
            textView.setText("4.目前仅在北京时间" + alipay[0] + HelpFormatter.DEFAULT_OPT_PREFIX + alipay[1] + "点可以提现，其他时间内无法提现");
        } else {
            this.tv_tips_time.setVisibility(8);
        }
        this.bv_alipay_account.getEditTextView().addTextChangedListener(new AliPayTextWatcher(0));
        this.bv_alipay_name.getEditTextView().addTextChangedListener(new AliPayTextWatcher(1));
        this.tv_pay.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.-$$Lambda$UnBindAlipayView$P9yrdl1keVo2UVdF1FwZdGvRSF8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnBindAlipayView.this.lambda$initData$0$UnBindAlipayView(view);
            }
        });
        TextStyleUtils.setSelectStyleText(getContext(), "3.一旦提交后不能修改，如需要修改请联系客服", "联系客服", C5080R.C5083color.theme, this.text_apply, new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.UnBindAlipayView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UnBindAlipayView.this.feedBackServiceBizService.validateWorkOrder(5, "提现", true, 0, "", "", 0, "");
            }
        });
    }

    public /* synthetic */ void lambda$initData$0$UnBindAlipayView(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setPayListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    /* renamed from: com.seven.movie.pay.mvp.ui.widget.UnBindAlipayView$AliPayTextWatcher */
    /* loaded from: classes2.dex */
    public class AliPayTextWatcher implements TextWatcher {
        private int position;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public AliPayTextWatcher(int i) {
            this.position = i;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().length() > 0) {
                UnBindAlipayView.this.isTrue[this.position] = true;
            } else {
                UnBindAlipayView.this.isTrue[this.position] = false;
            }
            UnBindAlipayView.this.enableBindBtn();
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

    public String getAccountName() {
        return this.bv_alipay_account.getEditText();
    }

    public String getName() {
        return this.bv_alipay_name.getEditText();
    }

    public void setOnScrollTopListener(OnScrollToTopListener onScrollToTopListener) {
        this.onScrollTopListener = onScrollToTopListener;
    }
}
