package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ApplyCompanyActivity;

/* loaded from: classes2.dex */
public class ApplyCompanyActivity_ViewBinding<T extends ApplyCompanyActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20202b;

    /* renamed from: c */
    private View f20203c;

    /* renamed from: d */
    private View f20204d;

    /* renamed from: e */
    private View f20205e;

    /* renamed from: f */
    private View f20206f;

    public ApplyCompanyActivity_ViewBinding(final T t, View view) {
        this.f20202b = t;
        t.mCompanyNameEt = (EditText) Utils.m21577a(view, R.id.company_name_et, "field 'mCompanyNameEt'", EditText.class);
        t.mApplyNameEt = (EditText) Utils.m21577a(view, R.id.apply_name_et, "field 'mApplyNameEt'", EditText.class);
        t.mContactEt = (EditText) Utils.m21577a(view, R.id.contact_et, "field 'mContactEt'", EditText.class);
        t.mApplyCountEt = (EditText) Utils.m21577a(view, R.id.apply_count_et, "field 'mApplyCountEt'", EditText.class);
        View a = Utils.m21578a(view, R.id.agree_iv, "field 'mAgreeIv' and method 'onClick'");
        t.mAgreeIv = (ImageView) Utils.m21576b(a, R.id.agree_iv, "field 'mAgreeIv'", ImageView.class);
        this.f20203c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyCompanyActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mHeadImgIv = (ImageView) Utils.m21577a(view, R.id.head_img_iv, "field 'mHeadImgIv'", ImageView.class);
        t.mIdCardEt = (EditText) Utils.m21577a(view, R.id.id_card_et, "field 'mIdCardEt'", EditText.class);
        View a2 = Utils.m21578a(view, R.id.share_now_tv, "method 'onClick'");
        this.f20204d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyCompanyActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.upload_head_img_ll, "method 'onClick'");
        this.f20205e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyCompanyActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.agree_tv, "method 'onClick'");
        this.f20206f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyCompanyActivity_ViewBinding.4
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
        T t = this.f20202b;
        if (t != null) {
            t.mCompanyNameEt = null;
            t.mApplyNameEt = null;
            t.mContactEt = null;
            t.mApplyCountEt = null;
            t.mAgreeIv = null;
            t.mHeadImgIv = null;
            t.mIdCardEt = null;
            this.f20203c.setOnClickListener(null);
            this.f20203c = null;
            this.f20204d.setOnClickListener(null);
            this.f20204d = null;
            this.f20205e.setOnClickListener(null);
            this.f20205e = null;
            this.f20206f.setOnClickListener(null);
            this.f20206f = null;
            this.f20202b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
