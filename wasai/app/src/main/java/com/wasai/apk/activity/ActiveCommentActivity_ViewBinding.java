package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActiveCommentActivity;

/* loaded from: classes2.dex */
public class ActiveCommentActivity_ViewBinding<T extends ActiveCommentActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20136b;

    /* renamed from: c */
    private View f20137c;

    /* renamed from: d */
    private View f20138d;

    public ActiveCommentActivity_ViewBinding(final T t, View view) {
        this.f20136b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mRefreshLayout = (SmartRefreshLayout) Utils.m21577a(view, R.id.refreshLayout, "field 'mRefreshLayout'", SmartRefreshLayout.class);
        t.mNumberTv = (TextView) Utils.m21577a(view, R.id.number_tv, "field 'mNumberTv'", TextView.class);
        t.mCommentEt = (EditText) Utils.m21577a(view, R.id.comment_et, "field 'mCommentEt'", EditText.class);
        View a = Utils.m21578a(view, R.id.top_v, "method 'onClick'");
        this.f20137c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ActiveCommentActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.send_iv, "method 'onClick'");
        this.f20138d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ActiveCommentActivity_ViewBinding.2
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
        T t = this.f20136b;
        if (t != null) {
            t.mContentRv = null;
            t.mRefreshLayout = null;
            t.mNumberTv = null;
            t.mCommentEt = null;
            this.f20137c.setOnClickListener(null);
            this.f20137c = null;
            this.f20138d.setOnClickListener(null);
            this.f20138d = null;
            this.f20136b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
