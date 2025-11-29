package a.h.b;

import a.h.b.b;
import android.app.Activity;
import android.content.pm.PackageManager;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String[] f740b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Activity f741c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f742d;

    public a(String[] strArr, Activity activity, int i) {
        this.f740b = strArr;
        this.f741c = activity;
        this.f742d = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArr = new int[this.f740b.length];
        PackageManager packageManager = this.f741c.getPackageManager();
        String packageName = this.f741c.getPackageName();
        int length = this.f740b.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = packageManager.checkPermission(this.f740b[i], packageName);
        }
        ((b.a) this.f741c).onRequestPermissionsResult(this.f742d, this.f740b, iArr);
    }
}
