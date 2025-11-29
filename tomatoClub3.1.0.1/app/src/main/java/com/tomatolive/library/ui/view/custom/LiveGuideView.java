package com.tomatolive.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tomatolive.library.R$id;
import com.tomatolive.library.R$layout;

/* loaded from: classes2.dex */
public class LiveGuideView extends RelativeLayout {
    public LiveGuideView(Context context) {
        this(context, null);
    }

    private void initView(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_live_guide_view, this);
    }

    public void setClickKnowListener(View.OnClickListener onClickListener) {
        findViewById(R$id.iv_know).setOnClickListener(onClickListener);
    }

    public LiveGuideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }
}
