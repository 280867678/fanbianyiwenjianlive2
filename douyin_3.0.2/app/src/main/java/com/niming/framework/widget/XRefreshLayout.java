package com.niming.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.ClassicsHeader;
import com.scwang.smartrefresh.layout.p288a.RefreshFooter;
import com.scwang.smartrefresh.layout.p288a.RefreshHeader;

/* loaded from: classes2.dex */
public class XRefreshLayout extends SmartRefreshLayout {

    /* renamed from: aN */
    private Context f26656aN;

    public XRefreshLayout(Context context) {
        this(context, null);
    }

    public XRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public XRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26656aN = context;
        m9345r();
    }

    /* renamed from: r */
    private void m9345r() {
        mo5933b((RefreshHeader) new ClassicsHeader(this.f26656aN));
        mo5935b((RefreshFooter) new BallPulseFooter(this.f26656aN).m5865a(SpinnerStyle.Scale).m5864b(-16725347));
    }

    @Override // com.scwang.smartrefresh.layout.SmartRefreshLayout
    /* renamed from: a */
    public void mo6022a(RefreshState refreshState) {
        super.mo6022a(refreshState);
    }
}
