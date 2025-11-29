package com.niming.weipa.p298ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.search.view.FinallySearchEmptyViewV2 */
/* loaded from: classes2.dex */
public class FinallySearchEmptyViewV2 extends RelativeLayout {

    /* renamed from: a */
    private Context f32052a;

    /* renamed from: b */
    private ImageView f32053b;

    /* renamed from: c */
    private TextView f32054c;

    /* renamed from: d */
    private RelativeLayout f32055d;

    /* renamed from: e */
    private RelativeLayout f32056e;

    /* renamed from: f */
    private String f32057f;

    public void setData(String str) {
        this.f32057f = str;
        m7206c();
    }

    public FinallySearchEmptyViewV2(Context context) {
        this(context, null);
    }

    public FinallySearchEmptyViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FinallySearchEmptyViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32052a = context;
        m7207b();
    }

    /* renamed from: b */
    private void m7207b() {
        LayoutInflater.from(this.f32052a).inflate(R.layout.view_item_finally_search_null_v2, this);
        this.f32053b = (ImageView) findViewById(R.id.iv_icon);
        this.f32055d = (RelativeLayout) findViewById(R.id.rl_recommand_desc);
        this.f32054c = (TextView) findViewById(R.id.tv_tip);
        this.f32056e = (RelativeLayout) findViewById(R.id.rlNoContent);
    }

    /* renamed from: c */
    private void m7206c() {
        this.f32054c.setText(this.f32057f);
    }

    /* renamed from: a */
    public void m7209a() {
        this.f32055d.setVisibility(4);
    }

    /* renamed from: a */
    public void m7208a(boolean z) {
        if (z) {
            this.f32056e.setVisibility(0);
        } else {
            this.f32056e.setVisibility(8);
        }
    }
}
