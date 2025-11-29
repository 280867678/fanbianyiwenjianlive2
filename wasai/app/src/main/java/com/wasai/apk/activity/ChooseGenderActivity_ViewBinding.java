package com.wasai.apk.activity;

import android.view.View;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ChooseGenderActivity;

/* loaded from: classes2.dex */
public class ChooseGenderActivity_ViewBinding<T extends ChooseGenderActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20486b;

    /* renamed from: c */
    private View f20487c;

    /* renamed from: d */
    private View f20488d;

    /* renamed from: e */
    private View f20489e;

    public ChooseGenderActivity_ViewBinding(final T t, View view) {
        this.f20486b = t;
        View a = Utils.m21578a(view, R.id.girl_iv, "field 'mGirlIv' and method 'onClick'");
        t.mGirlIv = (ImageView) Utils.m21576b(a, R.id.girl_iv, "field 'mGirlIv'", ImageView.class);
        this.f20487c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ChooseGenderActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.boy_iv, "field 'mBoyIv' and method 'onClick'");
        t.mBoyIv = (ImageView) Utils.m21576b(a2, R.id.boy_iv, "field 'mBoyIv'", ImageView.class);
        this.f20488d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ChooseGenderActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.right_text, "method 'onClick'");
        this.f20489e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ChooseGenderActivity_ViewBinding.3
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
        T t = this.f20486b;
        if (t != null) {
            t.mGirlIv = null;
            t.mBoyIv = null;
            this.f20487c.setOnClickListener(null);
            this.f20487c = null;
            this.f20488d.setOnClickListener(null);
            this.f20488d = null;
            this.f20489e.setOnClickListener(null);
            this.f20489e = null;
            this.f20486b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
