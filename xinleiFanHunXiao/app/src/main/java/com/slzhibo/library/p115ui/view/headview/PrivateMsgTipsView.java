package com.slzhibo.library.p115ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.slzhibo.library.C6128R;

/* renamed from: com.slzhibo.library.ui.view.headview.PrivateMsgTipsView */
/* loaded from: classes11.dex */
public class PrivateMsgTipsView extends LinearLayout {
    private boolean isFromAnchor;

    public PrivateMsgTipsView(Context context, boolean z) {
        super(context);
        this.isFromAnchor = false;
        this.isFromAnchor = z;
        initView(context);
    }

    public PrivateMsgTipsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isFromAnchor = false;
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, C6128R.C6135layout.fq_layout_head_view_private_msg_tips, this);
        TextView textView = (TextView) findViewById(C6128R.C6133id.tv_tips);
        if (!this.isFromAnchor) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }
}
