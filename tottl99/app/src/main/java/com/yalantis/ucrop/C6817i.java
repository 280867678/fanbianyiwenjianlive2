package com.yalantis.ucrop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* renamed from: com.yalantis.ucrop.i */
/* loaded from: classes.dex */
public class C6817i {

    /* renamed from: a */
    private Intent f25620a = new Intent();

    /* renamed from: b */
    private Bundle f25621b;

    private C6817i(Uri uri, Uri uri2) {
        Bundle bundle = new Bundle();
        this.f25621b = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.f25621b.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
    }

    /* renamed from: b */
    public static Uri m29618b(Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    /* renamed from: c */
    public static C6817i m29619c(Uri uri, Uri uri2) {
        return new C6817i(uri, uri2);
    }

    /* renamed from: a */
    public Intent mo24346a(Context context) {
        this.f25620a.setClass(context, UCropActivity.class);
        this.f25620a.putExtras(this.f25621b);
        return this.f25620a;
    }

    /* renamed from: d */
    public void mo24347d(Activity activity) {
        mo24348e(activity, 69);
    }

    /* renamed from: e */
    public void mo24348e(Activity activity, int i) {
        activity.startActivityForResult(mo24346a(activity), i);
    }

    /* renamed from: f */
    public C6817i mo24349f(float f, float f2) {
        this.f25621b.putFloat("com.yalantis.ucrop.AspectRatioX", f);
        this.f25621b.putFloat("com.yalantis.ucrop.AspectRatioY", f2);
        return this;
    }

    /* renamed from: g */
    public C6817i mo24350g(int i, int i2) {
        if (i < 10) {
            i = 10;
        }
        if (i2 < 10) {
            i2 = 10;
        }
        this.f25621b.putInt("com.yalantis.ucrop.MaxSizeX", i);
        this.f25621b.putInt("com.yalantis.ucrop.MaxSizeY", i2);
        return this;
    }
}
