package tencent.p310j7;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.j7.a */
/* loaded from: classes.dex */
public class C2600a {

    /* renamed from: a */
    public final Context f11596a;

    public C2600a(Context context) {
        this.f11596a = context;
    }

    /* renamed from: a */
    public ApplicationInfo m7804a(String str, int i) {
        return this.f11596a.getPackageManager().getApplicationInfo(str, i);
    }

    /* renamed from: b */
    public PackageInfo m7803b(String str, int i) {
        return this.f11596a.getPackageManager().getPackageInfo(str, i);
    }

    /* renamed from: c */
    public boolean m7802c() {
        if (Binder.getCallingUid() == Process.myUid()) {
            return C5817h0.m2495Q(this.f11596a);
        }
        String nameForUid = this.f11596a.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return this.f11596a.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }
}
