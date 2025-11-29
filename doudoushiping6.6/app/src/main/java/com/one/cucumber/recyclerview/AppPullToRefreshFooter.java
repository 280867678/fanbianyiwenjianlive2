package com.one.cucumber.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import com.one.cucumber.C8607R;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;

/* loaded from: classes4.dex */
public class AppPullToRefreshFooter extends ClassicsFooter {
    public AppPullToRefreshFooter(Context context) {
        super(context);
        m40601c();
    }

    public AppPullToRefreshFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40601c();
    }

    /* renamed from: c */
    private void m40601c() {
        m33245a(C11549b.f39518a);
        mo33243b(getResources().getColor(C8607R.color.dd_desc));
        m33240c(14.0f);
    }
}
