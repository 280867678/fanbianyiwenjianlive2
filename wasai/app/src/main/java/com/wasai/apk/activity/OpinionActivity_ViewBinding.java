package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.OpinionActivity;

/* loaded from: classes2.dex */
public class OpinionActivity_ViewBinding<T extends OpinionActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20771b;

    /* renamed from: c */
    private View f20772c;

    /* renamed from: d */
    private View f20773d;

    public OpinionActivity_ViewBinding(final T t, View view) {
        this.f20771b = t;
        t.mEvidenceLl = (LinearLayout) Utils.m21577a(view, R.id.evidence_ll, "field 'mEvidenceLl'", LinearLayout.class);
        t.mMobileEt = (EditText) Utils.m21577a(view, R.id.mobile_et, "field 'mMobileEt'", EditText.class);
        t.mInputEt = (EditText) Utils.m21577a(view, R.id.input_et, "field 'mInputEt'", EditText.class);
        View a = Utils.m21578a(view, R.id.upload_iv, "method 'onClick'");
        this.f20772c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.OpinionActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.submit_tv, "method 'onClick'");
        this.f20773d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.OpinionActivity_ViewBinding.2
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
        T t = this.f20771b;
        if (t != null) {
            t.mEvidenceLl = null;
            t.mMobileEt = null;
            t.mInputEt = null;
            this.f20772c.setOnClickListener(null);
            this.f20772c = null;
            this.f20773d.setOnClickListener(null);
            this.f20773d = null;
            this.f20771b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
