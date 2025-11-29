package com.yalantis.ucrop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* renamed from: com.yalantis.ucrop.i */
/* loaded from: classes.dex */
public class C6844i {

    /* renamed from: a */
    private Intent f28469a = new Intent();

    /* renamed from: b */
    private Bundle f28470b;

    private C6844i(Uri uri, Uri uri2) {
        Bundle bundle = new Bundle();
        this.f28470b = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.f28470b.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
    }

    /* renamed from: b */
    public static Uri m2720b(Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    /* renamed from: c */
    public static C6844i m2719c(Uri uri, Uri uri2) {
        return new C6844i(uri, uri2);
    }

    /* renamed from: a */
    public Intent m2721a(Context context) {
        this.f28469a.setClass(context, UCropActivity.class);
        this.f28469a.putExtras(this.f28470b);
        return this.f28469a;
    }

    /* renamed from: d */
    public void m2718d(Activity activity) {
        m2717e(activity, 69);
    }

    /* renamed from: e */
    public void m2717e(Activity activity, int i) {
        activity.startActivityForResult(m2721a(activity), i);
    }

    /* renamed from: f */
    public C6844i m2716f(float f, float f2) {
        this.f28470b.putFloat("com.yalantis.ucrop.AspectRatioX", f);
        this.f28470b.putFloat("com.yalantis.ucrop.AspectRatioY", f2);
        return this;
    }

    /* renamed from: g */
    public C6844i m2715g(int i, int i2) {
        if (i < 10) {
            i = 10;
        }
        if (i2 < 10) {
            i2 = 10;
        }
        this.f28470b.putInt("com.yalantis.ucrop.MaxSizeX", i);
        this.f28470b.putInt("com.yalantis.ucrop.MaxSizeY", i2);
        return this;
    }
}
