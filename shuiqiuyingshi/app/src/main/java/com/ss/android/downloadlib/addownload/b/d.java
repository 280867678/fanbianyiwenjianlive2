package com.ss.android.downloadlib.addownload.b;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Pair;
import com.ss.android.downloadlib.addownload.j;
import com.ss.android.downloadlib.g.l;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: InstalledAppManager.java */
/* loaded from: classes6.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static volatile d f4197a;
    private static final String[] c = {"com", "android", "ss"};
    private static final int[] d = {3101, 3102, 3103, 3201, 3202, 3203};

    /* renamed from: b  reason: collision with root package name */
    private final LinkedList<a> f4198b = new LinkedList<>();

    private d() {
    }

    public static d a() {
        if (f4197a == null) {
            synchronized (d.class) {
                if (f4197a == null) {
                    f4197a = new d();
                }
            }
        }
        return f4197a;
    }

    public void a(String str) {
        a c2;
        b();
        if (!TextUtils.isEmpty(str) && (c2 = c(str)) != null) {
            synchronized (this.f4198b) {
                this.f4198b.add(c2);
            }
        }
    }

    public void b(String str) {
        b();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f4198b) {
            Iterator<a> it = this.f4198b.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().f4199a)) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public a a(com.ss.android.downloadad.api.a.b bVar) {
        if (bVar == null) {
            return null;
        }
        b();
        synchronized (this.f4198b) {
            Iterator<a> it = this.f4198b.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.e > bVar.C()) {
                    return next;
                }
            }
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0096, code lost:
        r7[1] = r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<a, Integer> b(com.ss.android.downloadad.api.a.b bVar) {
        int i;
        a next;
        if (bVar == null) {
            return null;
        }
        try {
            b();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.f4198b.isEmpty()) {
            return null;
        }
        String N = bVar.N();
        String e = bVar.e();
        String J = bVar.J();
        int I = bVar.I();
        int length = d.length;
        a[] aVarArr = new a[length];
        synchronized (this.f4198b) {
            Iterator<a> it = this.f4198b.iterator();
            PackageInfo packageInfo = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                if (next.e >= bVar.C()) {
                    if (TextUtils.isEmpty(N)) {
                        if (packageInfo == null) {
                            packageInfo = l.a(bVar);
                        }
                        if (packageInfo != null) {
                            try {
                                N = (String) j.getContext().getPackageManager().getApplicationLabel(packageInfo.applicationInfo);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(N) && !TextUtils.isEmpty(next.d)) {
                        N = N.toLowerCase();
                        if (N.equals(next.d)) {
                            aVarArr[0] = next;
                            break;
                        } else if (N.contains(next.d) || next.d.contains(N)) {
                            break;
                        }
                    }
                    if (TextUtils.isEmpty(e)) {
                        if (packageInfo == null) {
                            packageInfo = l.a(bVar);
                        }
                        if (packageInfo != null) {
                            e = packageInfo.packageName;
                        }
                    }
                    if (!TextUtils.isEmpty(e) && !TextUtils.isEmpty(next.f4199a)) {
                        e = e.toLowerCase();
                        if (e.contains(next.f4199a) || next.f4199a.contains(e)) {
                            break;
                        } else if (aVarArr[3] == null) {
                            if (a(e, next.f4199a)) {
                                aVarArr[3] = next;
                            }
                        }
                    }
                    if (aVarArr[4] == null) {
                        if (TextUtils.isEmpty(J)) {
                            if (packageInfo == null) {
                                packageInfo = l.a(bVar);
                            }
                            if (packageInfo != null) {
                                J = packageInfo.versionName;
                            }
                        }
                        if (!TextUtils.isEmpty(J) && !TextUtils.isEmpty(next.c)) {
                            J = J.toLowerCase();
                            if (J.equals(next.c)) {
                                aVarArr[4] = next;
                            }
                        }
                        if (aVarArr[5] == null) {
                            if (I <= 0) {
                                if (packageInfo == null) {
                                    packageInfo = l.a(bVar);
                                }
                                if (packageInfo != null) {
                                    I = packageInfo.versionCode;
                                }
                            }
                            if (I == next.f4200b) {
                                aVarArr[5] = next;
                            }
                        }
                    }
                }
            }
            aVarArr[2] = next;
        }
        for (i = 0; i < length; i++) {
            if (aVarArr[i] != null) {
                return new Pair<>(aVarArr[i], Integer.valueOf(d[i]));
            }
        }
        return null;
    }

    private void b() {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.f4198b) {
            Iterator<a> it = this.f4198b.iterator();
            while (it.hasNext() && currentTimeMillis - it.next().e > 1800000) {
                it.remove();
            }
        }
    }

    private a c(String str) {
        try {
            PackageManager packageManager = j.getContext().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return new a(str, packageInfo.versionCode, packageInfo.versionName, (String) packageManager.getApplicationLabel(packageInfo.applicationInfo), System.currentTimeMillis());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static boolean a(String str, String str2) {
        String[] split;
        String[] split2;
        boolean z;
        try {
            split = str.split("\\.");
            split2 = str2.split("\\.");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (split.length != 0 && split2.length != 0) {
            int i = 0;
            int i2 = 0;
            for (String str3 : split) {
                String[] strArr = c;
                int length = strArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z = false;
                        break;
                    }
                    String str4 = strArr[i3];
                    if (str4.equals(str3)) {
                        if (i < split2.length && str4.equals(split2[i])) {
                            i++;
                        }
                        z = true;
                    } else {
                        i3++;
                    }
                }
                if (!z) {
                    int i4 = i2;
                    int i5 = i;
                    while (i < split2.length) {
                        if (str3.equals(split2[i])) {
                            if (i == i5) {
                                i5++;
                            }
                            i4++;
                            if (i4 >= 2) {
                                return true;
                            }
                        }
                        i++;
                    }
                    i = i5;
                    i2 = i4;
                }
            }
            return false;
        }
        return false;
    }

    /* compiled from: InstalledAppManager.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f4199a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4200b;
        public final String c;
        public final String d;
        public final long e;

        private a(String str, int i, String str2, String str3, long j) {
            this.f4199a = str;
            this.f4200b = i;
            String str4 = null;
            this.c = str2 != null ? str2.toLowerCase() : null;
            this.d = str3 != null ? str3.toLowerCase() : str4;
            this.e = j;
        }
    }
}
