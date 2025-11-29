package com.niming.weipa.p298ui.promote.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.SpanUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.promote.widget.PromoteEmptyView */
/* loaded from: classes2.dex */
public class PromoteEmptyView extends RelativeLayout {

    /* renamed from: a */
    private Context f31673a;

    /* renamed from: b */
    private TextView f31674b;

    /* renamed from: c */
    private TextView f31675c;

    public PromoteEmptyView(Context context) {
        this(context, null);
    }

    public PromoteEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PromoteEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31673a = context;
        m7804a();
    }

    /* renamed from: a */
    private void m7804a() {
        LayoutInflater.from(this.f31673a).inflate(R.layout.view_empty_promote_record, this);
        this.f31674b = (TextView) findViewById(R.id.tv_content);
        this.f31675c = (TextView) findViewById(R.id.tv_invite);
        SpanUtils.m31161a(this.f31674b).m31160a((CharSequence) "妳還沒有邀請好友哦").m31134j();
        new SpannableStringBuilder();
    }
}
