package com.wasai.apk.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.PhoneNaviActivity;

/* loaded from: classes2.dex */
public class PhoneNaviActivity_ViewBinding<T extends PhoneNaviActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20847b;

    /* renamed from: c */
    private View f20848c;

    /* renamed from: d */
    private View f20849d;

    /* renamed from: e */
    private View f20850e;

    /* renamed from: f */
    private View f20851f;

    /* renamed from: g */
    private View f20852g;

    public PhoneNaviActivity_ViewBinding(final T t, View view) {
        this.f20847b = t;
        View a = Utils.m21578a(view, R.id.phone_vivo, "method 'onClick'");
        this.f20848c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneNaviActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.phone_meizu, "method 'onClick'");
        this.f20849d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneNaviActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.phone_huawei, "method 'onClick'");
        this.f20850e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneNaviActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.phone_xiaomi, "method 'onClick'");
        this.f20851f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneNaviActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.phone_oppo, "method 'onClick'");
        this.f20852g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PhoneNaviActivity_ViewBinding.5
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
        if (this.f20847b != null) {
            this.f20848c.setOnClickListener(null);
            this.f20848c = null;
            this.f20849d.setOnClickListener(null);
            this.f20849d = null;
            this.f20850e.setOnClickListener(null);
            this.f20850e = null;
            this.f20851f.setOnClickListener(null);
            this.f20851f = null;
            this.f20852g.setOnClickListener(null);
            this.f20852g = null;
            this.f20847b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
