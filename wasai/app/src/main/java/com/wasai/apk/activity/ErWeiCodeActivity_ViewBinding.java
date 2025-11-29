package com.wasai.apk.activity;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ErWeiCodeActivity;

/* loaded from: classes2.dex */
public class ErWeiCodeActivity_ViewBinding<T extends ErWeiCodeActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20529b;

    /* renamed from: c */
    private View f20530c;

    public ErWeiCodeActivity_ViewBinding(final T t, View view) {
        this.f20529b = t;
        t.mContentFl = (FrameLayout) Utils.m21577a(view, R.id.content_fl, "field 'mContentFl'", FrameLayout.class);
        t.mContentIv = (ImageView) Utils.m21577a(view, R.id.content_iv, "field 'mContentIv'", ImageView.class);
        t.mCodeIv = (ImageView) Utils.m21577a(view, R.id.code_iv, "field 'mCodeIv'", ImageView.class);
        View a = Utils.m21578a(view, R.id.right_text, "method 'onClick'");
        this.f20530c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ErWeiCodeActivity_ViewBinding.1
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
        T t = this.f20529b;
        if (t != null) {
            t.mContentFl = null;
            t.mContentIv = null;
            t.mCodeIv = null;
            this.f20530c.setOnClickListener(null);
            this.f20530c = null;
            this.f20529b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
