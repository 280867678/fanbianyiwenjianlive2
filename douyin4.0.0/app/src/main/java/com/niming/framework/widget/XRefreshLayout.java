package com.niming.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.header.ClassicsHeader;
import com.scwang.smartrefresh.layout.p317a.RefreshFooter;
import com.scwang.smartrefresh.layout.p317a.RefreshHeader;

/* loaded from: classes2.dex */
public class XRefreshLayout extends SmartRefreshLayout {

    /* renamed from: aN */
    private Context f28866aN;

    public XRefreshLayout(Context context) {
        this(context, null);
    }

    public XRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public XRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28866aN = context;
        m11725r();
    }

    /* renamed from: r */
    private void m11725r() {
        mo5854b((RefreshHeader) new ClassicsHeader(this.f28866aN));
        mo5856b((RefreshFooter) new ClassicsFooter(this.f28866aN));
    }

    @Override // com.scwang.smartrefresh.layout.SmartRefreshLayout
    /* renamed from: a */
    public void mo5943a(RefreshState refreshState) {
        super.mo5943a(refreshState);
    }
}
