package com.wasai.apk.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.MyVisitorActivity;

/* loaded from: classes2.dex */
public class MyVisitorActivity_ViewBinding<T extends MyVisitorActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20757b;

    /* renamed from: c */
    private View f20758c;

    public MyVisitorActivity_ViewBinding(final T t, View view) {
        this.f20757b = t;
        t.refreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'refreshLayout'", SmartRefreshLayout.class);
        View a = Utils.m21578a(view, R.id.vip_tv, "method 'onClick'");
        this.f20758c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.MyVisitorActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20757b;
        if (t != null) {
            t.refreshLayout = null;
            this.f20758c.setOnClickListener(null);
            this.f20758c = null;
            this.f20757b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
