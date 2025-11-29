package p067e.slzhibo.library.ui.view.widget.matisse.internal.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.content.FileProvider;
import android.support.p001v4.p003os.EnvironmentCompat;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.CaptureStrategy;

/* renamed from: e.t.a.h.f.k.w.e.d.b */
/* loaded from: classes2.dex */
public class MediaStoreCompat {

    /* renamed from: a */
    public final WeakReference<Activity> f19739a;

    /* renamed from: b */
    public final WeakReference<Fragment> f19740b = null;

    /* renamed from: c */
    public CaptureStrategy f19741c;

    /* renamed from: d */
    public Uri f19742d;

    /* renamed from: e */
    public String f19743e;

    public MediaStoreCompat(Activity activity) {
        this.f19739a = new WeakReference<>(activity);
    }

    /* renamed from: a */
    public static boolean m1994a(Context context) {
        return context.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera");
    }

    /* renamed from: b */
    public String m1991b() {
        return this.f19743e;
    }

    /* renamed from: c */
    public Uri m1990c() {
        return this.f19742d;
    }

    /* renamed from: a */
    public void m1992a(CaptureStrategy aVar) {
        this.f19741c = aVar;
    }

    /* renamed from: a */
    public void m1993a(Context context, int i) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            File file = null;
            try {
                file = m1995a();
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (file != null) {
                this.f19743e = file.getAbsolutePath();
                this.f19742d = FileProvider.getUriForFile(this.f19739a.get(), this.f19741c.f19701b, file);
                intent.putExtra("output", this.f19742d);
                intent.addFlags(2);
                if (Build.VERSION.SDK_INT < 21) {
                    for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 65536)) {
                        context.grantUriPermission(resolveInfo.activityInfo.packageName, this.f19742d, 3);
                    }
                }
                WeakReference<Fragment> weakReference = this.f19740b;
                if (weakReference != null) {
                    weakReference.get().startActivityForResult(intent, i);
                } else {
                    this.f19739a.get().startActivityForResult(intent, i);
                }
            }
        }
    }

    /* renamed from: a */
    public final File m1995a() throws IOException {
        File file;
        String format = String.format("JPEG_%s.jpg", new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()));
        if (this.f19741c.f19700a) {
            file = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            if (!file.exists()) {
                file.mkdirs();
            }
        } else {
            file = this.f19739a.get().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        }
        String str = this.f19741c.f19702c;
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
