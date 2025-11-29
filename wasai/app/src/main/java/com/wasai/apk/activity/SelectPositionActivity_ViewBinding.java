package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.SelectPositionActivity;

/* loaded from: classes2.dex */
public class SelectPositionActivity_ViewBinding<T extends SelectPositionActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21162b;

    /* renamed from: c */
    private View f21163c;

    /* renamed from: d */
    private View f21164d;

    /* renamed from: e */
    private View f21165e;

    public SelectPositionActivity_ViewBinding(final T t, View view) {
        this.f21162b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        View a = Utils.m21578a(view, R.id.cancel_tv, "method 'onClick'");
        this.f21163c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SelectPositionActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.finish_tv, "method 'onClick'");
        this.f21164d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SelectPositionActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.search_rl, "method 'onClick'");
        this.f21165e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SelectPositionActivity_ViewBinding.3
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
        T t = this.f21162b;
        if (t != null) {
            t.mContentRv = null;
            this.f21163c.setOnClickListener(null);
            this.f21163c = null;
            this.f21164d.setOnClickListener(null);
            this.f21164d = null;
            this.f21165e.setOnClickListener(null);
            this.f21165e = null;
            this.f21162b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
