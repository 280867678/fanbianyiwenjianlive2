package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ReportActivity;

/* loaded from: classes2.dex */
public class ReportActivity_ViewBinding<T extends ReportActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21102b;

    /* renamed from: c */
    private View f21103c;

    /* renamed from: d */
    private View f21104d;

    public ReportActivity_ViewBinding(final T t, View view) {
        this.f21102b = t;
        t.mEvidenceLl = (LinearLayout) Utils.m21577a(view, R.id.evidence_ll, "field 'mEvidenceLl'", LinearLayout.class);
        t.mReasonRcv = (RecyclerView) Utils.m21577a(view, R.id.reason_rcv, "field 'mReasonRcv'", RecyclerView.class);
        View a = Utils.m21578a(view, R.id.upload_iv, "method 'onClick'");
        this.f21103c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ReportActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.report_tv, "method 'onClick'");
        this.f21104d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ReportActivity_ViewBinding.2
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
        T t = this.f21102b;
        if (t != null) {
            t.mEvidenceLl = null;
            t.mReasonRcv = null;
            this.f21103c.setOnClickListener(null);
            this.f21103c = null;
            this.f21104d.setOnClickListener(null);
            this.f21104d = null;
            this.f21102b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
