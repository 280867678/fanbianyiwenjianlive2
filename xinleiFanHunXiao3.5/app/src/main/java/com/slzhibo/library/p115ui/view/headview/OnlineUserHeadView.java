package com.slzhibo.library.p115ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.slzhibo.library.C6134R;

/* renamed from: com.slzhibo.library.ui.view.headview.OnlineUserHeadView */
/* loaded from: classes6.dex */
public class OnlineUserHeadView extends LinearLayout {
    private TextView tvCount;

    public OnlineUserHeadView(Context context) {
        super(context);
        initView(context);
    }

    public OnlineUserHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, C6134R.C6141layout.fq_layout_head_view_online_user, this);
        this.tvCount = (TextView) findViewById(C6134R.C6139id.tv_guard_number);
    }

    public void updateGuardCount(String str) {
        this.tvCount.setText(str);
    }
}
