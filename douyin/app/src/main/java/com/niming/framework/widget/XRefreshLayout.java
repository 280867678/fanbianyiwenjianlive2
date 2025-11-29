package com.niming.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.b.f;
import com.scwang.smartrefresh.layout.b.g;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.header.ClassicsHeader;

/* loaded from: classes2.dex */
public class XRefreshLayout extends SmartRefreshLayout {
    private Context Y1;

    public XRefreshLayout(Context context) {
        this(context, null);
    }

    private void n() {
        a((g) new ClassicsHeader(this.Y1));
        a((f) new ClassicsFooter(this.Y1));
    }

    @Override // com.scwang.smartrefresh.layout.SmartRefreshLayout
    public void a(RefreshState refreshState) {
        super.a(refreshState);
    }

    public XRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public XRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Y1 = context;
        n();
    }
}
