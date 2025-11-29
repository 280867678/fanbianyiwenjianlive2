package com.slzhibo.library.p115ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.slzhibo.library.C6134R;

/* renamed from: com.slzhibo.library.ui.view.custom.SJMsgUnlockView */
/* loaded from: classes6.dex */
public class SJMsgUnlockView extends LinearLayout {
    public SJMsgUnlockView(Context context) {
        super(context);
        initView(context);
    }

    public SJMsgUnlockView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, C6134R.C6141layout.fq_sj_layout_msg_unlock_view, this);
    }
}
