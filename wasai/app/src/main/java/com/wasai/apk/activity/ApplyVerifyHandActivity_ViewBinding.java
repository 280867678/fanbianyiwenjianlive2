package com.wasai.apk.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ApplyVerifyHandActivity;

/* loaded from: classes2.dex */
public class ApplyVerifyHandActivity_ViewBinding<T extends ApplyVerifyHandActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20232b;

    /* renamed from: c */
    private View f20233c;

    /* renamed from: d */
    private View f20234d;

    /* renamed from: e */
    private View f20235e;

    public ApplyVerifyHandActivity_ViewBinding(final T t, View view) {
        this.f20232b = t;
        View a = Utils.m21578a(view, R.id.click_shoot_iv, "field 'mClickShootIv' and method 'onClick'");
        t.mClickShootIv = (ImageView) Utils.m21576b(a, R.id.click_shoot_iv, "field 'mClickShootIv'", ImageView.class);
        this.f20233c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.submit_now_tv, "field 'mSubmitTv' and method 'onClick'");
        t.mSubmitTv = (TextView) Utils.m21576b(a2, R.id.submit_now_tv, "field 'mSubmitTv'", TextView.class);
        this.f20234d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.agree_tv, "method 'onClick'");
        this.f20235e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity_ViewBinding.3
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
        T t = this.f20232b;
        if (t != null) {
            t.mClickShootIv = null;
            t.mSubmitTv = null;
            this.f20233c.setOnClickListener(null);
            this.f20233c = null;
            this.f20234d.setOnClickListener(null);
            this.f20234d = null;
            this.f20235e.setOnClickListener(null);
            this.f20235e = null;
            this.f20232b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
