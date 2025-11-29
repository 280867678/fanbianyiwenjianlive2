package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;

public class YYLinkEmptyView extends FrameLayout {
    private int emptyType;
    private TextView tvEmptyTips;
    private TextView tvTips;

    public YYLinkEmptyView(Context context, int i) {
        this(context, null, i);
    }

    public YYLinkEmptyView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, 0, i);
    }

    public YYLinkEmptyView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.emptyType = i2;
        initView();
    }

    private void initView() {
        FrameLayout.inflate(getContext(), R.layout.fq_layout_empty_view_yy_apply, this);
        this.tvEmptyTips = (TextView) findViewById(R.id.tv_empty_tips);
        this.tvTips = (TextView) findViewById(R.id.tv_tips);
        initEmptyView(this.emptyType);
    }

    public void initEmptyView(int i) {
        this.emptyType = i;
        this.tvEmptyTips.setText(this.emptyType == 62 ? R.string.fq_yy_link_one_mode_empty_tips : R.string.fq_yy_link_empty_tips);
        TextView textView = this.tvTips;
        int i2 = this.emptyType;
        if (i2 != 61) {
            if (i2 != 62) {
                i2 = 0;
                textView.setVisibility(i2);
                switch (i) {
                    case 60:
                    case 61:
                        i = ContextCompat.getDrawable(getContext(), R.drawable.fq_ic_yy_link_list_default);
                        break;
                    case 62:
                        i = ContextCompat.getDrawable(getContext(), R.drawable.fq_ic_yy_link_list_default_one);
                        break;
                    default:
                        i = 0;
                        break;
                }
                this.tvEmptyTips.setCompoundDrawablesWithIntrinsicBounds(null, i, null, null);
            }
        }
        i2 = 4;
        textView.setVisibility(i2);
        switch (i) {
            case 60:
            case 61:
                i = ContextCompat.getDrawable(getContext(), R.drawable.fq_ic_yy_link_list_default);
                break;
            case 62:
                i = ContextCompat.getDrawable(getContext(), R.drawable.fq_ic_yy_link_list_default_one);
                break;
            default:
                i = 0;
                break;
        }
        this.tvEmptyTips.setCompoundDrawablesWithIntrinsicBounds(null, i, null, null);
    }
}
