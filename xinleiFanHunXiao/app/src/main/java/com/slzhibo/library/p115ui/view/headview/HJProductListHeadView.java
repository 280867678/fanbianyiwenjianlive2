package com.slzhibo.library.p115ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.slzhibo.library.C6128R;

/* renamed from: com.slzhibo.library.ui.view.headview.HJProductListHeadView */
/* loaded from: classes11.dex */
public class HJProductListHeadView extends LinearLayout {
    private TextView tvPublicationNum;

    public HJProductListHeadView(Context context) {
        super(context);
        initView(context);
    }

    public HJProductListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, C6128R.C6135layout.fq_layout_head_view_hj_product_list, this);
        this.tvPublicationNum = (TextView) findViewById(C6128R.C6133id.tv_publication_num);
    }

    public void initData(int i) {
        this.tvPublicationNum.setText(getContext().getString(C6128R.string.fq_hj_anchor_publication, String.valueOf(i)));
    }
}
