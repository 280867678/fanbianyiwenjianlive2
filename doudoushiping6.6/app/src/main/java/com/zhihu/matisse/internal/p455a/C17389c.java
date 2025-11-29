package com.zhihu.matisse.internal.p455a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.content.FileProvider;
import android.support.p019v4.p021os.EnvironmentCompat;
import com.zhihu.matisse.internal.entity.C17399a;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.zhihu.matisse.internal.a.c */
/* loaded from: classes5.dex */
public class C17389c {

    /* renamed from: a */
    private final WeakReference<Activity> f55218a;

    /* renamed from: b */
    private final WeakReference<Fragment> f55219b;

    /* renamed from: c */
    private C17399a f55220c;

    /* renamed from: d */
    private Uri f55221d;

    /* renamed from: e */
    private String f55222e;

    public C17389c(Activity activity) {
        this.f55218a = new WeakReference<>(activity);
        this.f55219b = null;
    }

    public C17389c(Activity activity, Fragment fragment) {
        this.f55218a = new WeakReference<>(activity);
        this.f55219b = new WeakReference<>(fragment);
    }

    /* renamed from: a */
    public static boolean m18493a(Context context) {
        return context.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera");
    }

    /* renamed from: a */
    public void m18491a(C17399a aVar) {
        this.f55220c = aVar;
    }

    /* renamed from: a */
    public void m18492a(Context context, int i) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            File file = null;
            try {
                file = m18489c();
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (file != null) {
                this.f55222e = file.getAbsolutePath();
                this.f55221d = FileProvider.getUriForFile(this.f55218a.get(), this.f55220c.f55245b, file);
                intent.putExtra("output", this.f55221d);
                intent.addFlags(2);
                if (Build.VERSION.SDK_INT < 21) {
                    for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 65536)) {
                        context.grantUriPermission(resolveInfo.activityInfo.packageName, this.f55221d, 3);
                    }
                }
                WeakReference<Fragment> weakReference = this.f55219b;
                if (weakReference != null) {
                    weakReference.get().startActivityForResult(intent, i);
                } else {
                    this.f55218a.get().startActivityForResult(intent, i);
                }
            }
        }
    }

    /* renamed from: c */
    private File m18489c() throws IOException {
        File file;
        String format = String.format("JPEG_%s.jpg", new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()));
        if (this.f55220c.f55244a) {
            file = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        } else {
            file = this.f55218a.get().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        }
        File file2 = new File(file, format);
        if (!"mounted".equals(EnvironmentCompat.getStorageState(file2))) {
            return null;
        }
        return file2;
    }

    /* renamed from: a */
    public Uri m18494a() {
        return this.f55221d;
    }

    /* renamed from: b */
    public String m18490b() {
        return this.f55222e;
    }
}
