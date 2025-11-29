package com.wasai.apk.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.CPSIntroduceActivity;

/* loaded from: classes2.dex */
public class CPSIntroduceActivity_ViewBinding<T extends CPSIntroduceActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20455b;

    /* renamed from: c */
    private View f20456c;

    public CPSIntroduceActivity_ViewBinding(final T t, View view) {
        this.f20455b = t;
        View a = Utils.m21578a(view, R.id.apply_tv, "method 'onClick'");
        this.f20456c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.CPSIntroduceActivity_ViewBinding.1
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
        if (this.f20455b != null) {
            this.f20456c.setOnClickListener(null);
            this.f20456c = null;
            this.f20455b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
