package com.wasai.apk.fragment;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.fragment.VipFragment;

/* loaded from: classes2.dex */
public class VipFragment_ViewBinding<T extends VipFragment> implements Unbinder {

    /* renamed from: b */
    protected T f22853b;

    /* renamed from: c */
    private View f22854c;

    public VipFragment_ViewBinding(final T t, View view) {
        this.f22853b = t;
        t.vipTv = (TextView) Utils.m21577a(view, R.id.vip_tv, "field 'vipTv'", TextView.class);
        t.vipBtn = (TextView) Utils.m21577a(view, R.id.vip_btn, "field 'vipBtn'", TextView.class);
        t.rightsInterestsRv = (RecyclerView) Utils.m21577a(view, R.id.rights_interests_rv, "field 'rightsInterestsRv'", RecyclerView.class);
        t.packageRv = (RecyclerView) Utils.m21577a(view, R.id.package_rv, "field 'packageRv'", RecyclerView.class);
        View a = Utils.m21578a(view, R.id.vip_pay, "field 'vipPay' and method 'onClick'");
        t.vipPay = (TextView) Utils.m21576b(a, R.id.vip_pay, "field 'vipPay'", TextView.class);
        this.f22854c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.fragment.VipFragment_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.rightsInterestsIv = (ImageView) Utils.m21577a(view, R.id.rights_interests_iv, "field 'rightsInterestsIv'", ImageView.class);
        t.openIv = (ImageView) Utils.m21577a(view, R.id.open_iv, "field 'openIv'", ImageView.class);
        t.bgView = Utils.m21578a(view, R.id.bg_ll, "field 'bgView'");
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f22853b;
        if (t != null) {
            t.vipTv = null;
            t.vipBtn = null;
            t.rightsInterestsRv = null;
            t.packageRv = null;
            t.vipPay = null;
            t.rightsInterestsIv = null;
            t.openIv = null;
            t.bgView = null;
            this.f22854c.setOnClickListener(null);
            this.f22854c = null;
            this.f22853b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
