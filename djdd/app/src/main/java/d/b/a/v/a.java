package d.b.a.v;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import d.b.a.q.h;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: ApplicationVersionSignature.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7249a = "AppVersionSignature";

    /* renamed from: b  reason: collision with root package name */
    private static final ConcurrentMap<String, h> f7250b = new ConcurrentHashMap();

    private a() {
    }

    @w0
    static void a() {
        f7250b.clear();
    }

    @g0
    public static h b(@g0 Context context) {
        String packageName = context.getPackageName();
        h hVar = f7250b.get(packageName);
        if (hVar != null) {
            return hVar;
        }
        h c2 = c(context);
        h putIfAbsent = f7250b.putIfAbsent(packageName, c2);
        return putIfAbsent == null ? c2 : putIfAbsent;
    }

    @g0
    private static h c(@g0 Context context) {
        return new d(a(a(context)));
    }

    @g0
    private static String a(@h0 PackageInfo packageInfo) {
        if (packageInfo != null) {
            return String.valueOf(packageInfo.versionCode);
        }
        return UUID.randomUUID().toString();
    }

    @h0
    private static PackageInfo a(@g0 Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e(f7249a, "Cannot resolve info for" + context.getPackageName(), e2);
            return null;
        }
    }
}
