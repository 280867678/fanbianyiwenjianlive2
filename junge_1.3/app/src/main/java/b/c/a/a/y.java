package b.c.a.a;

import a.h.b.a;
import a.h.b.b;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.junge.algorithmAide.Activity.SplashActivity;

/* loaded from: classes.dex */
public class y implements DialogInterface.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SplashActivity f2596b;

    public y(SplashActivity splashActivity) {
        this.f2596b = splashActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        SplashActivity splashActivity = this.f2596b;
        String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
        int i2 = b.f743b;
        if (Build.VERSION.SDK_INT >= 23) {
            if (splashActivity instanceof b.AbstractC0012b) {
                splashActivity.b(1);
            }
            splashActivity.requestPermissions(strArr, 1);
        } else if (splashActivity instanceof b.a) {
            new Handler(Looper.getMainLooper()).post(new a(strArr, splashActivity, 1));
        }
    }
}
