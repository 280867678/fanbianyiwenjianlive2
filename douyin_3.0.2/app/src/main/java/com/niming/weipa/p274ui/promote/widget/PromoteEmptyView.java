package com.niming.weipa.p274ui.promote.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.SpanUtils;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.promote.widget.PromoteEmptyView */
/* loaded from: classes2.dex */
public class PromoteEmptyView extends RelativeLayout {

    /* renamed from: a */
    private Context f28493a;

    /* renamed from: b */
    private TextView f28494b;

    /* renamed from: c */
    private TextView f28495c;

    public PromoteEmptyView(Context context) {
        this(context, null);
    }

    public PromoteEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PromoteEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28493a = context;
        m7127a();
    }

    /* renamed from: a */
    private void m7127a() {
        LayoutInflater.from(this.f28493a).inflate(R.layout.view_empty_promote_record, this);
        this.f28494b = (TextView) findViewById(R.id.tv_content);
        this.f28495c = (TextView) findViewById(R.id.tv_invite);
        SpanUtils.m27461a(this.f28494b).m27460a((CharSequence) "妳還沒有邀請好友哦").m27436i();
        new SpannableStringBuilder();
    }
}
