package com.wasai.apk.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.VerifyIdentityActivity;

/* loaded from: classes2.dex */
public class VerifyIdentityActivity_ViewBinding<T extends VerifyIdentityActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21396b;

    /* renamed from: c */
    private View f21397c;

    /* renamed from: d */
    private View f21398d;

    /* renamed from: e */
    private View f21399e;

    public VerifyIdentityActivity_ViewBinding(final T t, View view) {
        this.f21396b = t;
        View a = Utils.m21578a(view, R.id.inside_iv, "method 'onClick'");
        this.f21397c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VerifyIdentityActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.outside_iv, "method 'onClick'");
        this.f21398d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VerifyIdentityActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.next_tv, "method 'onClick'");
        this.f21399e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.VerifyIdentityActivity_ViewBinding.3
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
        if (this.f21396b != null) {
            this.f21397c.setOnClickListener(null);
            this.f21397c = null;
            this.f21398d.setOnClickListener(null);
            this.f21398d = null;
            this.f21399e.setOnClickListener(null);
            this.f21399e = null;
            this.f21396b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
