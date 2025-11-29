package com.tomatolive.library.p400ui.view.headview;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.headview.OnlineUserHeadView */
/* loaded from: classes5.dex */
public class OnlineUserHeadView extends LinearLayout {
    private TextView tvCount;

    public OnlineUserHeadView(Context context) {
        super(context);
        initView(context);
    }

    public OnlineUserHeadView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        inflate(context, C14375R.C14379layout.fq_layout_head_view_online_user, this);
        this.tvCount = (TextView) findViewById(C14375R.C14378id.tv_guard_number);
    }

    public void updateGuardCount(String str) {
        this.tvCount.setText(str);
    }
}
