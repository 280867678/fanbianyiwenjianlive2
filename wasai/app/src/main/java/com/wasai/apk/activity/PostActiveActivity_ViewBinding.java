package com.wasai.apk.activity;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.PostActiveActivity;
import com.wasai.apk.view.MyProcessView;

/* loaded from: classes2.dex */
public class PostActiveActivity_ViewBinding<T extends PostActiveActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20934b;

    /* renamed from: c */
    private View f20935c;

    /* renamed from: d */
    private View f20936d;

    /* renamed from: e */
    private View f20937e;

    /* renamed from: f */
    private View f20938f;

    public PostActiveActivity_ViewBinding(final T t, View view) {
        this.f20934b = t;
        t.mContentRv = (RecyclerView) Utils.m21577a(view, R.id.content_rv, "field 'mContentRv'", RecyclerView.class);
        t.mVideoFl = (FrameLayout) Utils.m21577a(view, R.id.video_fl, "field 'mVideoFl'", FrameLayout.class);
        t.mVideoIv = (ImageView) Utils.m21577a(view, R.id.video_iv, "field 'mVideoIv'", ImageView.class);
        View a = Utils.m21578a(view, R.id.video_charge_tv, "field 'mVideoChargeTv' and method 'onClick'");
        t.mVideoChargeTv = (TextView) Utils.m21576b(a, R.id.video_charge_tv, "field 'mVideoChargeTv'", TextView.class);
        this.f20935c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PostActiveActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mContentEt = (EditText) Utils.m21577a(view, R.id.content_et, "field 'mContentEt'", EditText.class);
        t.mUploadFl = (FrameLayout) Utils.m21577a(view, R.id.upload_fl, "field 'mUploadFl'", FrameLayout.class);
        t.mProcessPv = (MyProcessView) Utils.m21577a(view, R.id.process_pv, "field 'mProcessPv'", MyProcessView.class);
        t.mVideoDoneTv = (TextView) Utils.m21577a(view, R.id.video_done_tv, "field 'mVideoDoneTv'", TextView.class);
        t.mWhereTv = (TextView) Utils.m21577a(view, R.id.where_tv, "field 'mWhereTv'", TextView.class);
        t.mWhereIv = (ImageView) Utils.m21577a(view, R.id.where_iv, "field 'mWhereIv'", ImageView.class);
        View a2 = Utils.m21578a(view, R.id.video_delete_iv, "method 'onClick'");
        this.f20936d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PostActiveActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.right_text, "method 'onClick'");
        this.f20937e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PostActiveActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.where_ll, "method 'onClick'");
        this.f20938f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.PostActiveActivity_ViewBinding.4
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
        T t = this.f20934b;
        if (t != null) {
            t.mContentRv = null;
            t.mVideoFl = null;
            t.mVideoIv = null;
            t.mVideoChargeTv = null;
            t.mContentEt = null;
            t.mUploadFl = null;
            t.mProcessPv = null;
            t.mVideoDoneTv = null;
            t.mWhereTv = null;
            t.mWhereIv = null;
            this.f20935c.setOnClickListener(null);
            this.f20935c = null;
            this.f20936d.setOnClickListener(null);
            this.f20936d = null;
            this.f20937e.setOnClickListener(null);
            this.f20937e = null;
            this.f20938f.setOnClickListener(null);
            this.f20938f = null;
            this.f20934b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
