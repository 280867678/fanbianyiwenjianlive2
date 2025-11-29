package com.wasai.apk.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ScrollLoginActivity;

/* loaded from: classes2.dex */
public class ScrollLoginActivity_ViewBinding<T extends ScrollLoginActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21121b;

    /* renamed from: c */
    private View f21122c;

    /* renamed from: d */
    private View f21123d;

    /* renamed from: e */
    private View f21124e;

    /* renamed from: f */
    private View f21125f;

    public ScrollLoginActivity_ViewBinding(final T t, View view) {
        this.f21121b = t;
        View a = Utils.m21578a(view, R.id.phone_tv, "method 'onClick'");
        this.f21122c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ScrollLoginActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.agree_tv, "method 'onClick'");
        this.f21123d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ScrollLoginActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.qq_tv, "method 'onClick'");
        this.f21124e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ScrollLoginActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.we_chat_tv, "method 'onClick'");
        this.f21125f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ScrollLoginActivity_ViewBinding.4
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
        if (this.f21121b != null) {
            this.f21122c.setOnClickListener(null);
            this.f21122c = null;
            this.f21123d.setOnClickListener(null);
            this.f21123d = null;
            this.f21124e.setOnClickListener(null);
            this.f21124e = null;
            this.f21125f.setOnClickListener(null);
            this.f21125f = null;
            this.f21121b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
