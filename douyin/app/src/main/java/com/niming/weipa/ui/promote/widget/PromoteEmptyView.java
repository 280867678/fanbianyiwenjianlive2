package com.niming.weipa.ui.promote.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.SpanUtils;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class PromoteEmptyView extends RelativeLayout {
    private Context o0;
    private TextView p0;
    private TextView q0;

    public PromoteEmptyView(Context context) {
        this(context, null);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_empty_promote_record, this);
        this.p0 = (TextView) findViewById(R.id.tv_content);
        this.q0 = (TextView) findViewById(R.id.tv_invite);
        SpanUtils.a(this.p0).a((CharSequence) "妳還沒有邀請好友哦").b();
        new SpannableStringBuilder();
    }

    public PromoteEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PromoteEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a();
    }
}
