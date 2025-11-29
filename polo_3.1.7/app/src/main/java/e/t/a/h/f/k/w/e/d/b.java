package e.t.a.h.f.k.w.e.d;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.support.v4.app.Fragment;
import android.support.v4.content.FileProvider;
import android.support.v4.os.EnvironmentCompat;
import e.t.a.h.f.k.w.e.a.a;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: MediaStoreCompat.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<Activity> f13658a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference<Fragment> f13659b = null;

    /* renamed from: c  reason: collision with root package name */
    public a f13660c;

    /* renamed from: d  reason: collision with root package name */
    public Uri f13661d;

    /* renamed from: e  reason: collision with root package name */
    public String f13662e;

    public b(Activity activity) {
        this.f13658a = new WeakReference<>(activity);
    }

    public static boolean a(Context context) {
        return context.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera");
    }

    public String b() {
        return this.f13662e;
    }

    public Uri c() {
        return this.f13661d;
    }

    public void a(a aVar) {
        this.f13660c = aVar;
    }

    public void a(Context context, int i2) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            File file = null;
            try {
                file = a();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            if (file != null) {
                this.f13662e = file.getAbsolutePath();
                this.f13661d = FileProvider.getUriForFile(this.f13658a.get(), this.f13660c.f13633b, file);
                intent.putExtra("output", this.f13661d);
                intent.addFlags(2);
                if (Build.VERSION.SDK_INT < 21) {
                    for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 65536)) {
                        context.grantUriPermission(resolveInfo.activityInfo.packageName, this.f13661d, 3);
                    }
                }
                WeakReference<Fragment> weakReference = this.f13659b;
                if (weakReference != null) {
                    weakReference.get().startActivityForResult(intent, i2);
                } else {
                    this.f13658a.get().startActivityForResult(intent, i2);
                }
            }
        }
    }

    public final File a() throws IOException {
        File file;
        String format = String.format("JPEG_%s.jpg", new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()));
        if (this.f13660c.f13632a) {
            file = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            if (!file.exists()) {
                file.mkdirs();
            }
        } else {
            file = this.f13658a.get().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        }
        String str = this.f13660c.f13634c;
        if (str != null) {
            File file2 = new File(file, str);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            file = file2;
        }
        File file3 = new File(file, format);
        if (!"mounted".equals(EnvironmentCompat.getStorageState(file3))) {
            return null;
        }
        return file3;
    }
}
