package com.ss.android.downloadlib;

import a.b.a.h0;
import android.content.Context;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.a.a.c.a.a;
import d.k.a.a.a.c.d;
import d.k.a.a.a.c.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: DownloadDispatcherImpl.java */
/* loaded from: classes.dex */
public class i implements h {

    /* renamed from: e  reason: collision with root package name */
    private static volatile i f5745e;

    /* renamed from: a  reason: collision with root package name */
    private final List<b.o> f5746a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b.o> f5747b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f5748c = new CopyOnWriteArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private long f5749d;

    private i() {
    }

    public static i a() {
        if (f5745e == null) {
            synchronized (i.class) {
                if (f5745e == null) {
                    f5745e = new i();
                }
            }
        }
        return f5745e;
    }

    private void b(Context context, int i2, e eVar, d dVar) {
        if (this.f5746a.isEmpty()) {
            c(context, i2, eVar, dVar);
            return;
        }
        b.o oVar = this.f5746a.get(0);
        this.f5746a.remove(0);
        oVar.b(context).a(i2, eVar).a(dVar).a();
        this.f5747b.put(dVar.a(), oVar);
    }

    private void c(Context context, int i2, e eVar, d dVar) {
        if (dVar != null) {
            b.m mVar = new b.m();
            mVar.b(context).a(i2, eVar).a(dVar).a();
            this.f5747b.put(dVar.a(), mVar);
        }
    }

    /* renamed from: ًٌٌٍٍَُُُُِِْْٜٜٜٟٖٜٟٕٖٖٓ٘ٓٛٞٞٙٚٛٝٞ٘ٓ٘ٞٚ  reason: not valid java name and contains not printable characters */
    private static String m4868(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56850));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63802));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47982));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍََُُِّْْْٜٖٕٜٟٟٜٕٖٟٟٕٟٜٜٝٚٝٔٚٓٙٞٛٚٙٞ  reason: not valid java name and contains not printable characters */
    private static int m4869(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-601979677);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private void c() {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (b.o oVar : this.f5746a) {
            if (!oVar.b() && currentTimeMillis - oVar.d() > 600000) {
                arrayList.add(oVar);
            }
        }
        if (!arrayList.isEmpty()) {
            this.f5746a.removeAll(arrayList);
        }
    }

    @Override // com.ss.android.downloadlib.h
    public void a(Context context, int i2, e eVar, d dVar) {
        if (dVar != null && !TextUtils.isEmpty(dVar.a())) {
            b.o oVar = this.f5747b.get(dVar.a());
            if (oVar != null) {
                oVar.b(context).a(i2, eVar).a(dVar).a();
            } else if (!this.f5746a.isEmpty()) {
                b(context, i2, eVar, dVar);
            } else {
                c(context, i2, eVar, dVar);
            }
        }
    }

    public void b(String str) {
        b.o oVar = this.f5747b.get(str);
        if (oVar != null) {
            oVar.a();
        }
    }

    private void b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f5749d >= 120000) {
            this.f5749d = currentTimeMillis;
            if (!this.f5746a.isEmpty()) {
                c();
            }
        }
    }

    public b.m a(String str) {
        b.o oVar;
        Map<String, b.o> map = this.f5747b;
        if (map == null || map.size() == 0 || (oVar = this.f5747b.get(str)) == null || !(oVar instanceof b.m)) {
            return null;
        }
        return (b.m) oVar;
    }

    public void b(c cVar, String str) {
        Iterator<a> it = this.f5748c.iterator();
        while (it.hasNext()) {
            it.next().a(cVar, str);
        }
    }

    @Override // com.ss.android.downloadlib.h
    public void a(String str, int i2) {
        b.o oVar = this.f5747b.get(str);
        if (oVar != null) {
            if (oVar.a(i2)) {
                this.f5746a.add(oVar);
                this.f5747b.remove(str);
            }
            b();
        }
    }

    @Override // com.ss.android.downloadlib.h
    public void a(String str, boolean z) {
        b.o oVar = this.f5747b.get(str);
        if (oVar != null) {
            oVar.a(z);
        }
    }

    @Override // com.ss.android.downloadlib.h
    public void a(String str, long j2, int i2) {
        a(str, j2, i2, (d.k.a.a.a.c.c) null);
    }

    public void a(String str, long j2, int i2, d.k.a.a.a.c.c cVar) {
        a(str, j2, i2, cVar, null);
    }

    @Override // com.ss.android.downloadlib.h
    public void a(String str, long j2, int i2, d.k.a.a.a.c.c cVar, d.k.a.a.a.c.b bVar) {
        b.o oVar = this.f5747b.get(str);
        if (oVar != null) {
            oVar.a(cVar).a(bVar).a(j2, i2);
        }
    }

    @Override // com.ss.android.downloadlib.h
    public void a(a aVar) {
        this.f5748c.add(aVar);
    }

    public void a(d dVar, @h0 d.k.a.a.a.c.b bVar, @h0 d.k.a.a.a.c.c cVar) {
        Iterator<a> it = this.f5748c.iterator();
        while (it.hasNext()) {
            it.next().a(dVar, bVar, cVar);
        }
    }

    public void a(c cVar, com.ss.android.socialbase.downloader.d.a aVar, String str) {
        Iterator<a> it = this.f5748c.iterator();
        while (it.hasNext()) {
            it.next().a(cVar, aVar, str);
        }
    }

    public void a(c cVar, String str) {
        Iterator<a> it = this.f5748c.iterator();
        while (it.hasNext()) {
            it.next().b(cVar, str);
        }
    }

    public void a(c cVar) {
        Iterator<a> it = this.f5748c.iterator();
        while (it.hasNext()) {
            it.next().a(cVar);
        }
    }
}
