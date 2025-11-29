package com.wasai.apk.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.pili.pldroid.player.widget.PLVideoView;
import com.wasai.apk.R;
import com.wasai.apk.activity.WaitActorActivity;

/* loaded from: classes2.dex */
public class WaitActorActivity_ViewBinding<T extends WaitActorActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21670b;

    /* renamed from: c */
    private View f21671c;

    /* renamed from: d */
    private View f21672d;

    /* renamed from: e */
    private View f21673e;

    public WaitActorActivity_ViewBinding(final T t, View view) {
        this.f21670b = t;
        t.mHeadIv = (ImageView) Utils.m21577a(view, R.id.head_iv, "field 'mHeadIv'", ImageView.class);
        t.mNameTv = (TextView) Utils.m21577a(view, R.id.name_tv, "field 'mNameTv'", TextView.class);
        t.mContentIv = (ImageView) Utils.m21577a(view, R.id.content_iv, "field 'mContentIv'", ImageView.class);
        View a = Utils.m21578a(view, R.id.camera_ll, "field 'mCameraLl' and method 'onClick'");
        t.mCameraLl = (LinearLayout) Utils.m21576b(a, R.id.camera_ll, "field 'mCameraLl'", LinearLayout.class);
        this.f21671c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WaitActorActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.mCameraIv = (ImageView) Utils.m21577a(view, R.id.camera_iv, "field 'mCameraIv'", ImageView.class);
        t.mCameraTv = (TextView) Utils.m21577a(view, R.id.camera_tv, "field 'mCameraTv'", TextView.class);
        t.mVideoView = (PLVideoView) Utils.m21577a(view, R.id.video_view, "field 'mVideoView'", PLVideoView.class);
        View a2 = Utils.m21578a(view, R.id.hang_up_tv, "method 'onClick'");
        this.f21672d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WaitActorActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.accept_tv, "method 'onClick'");
        this.f21673e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.WaitActorActivity_ViewBinding.3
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
        T t = this.f21670b;
        if (t != null) {
            t.mHeadIv = null;
            t.mNameTv = null;
            t.mContentIv = null;
            t.mCameraLl = null;
            t.mCameraIv = null;
            t.mCameraTv = null;
            t.mVideoView = null;
            this.f21671c.setOnClickListener(null);
            this.f21671c = null;
            this.f21672d.setOnClickListener(null);
            this.f21672d = null;
            this.f21673e.setOnClickListener(null);
            this.f21673e = null;
            this.f21670b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
