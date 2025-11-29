package com.slzhibo.library.p115ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.slzhibo.library.C6134R;

/* renamed from: com.slzhibo.library.ui.view.headview.VipFooterView */
/* loaded from: classes6.dex */
public class VipFooterView extends LinearLayout {
    public VipFooterView(Context context) {
        super(context);
        initView(context);
    }

    public VipFooterView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, C6134R.C6141layout.fq_layout_footer_view_vip, this);
    }
}
