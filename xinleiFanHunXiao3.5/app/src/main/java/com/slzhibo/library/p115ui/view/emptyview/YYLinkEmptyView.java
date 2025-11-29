package com.slzhibo.library.p115ui.view.emptyview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;

/* renamed from: com.slzhibo.library.ui.view.emptyview.YYLinkEmptyView */
/* loaded from: classes6.dex */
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
        FrameLayout.inflate(getContext(), C6134R.C6141layout.fq_layout_empty_view_yy_apply, this);
        this.tvEmptyTips = (TextView) findViewById(C6134R.C6139id.tv_empty_tips);
        this.tvTips = (TextView) findViewById(C6134R.C6139id.tv_tips);
        initEmptyView(this.emptyType);
    }

    public void initEmptyView(int i) {
        Drawable drawable;
        this.emptyType = i;
        this.tvEmptyTips.setText(this.emptyType == 62 ? C6134R.string.fq_yy_link_one_mode_empty_tips : C6134R.string.fq_yy_link_empty_tips);
        TextView textView = this.tvTips;
        int i2 = this.emptyType;
        textView.setVisibility((i2 == 61 || i2 == 62) ? 4 : 0);
        switch (i) {
            case 60:
            case 61:
                drawable = ContextCompat.getDrawable(getContext(), C6134R.C6138drawable.fq_ic_yy_link_list_default);
                break;
            case 62:
                drawable = ContextCompat.getDrawable(getContext(), C6134R.C6138drawable.fq_ic_yy_link_list_default_one);
                break;
            default:
                drawable = null;
                break;
        }
        this.tvEmptyTips.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
    }
}
