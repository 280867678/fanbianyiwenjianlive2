package com.tomatolive.library.p400ui.view.emptyview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.emptyview.YYLinkEmptyView */
/* loaded from: classes5.dex */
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
        inflate(getContext(), C14375R.C14379layout.fq_layout_empty_view_yy_apply, this);
        this.tvEmptyTips = (TextView) findViewById(C14375R.C14378id.tv_empty_tips);
        this.tvTips = (TextView) findViewById(C14375R.C14378id.tv_tips);
        initEmptyView(this.emptyType);
    }

    public void initEmptyView(int i) {
        Drawable drawable;
        this.emptyType = i;
        this.tvEmptyTips.setText(this.emptyType == 62 ? C14375R.string.fq_yy_link_one_mode_empty_tips : C14375R.string.fq_yy_link_empty_tips);
        TextView textView = this.tvTips;
        int i2 = this.emptyType;
        textView.setVisibility((i2 == 61 || i2 == 62) ? 4 : 0);
        switch (i) {
            case 60:
            case 61:
                drawable = ContextCompat.getDrawable(getContext(), C14375R.C14377drawable.fq_ic_yy_link_list_default);
                break;
            case 62:
                drawable = ContextCompat.getDrawable(getContext(), C14375R.C14377drawable.fq_ic_yy_link_list_default_one);
                break;
            default:
                drawable = null;
                break;
        }
        this.tvEmptyTips.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
    }
}
