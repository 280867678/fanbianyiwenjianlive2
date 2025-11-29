package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.utils.MoneyUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class KeyBoardView extends LinearLayout {
    private static final int MAX = 10;
    ImageView ivRemove;
    private List<TextView> mTextViewList;
    private long maxValue;
    OnClickNumListener onClickNumListener;
    private StringBuilder outPutNum;
    Button tvNum0;
    Button tvNum1;
    Button tvNum2;
    Button tvNum3;
    Button tvNum4;
    Button tvNum5;
    Button tvNum6;
    Button tvNum7;
    Button tvNum8;
    Button tvNum9;

    /* loaded from: classes10.dex */
    public interface OnClickNumListener {
        void onInputNum(String str);
    }

    public KeyBoardView(Context context) {
        this(context, null);
    }

    public KeyBoardView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KeyBoardView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.outPutNum = new StringBuilder();
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_keyboard, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.tvNum0 = (Button) findViewById(C4053R.C4058id.tv_num_0);
        this.tvNum1 = (Button) findViewById(C4053R.C4058id.tv_num_1);
        this.tvNum2 = (Button) findViewById(C4053R.C4058id.tv_num_2);
        this.tvNum3 = (Button) findViewById(C4053R.C4058id.tv_num_3);
        this.tvNum4 = (Button) findViewById(C4053R.C4058id.tv_num_4);
        this.tvNum5 = (Button) findViewById(C4053R.C4058id.tv_num_5);
        this.tvNum6 = (Button) findViewById(C4053R.C4058id.tv_num_6);
        this.tvNum7 = (Button) findViewById(C4053R.C4058id.tv_num_7);
        this.tvNum8 = (Button) findViewById(C4053R.C4058id.tv_num_8);
        this.tvNum9 = (Button) findViewById(C4053R.C4058id.tv_num_9);
        this.ivRemove = (ImageView) findViewById(C4053R.C4058id.iv_remove);
        this.mTextViewList = new ArrayList();
        this.mTextViewList.add(this.tvNum0);
        this.mTextViewList.add(this.tvNum1);
        this.mTextViewList.add(this.tvNum2);
        this.mTextViewList.add(this.tvNum3);
        this.mTextViewList.add(this.tvNum4);
        this.mTextViewList.add(this.tvNum5);
        this.mTextViewList.add(this.tvNum6);
        this.mTextViewList.add(this.tvNum7);
        this.mTextViewList.add(this.tvNum8);
        this.mTextViewList.add(this.tvNum9);
        initListener();
    }

    public void initListener() {
        for (final int i = 0; i < this.mTextViewList.size(); i++) {
            this.mTextViewList.get(i).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$KeyBoardView$GATfI1w0lk9UZT_UX-0w6siy5jQ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KeyBoardView.this.lambda$initListener$0$KeyBoardView(i, view);
                }
            });
        }
        this.ivRemove.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$KeyBoardView$UlufT8mduPtp-zGQllWW7G0P8OY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KeyBoardView.this.lambda$initListener$1$KeyBoardView(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$KeyBoardView(int i, View view) {
        if (this.onClickNumListener != null) {
            setOutPutNum(i);
            this.onClickNumListener.onInputNum(this.outPutNum.toString());
        }
    }

    public /* synthetic */ void lambda$initListener$1$KeyBoardView(View view) {
        if (this.onClickNumListener != null) {
            reMoveNum();
            this.onClickNumListener.onInputNum(this.outPutNum.toString());
        }
    }

    public void setOutPutNum(int i) {
        if (this.maxValue != 0) {
            long j = this.maxValue;
            double d = j;
            Double.isNaN(d);
            if ((MoneyUtils.getStringToDoubleMoney(this.outPutNum.toString() + i) * 100.0d) - d > 0.0d) {
                setText(MoneyUtils.getRealMoneyCent(j));
                return;
            }
        }
        if (this.outPutNum.length() < 10) {
            this.outPutNum.append(i);
        }
    }

    public void reMoveNum() {
        if (this.outPutNum.length() != 0) {
            StringBuilder sb = this.outPutNum;
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public void setInputListener(OnClickNumListener onClickNumListener) {
        this.onClickNumListener = onClickNumListener;
    }

    public void setMaxValue(long j) {
        this.maxValue = j;
    }

    public void setText(String str) {
        StringBuilder sb = this.outPutNum;
        sb.delete(0, sb.length());
        this.outPutNum.append(str);
    }
}
