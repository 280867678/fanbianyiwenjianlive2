package com.niming.weipa.p298ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.search.view.FinallySearchEmptyView3 */
/* loaded from: classes2.dex */
public class FinallySearchEmptyView3 extends RelativeLayout {

    /* renamed from: a */
    private Context f32046a;

    /* renamed from: b */
    private ImageView f32047b;

    /* renamed from: c */
    private TextView f32048c;

    /* renamed from: d */
    private RelativeLayout f32049d;

    /* renamed from: e */
    private RelativeLayout f32050e;

    /* renamed from: f */
    private String f32051f;

    public void setData(String str) {
        this.f32051f = str;
        m7210c();
    }

    public FinallySearchEmptyView3(Context context) {
        this(context, null);
    }

    public FinallySearchEmptyView3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FinallySearchEmptyView3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32046a = context;
        m7211b();
    }

    /* renamed from: b */
    private void m7211b() {
        LayoutInflater.from(this.f32046a).inflate(R.layout.view_item_finally_search_null_v2, this);
        this.f32047b = (ImageView) findViewById(R.id.iv_icon);
        this.f32049d = (RelativeLayout) findViewById(R.id.rl_recommand_desc);
        this.f32048c = (TextView) findViewById(R.id.tv_tip);
        this.f32050e = (RelativeLayout) findViewById(R.id.rlNoContent);
        this.f32050e.setVisibility(8);
    }

    /* renamed from: c */
    private void m7210c() {
        this.f32048c.setText(this.f32051f);
    }

    /* renamed from: a */
    public void m7213a() {
        this.f32049d.setVisibility(4);
    }

    /* renamed from: a */
    public void m7212a(boolean z) {
        if (z) {
            this.f32050e.setVisibility(0);
        } else {
            this.f32050e.setVisibility(8);
        }
    }
}
