package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.BankCardNumEditText;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class BuyView extends LinearLayout {
    private EditText edtText;
    private String hintText;
    InputFilter inputChineseCharacter;
    InputFilter inputFilter;
    private boolean isBankCode;
    private boolean isChineseCharacter;
    private boolean isShow;
    private BankCardNumEditText mBankCardNumEditText;
    private int maxNum;
    private String name;
    private View.OnClickListener onClickListener;
    private View.OnFocusChangeListener onFocusChangeListener;
    private RelativeLayout rlExpend;
    private TextView tvName;
    private TextView tvText;

    public BuyView(Context context) {
        this(context, null);
    }

    public BuyView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BuyView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.inputChineseCharacter = new InputFilter() { // from class: com.seven.movie.commonres.widget.BuyView.1
            Pattern pattern = Pattern.compile("[^a-zA-Z0-9\\u4E00-\\u9FA5_@.]");

            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
                if (!this.pattern.matcher(charSequence).find()) {
                    return null;
                }
                return "";
            }
        };
        this.inputFilter = new InputFilter() { // from class: com.seven.movie.commonres.widget.BuyView.2
            Pattern pattern = Pattern.compile("[^a-zA-Z0-9_@.]");

            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
                if (!this.pattern.matcher(charSequence).find()) {
                    return null;
                }
                return "";
            }
        };
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.BuyView);
        this.name = obtainStyledAttributes.getString(C4053R.styleable.BuyView_buy_name);
        this.hintText = obtainStyledAttributes.getString(C4053R.styleable.BuyView_buy_hint);
        this.isShow = obtainStyledAttributes.getBoolean(C4053R.styleable.BuyView_buy_expend_show, false);
        this.isBankCode = obtainStyledAttributes.getBoolean(C4053R.styleable.BuyView_buy_isBank_code, false);
        this.maxNum = obtainStyledAttributes.getInteger(C4053R.styleable.BuyView_buy_max_num, -1);
        this.isChineseCharacter = obtainStyledAttributes.getBoolean(C4053R.styleable.BuyView_buy_chinese_character, true);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.view_buy, (ViewGroup) null, false);
        this.tvName = (TextView) inflate.findViewById(C4053R.C4058id.tv_name);
        this.edtText = (EditText) inflate.findViewById(C4053R.C4058id.edt_text);
        this.rlExpend = (RelativeLayout) inflate.findViewById(C4053R.C4058id.rl_expand);
        this.tvText = (TextView) inflate.findViewById(C4053R.C4058id.tv_text);
        this.mBankCardNumEditText = (BankCardNumEditText) inflate.findViewById(C4053R.C4058id.edt_bank_text);
        initEditText();
        this.tvText.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$BuyView$4ypSFmUAZQLHWddjbpX4qtWV_EM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BuyView.this.lambda$initView$0$BuyView(view);
            }
        });
        addView(inflate);
        setTextName(this.name);
        setEdtHintText(this.hintText);
        showExpend(this.isShow);
        setBankCode(this.isBankCode);
        setMaxNum(this.maxNum);
    }

    public /* synthetic */ void lambda$initView$0$BuyView(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setEmailInput() {
        this.edtText.setFilters(new InputFilter[0]);
        this.edtText.setInputType(32);
        this.edtText.setKeyListener(DigitsKeyListener.getInstance("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ@."));
    }

    public void setMaxNum(int i) {
        if (i != -1) {
            if (this.isChineseCharacter) {
                this.edtText.setFilters(new InputFilter[]{this.inputChineseCharacter, new InputFilter.LengthFilter(i)});
            } else {
                this.edtText.setFilters(new InputFilter[]{this.inputFilter, new InputFilter.LengthFilter(i)});
            }
        } else if (this.isChineseCharacter) {
            this.edtText.setFilters(new InputFilter[]{this.inputChineseCharacter});
        } else {
            this.edtText.setFilters(new InputFilter[]{this.inputFilter});
        }
    }

    public void setTextChangeListener(BankCardNumEditText.OnWatcherListener onWatcherListener) {
        this.mBankCardNumEditText.setTextOnClickListener(onWatcherListener);
    }

    public void setTextName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.tvName.setText(str);
        } else {
            this.tvName.setText("");
        }
    }

    public void setEdtHintText(String str) {
        if (this.isBankCode) {
            if (!TextUtils.isEmpty(str)) {
                this.mBankCardNumEditText.setHint(str);
            } else {
                this.mBankCardNumEditText.setHint("请输入");
            }
        } else if (this.isShow) {
            if (!TextUtils.isEmpty(str)) {
                this.tvText.setHint(str);
            } else {
                this.tvText.setHint("请输入");
            }
        } else if (!TextUtils.isEmpty(str)) {
            this.edtText.setHint(str);
        } else {
            this.edtText.setHint("请输入");
        }
    }

    public void initEditText() {
        this.edtText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$BuyView$NhddRKDU7bwzgr2DIeLXiPk_bdY
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                BuyView.this.lambda$initEditText$1$BuyView(view, z);
            }
        });
        this.mBankCardNumEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$BuyView$1LpEiYMVrk4oOHDADp3qrGr4Lx4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                BuyView.this.lambda$initEditText$2$BuyView(view, z);
            }
        });
    }

    public /* synthetic */ void lambda$initEditText$1$BuyView(View view, boolean z) {
        View.OnFocusChangeListener onFocusChangeListener;
        if (z && (onFocusChangeListener = this.onFocusChangeListener) != null) {
            onFocusChangeListener.onFocusChange(view, true);
        }
    }

    public /* synthetic */ void lambda$initEditText$2$BuyView(View view, boolean z) {
        View.OnFocusChangeListener onFocusChangeListener;
        if (z && (onFocusChangeListener = this.onFocusChangeListener) != null) {
            onFocusChangeListener.onFocusChange(view, true);
        }
    }

    public void showExpend(boolean z) {
        int i = 0;
        this.rlExpend.setVisibility(z ? 0 : 8);
        this.tvText.setVisibility(z ? 0 : 8);
        EditText editText = this.edtText;
        if (z) {
            i = 8;
        }
        editText.setVisibility(i);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setTextView(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.tvText.setText(str);
        }
    }

    public EditText getEditTextView() {
        return this.edtText;
    }

    public String getEditText() {
        if (this.isBankCode) {
            return this.mBankCardNumEditText.getTextWithoutSpace().trim();
        }
        if (this.isShow) {
            return this.tvText.getText().toString().trim();
        }
        return this.edtText.getText().toString().trim();
    }

    public void setBankCode(boolean z) {
        if (z) {
            this.mBankCardNumEditText.setVisibility(0);
            this.edtText.setVisibility(8);
            return;
        }
        this.mBankCardNumEditText.setVisibility(8);
        this.edtText.setVisibility(0);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.onFocusChangeListener = onFocusChangeListener;
    }

    public boolean isChineseCharacter() {
        return this.isChineseCharacter;
    }

    public void setChineseCharacter(boolean z) {
        this.isChineseCharacter = z;
    }
}
