package com.soundcloud.android.crop;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

/* renamed from: com.soundcloud.android.crop.b */
/* loaded from: classes5.dex */
public class C11794b {

    /* renamed from: a */
    public static final int f40051a = 6709;

    /* renamed from: b */
    public static final int f40052b = 9162;

    /* renamed from: c */
    public static final int f40053c = 404;

    /* renamed from: d */
    private Intent f40054d = new Intent();

    /* renamed from: com.soundcloud.android.crop.b$a */
    /* loaded from: classes5.dex */
    interface AbstractC11795a {

        /* renamed from: a */
        public static final String f40055a = "aspect_x";

        /* renamed from: b */
        public static final String f40056b = "aspect_y";

        /* renamed from: c */
        public static final String f40057c = "max_x";

        /* renamed from: d */
        public static final String f40058d = "max_y";

        /* renamed from: e */
        public static final String f40059e = "error";
    }

    /* renamed from: a */
    public static C11794b m32807a(Uri uri, Uri uri2) {
        return new C11794b(uri, uri2);
    }

    private C11794b(Uri uri, Uri uri2) {
        this.f40054d.setData(uri);
        this.f40054d.putExtra("output", uri2);
    }

    /* renamed from: a */
    public C11794b m32816a(int i, int i2) {
        this.f40054d.putExtra(AbstractC11795a.f40055a, i);
        this.f40054d.putExtra(AbstractC11795a.f40056b, i2);
        return this;
    }

    /* renamed from: a */
    public C11794b m32817a() {
        this.f40054d.putExtra(AbstractC11795a.f40055a, 1);
        this.f40054d.putExtra(AbstractC11795a.f40056b, 1);
        return this;
    }

    /* renamed from: b */
    public C11794b m32805b(int i, int i2) {
        this.f40054d.putExtra(AbstractC11795a.f40057c, i);
        this.f40054d.putExtra(AbstractC11795a.f40058d, i2);
        return this;
    }

    /* renamed from: a */
    public void m32815a(Activity activity) {
        m32814a(activity, f40051a);
    }

    /* renamed from: a */
    public void m32814a(Activity activity, int i) {
        activity.startActivityForResult(m32813a((Context) activity), i);
    }

    /* renamed from: a */
    public void m32812a(Context context, Fragment fragment) {
        m32811a(context, fragment, f40051a);
    }

    /* renamed from: a */
    public void m32810a(Context context, android.support.p019v4.app.Fragment fragment) {
        m32809a(context, fragment, f40051a);
    }

    @TargetApi(11)
    /* renamed from: a */
    public void m32811a(Context context, Fragment fragment, int i) {
        fragment.startActivityForResult(m32813a(context), i);
    }

    /* renamed from: a */
    public void m32809a(Context context, android.support.p019v4.app.Fragment fragment, int i) {
        fragment.startActivityForResult(m32813a(context), i);
    }

    /* renamed from: a */
    public Intent m32813a(Context context) {
        this.f40054d.setClass(context, CropImageActivity.class);
        return this.f40054d;
    }

    /* renamed from: a */
    public static Uri m32808a(Intent intent) {
        return (Uri) intent.getParcelableExtra("output");
    }

    /* renamed from: b */
    public static Throwable m32797b(Intent intent) {
        return (Throwable) intent.getSerializableExtra("error");
    }

    /* renamed from: b */
    public static void m32804b(Activity activity) {
        m32803b(activity, (int) f40052b);
    }

    /* renamed from: b */
    public static void m32801b(Context context, Fragment fragment) {
        m32800b(context, fragment, (int) f40052b);
    }

    /* renamed from: b */
    public static void m32799b(Context context, android.support.p019v4.app.Fragment fragment) {
        m32798b(context, fragment, (int) f40052b);
    }

    /* renamed from: b */
    public static void m32803b(Activity activity, int i) {
        try {
            activity.startActivityForResult(m32806b(), i);
        } catch (ActivityNotFoundException unused) {
            m32802b((Context) activity);
        }
    }

    @TargetApi(11)
    /* renamed from: b */
    public static void m32800b(Context context, Fragment fragment, int i) {
        try {
            fragment.startActivityForResult(m32806b(), i);
        } catch (ActivityNotFoundException unused) {
            m32802b(context);
        }
    }

    /* renamed from: b */
    public static void m32798b(Context context, android.support.p019v4.app.Fragment fragment, int i) {
        try {
            fragment.startActivityForResult(m32806b(), i);
        } catch (ActivityNotFoundException unused) {
            m32802b(context);
        }
    }

    /* renamed from: b */
    private static Intent m32806b() {
        return new Intent("android.intent.action.GET_CONTENT").setType("image/*");
    }

    /* renamed from: b */
    private static void m32802b(Context context) {
        Toast.makeText(context, C11789R.string.crop__pick_error, 0).show();
    }
}
