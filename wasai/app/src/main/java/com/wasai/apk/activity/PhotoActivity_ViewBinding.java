package com.wasai.apk.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.github.chrisbanes.photoview.PhotoView;
import com.wasai.apk.R;
import com.wasai.apk.activity.PhotoActivity;

/* loaded from: classes2.dex */
public class PhotoActivity_ViewBinding<T extends PhotoActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20889b;

    public PhotoActivity_ViewBinding(T t, View view) {
        this.f20889b = t;
        t.mContentPv = (PhotoView) Utils.m21577a(view, R.id.content_pv, "field 'mContentPv'", PhotoView.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20889b;
        if (t != null) {
            t.mContentPv = null;
            this.f20889b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
