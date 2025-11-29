package com.tomatolive.library.p400ui.view.headview;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.headview.NobilityPrivilegeFooterView */
/* loaded from: classes5.dex */
public class NobilityPrivilegeFooterView extends LinearLayout {
    public NobilityPrivilegeFooterView(Context context) {
        super(context);
        initView(context);
    }

    public NobilityPrivilegeFooterView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        inflate(context, C14375R.C14379layout.fq_layout_footer_view_nobility_privilege, this);
    }
}
