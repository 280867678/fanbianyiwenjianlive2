package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.UploadActivity;
import com.wasai.apk.view.MyProcessView;

/* loaded from: classes2.dex */
public class UploadActivity_ViewBinding<T extends UploadActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21342b;

    /* renamed from: c */
    private View f21343c;

    /* renamed from: d */
    private View f21344d;

    /* renamed from: e */
    private View f21345e;

    /* renamed from: f */
    private View f21346f;

    public UploadActivity_ViewBinding(final T t, View view) {
        this.f21342b = t;
        t.mTitleEt = (EditText) Utils.m21577a(view, R.id.title_et, "field 'mTitleEt'", EditText.class);
        t.mMoneyTv = (TextView) Utils.m21577a(view, R.id.money_tv, "field 'mMoneyTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.upload_iv, "field 'mUploadIv' and method 'onClick'");
        t.mUploadIv = (ImageView) Utils.m21576b(a, R.id.upload_iv, "field 'mUploadIv'", ImageView.class);
        this.f21343c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.UploadActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mProcessPv = (MyProcessView) Utils.m21577a(view, R.id.process_pv, "field 'mProcessPv'", MyProcessView.class);
        View a2 = Utils.m21578a(view, R.id.charge_rl, "field 'mChargeRl' and method 'onClick'");
        t.mChargeRl = a2;
        this.f21344d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.UploadActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mVideoDoneTv = (TextView) Utils.m21577a(view, R.id.video_done_tv, "field 'mVideoDoneTv'", TextView.class);
        View a3 = Utils.m21578a(view, R.id.submit_tv, "method 'onClick'");
        this.f21345e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.UploadActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.left_fl, "method 'onClick'");
        this.f21346f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.UploadActivity_ViewBinding.4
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
        T t = this.f21342b;
        if (t != null) {
            t.mTitleEt = null;
            t.mMoneyTv = null;
            t.mUploadIv = null;
            t.mProcessPv = null;
            t.mChargeRl = null;
            t.mVideoDoneTv = null;
            this.f21343c.setOnClickListener(null);
            this.f21343c = null;
            this.f21344d.setOnClickListener(null);
            this.f21344d = null;
            this.f21345e.setOnClickListener(null);
            this.f21345e = null;
            this.f21346f.setOnClickListener(null);
            this.f21346f = null;
            this.f21342b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
