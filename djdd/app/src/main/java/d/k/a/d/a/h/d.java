package d.k.a.d.a.h;

import android.util.SparseArray;
import com.duoduo.util.g;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.d.e0;
import d.k.a.d.a.f.a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: DownloadThreadPool.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private int f9915b = 0;

    /* renamed from: a  reason: collision with root package name */
    private volatile SparseArray<c> f9914a = new SparseArray<>();

    private void b() {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.f9914a.size(); i2++) {
                int keyAt = this.f9914a.keyAt(i2);
                if (!this.f9914a.get(keyAt).d()) {
                    arrayList.add(Integer.valueOf(keyAt));
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                Integer num = (Integer) arrayList.get(i3);
                if (num != null) {
                    this.f9914a.remove(num.intValue());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void a(c cVar) {
        int i2;
        cVar.f();
        synchronized (d.class) {
            i2 = 0;
            if (this.f9915b >= 500) {
                b();
                this.f9915b = 0;
            } else {
                this.f9915b++;
            }
            this.f9914a.put(cVar.e(), cVar);
        }
        com.ss.android.socialbase.downloader.f.d c2 = cVar.c();
        try {
            ExecutorService k2 = b.k();
            if (k2 != null) {
                k2.execute(cVar);
            } else {
                a.a(c2.e(), c2.a(), new com.ss.android.socialbase.downloader.d.a((int) g.REPORT_ABUSE_ID, "execute failed cpu thread executor service is null"), c2.a() != null ? c2.a().A0() : 0);
            }
        } catch (Exception e2) {
            if (c2 != null) {
                e0 e3 = c2.e();
                c a2 = c2.a();
                com.ss.android.socialbase.downloader.d.a aVar = new com.ss.android.socialbase.downloader.d.a((int) g.REPORT_ABUSE_ID, d.k.a.d.a.i.d.b(e2, "DownloadThreadPoolExecute"));
                if (c2.a() != null) {
                    i2 = c2.a().A0();
                }
                a.a(e3, a2, aVar, i2);
            }
            e2.printStackTrace();
        } catch (OutOfMemoryError e4) {
            if (c2 != null) {
                e0 e5 = c2.e();
                c a3 = c2.a();
                com.ss.android.socialbase.downloader.d.a aVar2 = new com.ss.android.socialbase.downloader.d.a((int) g.REPORT_ABUSE_ID, "execute OOM");
                if (c2.a() != null) {
                    i2 = c2.a().A0();
                }
                a.a(e5, a3, aVar2, i2);
            }
            e4.printStackTrace();
        }
    }

    public void c(int i2) {
        synchronized (d.class) {
            b();
            c cVar = this.f9914a.get(i2);
            if (cVar != null) {
                cVar.b();
                b(cVar);
                this.f9914a.remove(i2);
            }
        }
    }

    public void d(int i2) {
        synchronized (d.class) {
            b();
            c cVar = this.f9914a.get(i2);
            if (cVar != null) {
                cVar.a();
                b(cVar);
                this.f9914a.remove(i2);
            }
        }
    }

    public boolean b(int i2) {
        synchronized (d.class) {
            boolean z = false;
            if (this.f9914a != null && this.f9914a.size() > 0) {
                c cVar = this.f9914a.get(i2);
                if (cVar != null && cVar.d()) {
                    z = true;
                }
                return z;
            }
            return false;
        }
    }

    public void a(int i2) {
        synchronized (d.class) {
            try {
                this.f9914a.remove(i2);
            }
        }
    }

    private void b(c cVar) {
        try {
            ExecutorService k2 = b.k();
            if (k2 != null && (k2 instanceof ThreadPoolExecutor)) {
                ((ThreadPoolExecutor) k2).remove(cVar);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public List<Integer> a() {
        ArrayList arrayList;
        synchronized (d.class) {
            b();
            arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.f9914a.size(); i2++) {
                c cVar = this.f9914a.get(this.f9914a.keyAt(i2));
                if (cVar != null) {
                    arrayList.add(Integer.valueOf(cVar.e()));
                }
            }
        }
        return arrayList;
    }
}
