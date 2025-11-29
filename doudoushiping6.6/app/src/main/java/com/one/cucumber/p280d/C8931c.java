package com.one.cucumber.p280d;

import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.one.cucumber.p290i.C8985a;

/* renamed from: com.one.cucumber.d.c */
/* loaded from: classes4.dex */
public class C8931c<Z> implements RequestListener<Z> {

    /* renamed from: a */
    private final String f29440a;

    @Override // com.bumptech.glide.request.RequestListener
    public boolean onResourceReady(Z z, Object obj, Target<Z> target, DataSource dataSource, boolean z2) {
        return false;
    }

    public C8931c(String str) {
        this.f29440a = str;
    }

    @Override // com.bumptech.glide.request.RequestListener
    public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target<Z> target, boolean z) {
        m41331a(glideException);
        return false;
    }

    /* renamed from: a */
    private void m41331a(GlideException glideException) {
        C8985a.m41182a(this.f29440a, glideException != null ? glideException.getMessage() : "");
    }
}
