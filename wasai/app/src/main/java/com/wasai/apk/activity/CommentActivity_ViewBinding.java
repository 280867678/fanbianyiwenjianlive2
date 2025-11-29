package com.wasai.apk.activity;

import android.view.View;
import android.widget.RatingBar;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.CommentActivity;

/* loaded from: classes2.dex */
public class CommentActivity_ViewBinding<T extends CommentActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20500b;

    /* renamed from: c */
    private View f20501c;

    /* renamed from: d */
    private View f20502d;

    /* renamed from: e */
    private View f20503e;

    public CommentActivity_ViewBinding(final T t, View view) {
        this.f20500b = t;
        t.mStarRb = (RatingBar) Utils.m21577a(view, R.id.star_rb, "field 'mStarRb'", RatingBar.class);
        View a = Utils.m21578a(view, R.id.right_text, "method 'onClick'");
        this.f20501c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.CommentActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.submit_tv, "method 'onClick'");
        this.f20502d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.CommentActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.complain_tv, "method 'onClick'");
        this.f20503e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.CommentActivity_ViewBinding.3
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
        T t = this.f20500b;
        if (t != null) {
            t.mStarRb = null;
            this.f20501c.setOnClickListener(null);
            this.f20501c = null;
            this.f20502d.setOnClickListener(null);
            this.f20502d = null;
            this.f20503e.setOnClickListener(null);
            this.f20503e = null;
            this.f20500b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
