package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.InputFilter;
import android.text.InputFilter.LengthFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.widget.BankCardNumEditText.OnWatcherListener;
import java.util.regex.Pattern;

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
    private OnClickListener onClickListener;
    private OnFocusChangeListener onFocusChangeListener;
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
        this.inputChineseCharacter = new InputFilter() {
            Pattern pattern = Pattern.compile("[^a-zA-Z0-9\\u4E00-\\u9FA5_@.]");

            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return this.pattern.matcher(charSequence).find() == null ? null : "";
            }
        };
        this.inputFilter = new InputFilter() {
            Pattern pattern = Pattern.compile("[^a-zA-Z0-9_@.]");

            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return this.pattern.matcher(charSequence).find() == null ? null : "";
            }
        };
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.BuyView);
        this.name = attributeSet.getString(R$styleable.BuyView_buy_name);
        this.hintText = attributeSet.getString(R$styleable.BuyView_buy_hint);
        this.isShow = attributeSet.getBoolean(R$styleable.BuyView_buy_expend_show, false);
        this.isBankCode = attributeSet.getBoolean(R$styleable.BuyView_buy_isBank_code, false);
        this.maxNum = attributeSet.getInteger(R$styleable.BuyView_buy_max_num, -1);
        this.isChineseCharacter = attributeSet.getBoolean(R$styleable.BuyView_buy_chinese_character, true);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.view_buy, null, false);
        this.tvName = (TextView) attributeSet.findViewById(R$id.tv_name);
        this.edtText = (EditText) attributeSet.findViewById(R$id.edt_text);
        this.rlExpend = (RelativeLayout) attributeSet.findViewById(R$id.rl_expand);
        this.tvText = (TextView) attributeSet.findViewById(R$id.tv_text);
        this.mBankCardNumEditText = (BankCardNumEditText) attributeSet.findViewById(R$id.edt_bank_text);
        initEditText();
        this.tvText.setOnClickListener(new -$$Lambda$BuyView$4ypSFmUAZQLHWddjbpX4qtWV_EM());
        addView(attributeSet);
        setTextName(this.name);
        setEdtHintText(this.hintText);
        showExpend(this.isShow);
        setBankCode(this.isBankCode);
        setMaxNum(this.maxNum);
    }

    public /* synthetic */ void lambda$initView$0$BuyView(View view) {
        OnClickListener onClickListener = this.onClickListener;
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
                this.edtText.setFilters(new InputFilter[]{this.inputChineseCharacter, new LengthFilter(i)});
                return;
            }
            this.edtText.setFilters(new InputFilter[]{this.inputFilter, new LengthFilter(i)});
        } else if (this.isChineseCharacter != 0) {
            this.edtText.setFilters(new InputFilter[]{this.inputChineseCharacter});
        } else {
            this.edtText.setFilters(new InputFilter[]{this.inputFilter});
        }
    }

    public void setTextChangeListener(OnWatcherListener onWatcherListener) {
        this.mBankCardNumEditText.setTextOnClickListener(onWatcherListener);
    }

    public void setTextName(String str) {
        if (TextUtils.isEmpty(str)) {
            this.tvName.setText("");
        } else {
            this.tvName.setText(str);
        }
    }

    public void setEdtHintText(String str) {
        CharSequence charSequence = "请输入";
        if (this.isBankCode) {
            if (TextUtils.isEmpty(str)) {
                this.mBankCardNumEditText.setHint(charSequence);
            } else {
                this.mBankCardNumEditText.setHint(str);
            }
        } else if (this.isShow) {
            if (TextUtils.isEmpty(str)) {
                this.tvText.setHint(charSequence);
            } else {
                this.tvText.setHint(str);
            }
        } else if (TextUtils.isEmpty(str)) {
            this.edtText.setHint(charSequence);
        } else {
            this.edtText.setHint(str);
        }
    }

    public void initEditText() {
        this.edtText.setOnFocusChangeListener(new -$$Lambda$BuyView$NhddRKDU7bwzgr2DIeLXiPk_bdY());
        this.mBankCardNumEditText.setOnFocusChangeListener(new -$$Lambda$BuyView$1LpEiYMVrk4oOHDADp3qrGr4Lx4());
    }

    public /* synthetic */ void lambda$initEditText$1$BuyView(View view, boolean z) {
        if (z) {
            z = this.onFocusChangeListener;
            if (z) {
                z.onFocusChange(view, true);
            }
        }
    }

    public /* synthetic */ void lambda$initEditText$2$BuyView(View view, boolean z) {
        if (z) {
            z = this.onFocusChangeListener;
            if (z) {
                z.onFocusChange(view, true);
            }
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

    public void setOnClickListener(OnClickListener onClickListener) {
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

    public void setOnFocusChangeListener(OnFocusChangeListener onFocusChangeListener) {
        this.onFocusChangeListener = onFocusChangeListener;
    }

    public boolean isChineseCharacter() {
        return this.isChineseCharacter;
    }

    public void setChineseCharacter(boolean z) {
        this.isChineseCharacter = z;
    }
}
