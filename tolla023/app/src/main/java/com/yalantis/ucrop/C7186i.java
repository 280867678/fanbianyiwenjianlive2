package com.yalantis.ucrop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* renamed from: com.yalantis.ucrop.i */
/* loaded from: classes2.dex */
public class C7186i {

    /* renamed from: a */
    private Intent f29227a = new Intent();

    /* renamed from: b */
    private Bundle f29228b;

    private C7186i(Uri uri, Uri uri2) {
        Bundle bundle = new Bundle();
        this.f29228b = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.f29228b.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
    }

    /* renamed from: b */
    public static Uri m2849b(Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    /* renamed from: c */
    public static C7186i m2848c(Uri uri, Uri uri2) {
        return new C7186i(uri, uri2);
    }

    /* renamed from: a */
    public Intent m2850a(Context context) {
        this.f29227a.setClass(context, UCropActivity.class);
        this.f29227a.putExtras(this.f29228b);
        return this.f29227a;
    }

    /* renamed from: d */
    public void m2847d(Activity activity) {
        m2846e(activity, 69);
    }

    /* renamed from: e */
    public void m2846e(Activity activity, int i) {
        activity.startActivityForResult(m2850a(activity), i);
    }

    /* renamed from: f */
    public C7186i m2845f(float f, float f2) {
        this.f29228b.putFloat("com.yalantis.ucrop.AspectRatioX", f);
        this.f29228b.putFloat("com.yalantis.ucrop.AspectRatioY", f2);
        return this;
    }

    /* renamed from: g */
    public C7186i m2844g(int i, int i2) {
        if (i < 10) {
            i = 10;
        }
        if (i2 < 10) {
            i2 = 10;
        }
        this.f29228b.putInt("com.yalantis.ucrop.MaxSizeX", i);
        this.f29228b.putInt("com.yalantis.ucrop.MaxSizeY", i2);
        return this;
    }
}
