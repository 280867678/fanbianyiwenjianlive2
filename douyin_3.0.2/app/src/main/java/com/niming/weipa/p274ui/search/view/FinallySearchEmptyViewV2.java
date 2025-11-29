package com.niming.weipa.p274ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.search.view.FinallySearchEmptyViewV2 */
/* loaded from: classes2.dex */
public class FinallySearchEmptyViewV2 extends RelativeLayout {

    /* renamed from: a */
    private Context f28615a;

    /* renamed from: b */
    private ImageView f28616b;

    /* renamed from: c */
    private TextView f28617c;

    /* renamed from: d */
    private RelativeLayout f28618d;

    /* renamed from: e */
    private RelativeLayout f28619e;

    /* renamed from: f */
    private String f28620f;

    public void setData(String str) {
        this.f28620f = str;
        m6918c();
    }

    public FinallySearchEmptyViewV2(Context context) {
        this(context, null);
    }

    public FinallySearchEmptyViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FinallySearchEmptyViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28615a = context;
        m6919b();
    }

    /* renamed from: b */
    private void m6919b() {
        LayoutInflater.from(this.f28615a).inflate(R.layout.view_item_finally_search_null_v2, this);
        this.f28616b = (ImageView) findViewById(R.id.iv_icon);
        this.f28618d = (RelativeLayout) findViewById(R.id.rl_recommand_desc);
        this.f28617c = (TextView) findViewById(R.id.tv_tip);
        this.f28619e = (RelativeLayout) findViewById(R.id.rlNoContent);
    }

    /* renamed from: c */
    private void m6918c() {
        this.f28617c.setText(this.f28620f);
    }

    /* renamed from: a */
    public void m6921a() {
        this.f28618d.setVisibility(4);
    }

    /* renamed from: a */
    public void m6920a(boolean z) {
        if (z) {
            this.f28619e.setVisibility(0);
        } else {
            this.f28619e.setVisibility(8);
        }
    }
}
