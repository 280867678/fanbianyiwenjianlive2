package com.wasai.apk.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ApplyUploadVideoActivity;

/* loaded from: classes2.dex */
public class ApplyUploadVideoActivity_ViewBinding<T extends ApplyUploadVideoActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20217b;

    /* renamed from: c */
    private View f20218c;

    /* renamed from: d */
    private View f20219d;

    public ApplyUploadVideoActivity_ViewBinding(final T t, View view) {
        this.f20217b = t;
        t.videoIv = (ImageView) Utils.m21577a(view, R.id.video_iv, "field 'videoIv'", ImageView.class);
        t.videoInfoTv = (TextView) Utils.m21577a(view, R.id.video_info_tv, "field 'videoInfoTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.select_iv, "method 'onClick'");
        this.f20218c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyUploadVideoActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.done_tv, "method 'onClick'");
        this.f20219d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ApplyUploadVideoActivity_ViewBinding.2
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
        T t = this.f20217b;
        if (t != null) {
            t.videoIv = null;
            t.videoInfoTv = null;
            this.f20218c.setOnClickListener(null);
            this.f20218c = null;
            this.f20219d.setOnClickListener(null);
            this.f20219d = null;
            this.f20217b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
