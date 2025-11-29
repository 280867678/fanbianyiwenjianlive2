package com.niming.weipa.p298ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView */
/* loaded from: classes2.dex */
public class CommonVideoEmptyItemView extends BaseView<String> {

    /* renamed from: a */
    private ImageView f29518a;

    /* renamed from: b */
    private TextView f29519b;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_empty_common_video;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public CommonVideoEmptyItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29518a = (ImageView) findViewById(R.id.iv_icon);
        this.f29519b = (TextView) findViewById(R.id.tv_tip);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f29519b.setText((CharSequence) this.data);
    }
}
