package com.niming.weipa.p274ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.search.view.FinallySearchEmptyView3 */
/* loaded from: classes2.dex */
public class FinallySearchEmptyView3 extends RelativeLayout {

    /* renamed from: a */
    private Context f28609a;

    /* renamed from: b */
    private ImageView f28610b;

    /* renamed from: c */
    private TextView f28611c;

    /* renamed from: d */
    private RelativeLayout f28612d;

    /* renamed from: e */
    private RelativeLayout f28613e;

    /* renamed from: f */
    private String f28614f;

    public void setData(String str) {
        this.f28614f = str;
        m6922c();
    }

    public FinallySearchEmptyView3(Context context) {
        this(context, null);
    }

    public FinallySearchEmptyView3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FinallySearchEmptyView3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28609a = context;
        m6923b();
    }

    /* renamed from: b */
    private void m6923b() {
        LayoutInflater.from(this.f28609a).inflate(R.layout.view_item_finally_search_null_v2, this);
        this.f28610b = (ImageView) findViewById(R.id.iv_icon);
        this.f28612d = (RelativeLayout) findViewById(R.id.rl_recommand_desc);
        this.f28611c = (TextView) findViewById(R.id.tv_tip);
        this.f28613e = (RelativeLayout) findViewById(R.id.rlNoContent);
        this.f28613e.setVisibility(8);
    }

    /* renamed from: c */
    private void m6922c() {
        this.f28611c.setText(this.f28614f);
    }

    /* renamed from: a */
    public void m6925a() {
        this.f28612d.setVisibility(4);
    }

    /* renamed from: a */
    public void m6924a(boolean z) {
        if (z) {
            this.f28613e.setVisibility(0);
        } else {
            this.f28613e.setVisibility(8);
        }
    }
}
