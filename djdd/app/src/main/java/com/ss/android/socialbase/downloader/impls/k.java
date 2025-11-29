package com.ss.android.socialbase.downloader.impls;

import android.text.TextUtils;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.f.b;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.b.f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DownloadCache.java */
/* loaded from: classes.dex */
public class k implements com.ss.android.socialbase.downloader.downloader.k {

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray<c> f6019a = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    private final SparseArray<List<b>> f6020b = new SparseArray<>();

    /* renamed from: ًًٌٍٍََََُِِِّّْْْٜٟٕٜٖٖٟٚٞٔٛٚٙٗٓٛ٘ٙٗٛٚٛ  reason: not valid java name and contains not printable characters */
    private static int m5120(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-307523544);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍُِِّّٖٜٕٜٖٕٟٟٟٕٓٗٔٝٙٔٗٔٙٙٔٗٝٗ٘٘ٗٓٞٙ  reason: not valid java name and contains not printable characters */
    private static String m5121(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21679));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58309));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39360));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public SparseArray<c> a() {
        return this.f6019a;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, int i3, int i4, int i5) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, List<b> list) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<c> b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f6019a) {
            if (this.f6019a.size() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.f6019a.size(); i2++) {
                c cVar = this.f6019a.get(this.f6019a.keyAt(i2));
                if (cVar != null && !TextUtils.isEmpty(cVar.z()) && cVar.z().equals(str) && cVar.A0() == -3) {
                    arrayList.add(cVar);
                }
            }
            return arrayList;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(b bVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c c(int i2) {
        c cVar;
        synchronized (this.f6019a) {
            cVar = null;
            try {
                cVar = this.f6019a.get(i2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return cVar;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean c() {
        return false;
    }

    public SparseArray<List<b>> d() {
        return this.f6020b;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public synchronized void e(int i2) {
        this.f6020b.remove(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c f(int i2) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.a(5);
            c2.c(false);
        }
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c g(int i2) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.a(1);
        }
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c h(int i2) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.a(-7);
        }
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<b> i(int i2) {
        return this.f6020b.get(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c a(int i2) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.a(2);
        }
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean d(int i2) {
        b(i2);
        e(i2);
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<c> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f6019a) {
            if (this.f6019a.size() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.f6019a.size(); i2++) {
                c cVar = this.f6019a.get(this.f6019a.keyAt(i2));
                if (cVar != null && !TextUtils.isEmpty(cVar.z()) && cVar.z().equals(str) && f.f(cVar.A0())) {
                    arrayList.add(cVar);
                }
            }
            return arrayList;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c d(int i2, long j2) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.a(j2, false);
            c2.a(-1);
            c2.c(false);
        }
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<c> c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f6019a) {
            if (this.f6019a.size() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.f6019a.size(); i2++) {
                c cVar = this.f6019a.get(this.f6019a.keyAt(i2));
                if (cVar != null && !TextUtils.isEmpty(cVar.z()) && cVar.z().equals(str) && f.e(cVar.A0())) {
                    arrayList.add(cVar);
                }
            }
            return arrayList;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean b(int i2) {
        synchronized (this.f6019a) {
            this.f6019a.remove(i2);
        }
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public synchronized void a(b bVar) {
        int l = bVar.l();
        List<b> list = this.f6020b.get(l);
        if (list == null) {
            list = new ArrayList<>();
            this.f6020b.put(l, list);
        }
        list.add(bVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b() {
        synchronized (this.f6019a) {
            this.f6019a.clear();
            this.f6020b.clear();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c c(int i2, long j2) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.a(j2, false);
            c2.a(-2);
        }
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c b(int i2, long j2) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.a(j2, false);
            c2.a(-3);
            c2.c(false);
            c2.d(false);
        }
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, int i3, long j2) {
        List<b> i4 = i(i2);
        if (i4 != null) {
            for (b bVar : i4) {
                if (bVar != null && bVar.t() == i3) {
                    bVar.b(j2);
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(c cVar) {
        a(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, int i3, int i4, long j2) {
        List<b> i5 = i(i2);
        if (i5 != null) {
            for (b bVar : i5) {
                if (!(bVar == null || bVar.t() != i4 || bVar.g())) {
                    if (bVar.h() != null) {
                        for (b bVar2 : bVar.h()) {
                            if (bVar2 != null && bVar2.t() == i3) {
                                bVar2.b(j2);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(int i2, List<b> list) {
        if (list != null) {
            e(i2);
            for (b bVar : list) {
                if (bVar != null) {
                    a(bVar);
                    if (bVar.g()) {
                        for (b bVar2 : bVar.h()) {
                            a(bVar2);
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c a(int i2, int i3) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.b(i3);
        }
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean a(c cVar) {
        boolean z = true;
        if (cVar == null) {
            return true;
        }
        synchronized (this.f6019a) {
            if (this.f6019a.get(cVar.q0()) == null) {
                z = false;
            }
            this.f6019a.put(cVar.q0(), cVar);
        }
        return z;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c a(int i2, long j2, String str, String str2) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.c(j2);
            c2.b(str);
            if (TextUtils.isEmpty(c2.r0()) && !TextUtils.isEmpty(str2)) {
                c2.c(str2);
            }
            c2.a(3);
        }
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public c a(int i2, long j2) {
        c c2 = c(i2);
        if (c2 != null) {
            c2.a(j2, false);
            if (!(c2.A0() == -3 || c2.A0() == -2 || f.f(c2.A0()) || c2.A0() == -4)) {
                c2.a(4);
            }
        }
        return c2;
    }
}
