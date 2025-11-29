package com.tomatolive.library.p400ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.emptyview.HdWinningEmptyView */
/* loaded from: classes5.dex */
public class HdWinningEmptyView extends LinearLayout {
    public HdWinningEmptyView(Context context) {
        this(context, null);
    }

    public HdWinningEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HdWinningEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        inflate(getContext(), C14375R.C14379layout.fq_layout_hd_winning_empty_view, this);
    }
}
