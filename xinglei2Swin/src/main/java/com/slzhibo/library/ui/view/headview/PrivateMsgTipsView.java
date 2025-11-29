package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.slzhibo.library.R;

public class PrivateMsgTipsView extends LinearLayout {
    private boolean isFromAnchor = null;

    public PrivateMsgTipsView(Context context, boolean z) {
        super(context);
        this.isFromAnchor = z;
        initView(context);
    }

    public PrivateMsgTipsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, R.layout.fq_layout_head_view_private_msg_tips, this);
        TextView textView = (TextView) findViewById(R.id.tv_tips);
        if (this.isFromAnchor) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }
}
