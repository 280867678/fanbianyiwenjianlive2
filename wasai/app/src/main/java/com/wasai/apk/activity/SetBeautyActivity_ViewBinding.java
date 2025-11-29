package com.wasai.apk.activity;

import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.SetBeautyActivity;
import com.wasai.apk.view.ThridSwitchSeekBar;

/* loaded from: classes2.dex */
public class SetBeautyActivity_ViewBinding<T extends SetBeautyActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21197b;

    /* renamed from: c */
    private View f21198c;

    /* renamed from: d */
    private View f21199d;

    /* renamed from: e */
    private View f21200e;

    public SetBeautyActivity_ViewBinding(final T t, View view) {
        this.f21197b = t;
        t.mContentFl = (ConstraintLayout) Utils.m21577a(view, R.id.content_fl, "field 'mContentFl'", ConstraintLayout.class);
        t.f21191ff = (FrameLayout) Utils.m21577a(view, R.id.ff, "field 'ff'", FrameLayout.class);
        View a = Utils.m21578a(view, R.id.live_btn_beautification, "field 'beautyBtn' and method 'onClick'");
        t.beautyBtn = (ImageView) Utils.m21576b(a, R.id.live_btn_beautification, "field 'beautyBtn'", ImageView.class);
        this.f21198c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetBeautyActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        t.lighteningContrastLevel_seekbar = (ThridSwitchSeekBar) Utils.m21577a(view, R.id.third_switch_seekBar, "field 'lighteningContrastLevel_seekbar'", ThridSwitchSeekBar.class);
        t.lightening = (SeekBar) Utils.m21577a(view, R.id.lightening, "field 'lightening'", SeekBar.class);
        t.smoothness = (SeekBar) Utils.m21577a(view, R.id.smoothness, "field 'smoothness'", SeekBar.class);
        t.redness = (SeekBar) Utils.m21577a(view, R.id.redness, "field 'redness'", SeekBar.class);
        View a2 = Utils.m21578a(view, R.id.finish_iv, "method 'onClick'");
        this.f21199d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetBeautyActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.switch_iv, "method 'onClick'");
        this.f21200e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SetBeautyActivity_ViewBinding.3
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
        T t = this.f21197b;
        if (t != null) {
            t.mContentFl = null;
            t.f21191ff = null;
            t.beautyBtn = null;
            t.lighteningContrastLevel_seekbar = null;
            t.lightening = null;
            t.smoothness = null;
            t.redness = null;
            this.f21198c.setOnClickListener(null);
            this.f21198c = null;
            this.f21199d.setOnClickListener(null);
            this.f21199d = null;
            this.f21200e.setOnClickListener(null);
            this.f21200e = null;
            this.f21197b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
