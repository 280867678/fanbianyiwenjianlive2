package com.wasai.apk.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.SettingActivity;

/* loaded from: classes2.dex */
public class SettingActivity_ViewBinding<T extends SettingActivity> implements Unbinder {

    /* renamed from: b */
    protected T f21260b;

    /* renamed from: c */
    private View f21261c;

    /* renamed from: d */
    private View f21262d;

    /* renamed from: e */
    private View f21263e;

    /* renamed from: f */
    private View f21264f;

    /* renamed from: g */
    private View f21265g;

    /* renamed from: h */
    private View f21266h;

    /* renamed from: i */
    private View f21267i;

    public SettingActivity_ViewBinding(final T t, View view) {
        this.f21260b = t;
        t.mCheckTv = (TextView) Utils.m21577a(view, R.id.check_tv, "field 'mCheckTv'", TextView.class);
        t.mCacheNumberTv = (TextView) Utils.m21577a(view, R.id.cache_number_tv, "field 'mCacheNumberTv'", TextView.class);
        View a = Utils.m21578a(view, R.id.sound_iv, "field 'mSoundIv' and method 'onClick'");
        t.mSoundIv = (ImageView) Utils.m21576b(a, R.id.sound_iv, "field 'mSoundIv'", ImageView.class);
        this.f21261c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SettingActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a2 = Utils.m21578a(view, R.id.vibrate_iv, "field 'mVibrateIv' and method 'onClick'");
        t.mVibrateIv = (ImageView) Utils.m21576b(a2, R.id.vibrate_iv, "field 'mVibrateIv'", ImageView.class);
        this.f21262d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SettingActivity_ViewBinding.2
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a3 = Utils.m21578a(view, R.id.opinion_rl, "method 'onClick'");
        this.f21263e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SettingActivity_ViewBinding.3
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a4 = Utils.m21578a(view, R.id.exit_tv, "method 'onClick'");
        this.f21264f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SettingActivity_ViewBinding.4
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a5 = Utils.m21578a(view, R.id.check_rl, "method 'onClick'");
        this.f21265g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SettingActivity_ViewBinding.5
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a6 = Utils.m21578a(view, R.id.clear_cache_tv, "method 'onClick'");
        this.f21266h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SettingActivity_ViewBinding.6
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
        View a7 = Utils.m21578a(view, R.id.black_tv, "method 'onClick'");
        this.f21267i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.SettingActivity_ViewBinding.7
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
        T t = this.f21260b;
        if (t != null) {
            t.mCheckTv = null;
            t.mCacheNumberTv = null;
            t.mSoundIv = null;
            t.mVibrateIv = null;
            this.f21261c.setOnClickListener(null);
            this.f21261c = null;
            this.f21262d.setOnClickListener(null);
            this.f21262d = null;
            this.f21263e.setOnClickListener(null);
            this.f21263e = null;
            this.f21264f.setOnClickListener(null);
            this.f21264f = null;
            this.f21265g.setOnClickListener(null);
            this.f21265g = null;
            this.f21266h.setOnClickListener(null);
            this.f21266h = null;
            this.f21267i.setOnClickListener(null);
            this.f21267i = null;
            this.f21260b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
