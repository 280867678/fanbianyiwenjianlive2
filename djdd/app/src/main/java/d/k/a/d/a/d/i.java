package d.k.a.d.a.d;

import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.e.a;

/* compiled from: AbsDownloadListener.java */
/* loaded from: classes.dex */
public abstract class i implements d0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9845a = "i";

    @Override // d.k.a.d.a.d.d0
    public void a(c cVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            a.b(str, " onPrepare -- " + cVar.r0());
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void b(c cVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            a.b(str, " onStart -- " + cVar.r0());
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void c(c cVar) {
        if (a.a() && cVar != null && cVar.s() != 0) {
            String str = f9845a;
            a.b(str, cVar.r0() + " onProgress -- %" + ((int) ((((float) cVar.q()) / ((float) cVar.s())) * 100.0f)));
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void d(c cVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            a.b(str, " onFirstSuccess -- " + cVar.r0());
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void e(c cVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            a.b(str, " onCanceled -- " + cVar.r0());
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void f(c cVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            a.b(str, " onFirstStart -- " + cVar.r0());
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void g(c cVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            a.b(str, " onPause -- " + cVar.r0());
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void h(c cVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            a.b(str, " onSuccessed -- " + cVar.r0());
        }
    }

    public void i(c cVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            a.b(str, " onIntercept -- " + cVar.r0());
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void a(c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            Object[] objArr = new Object[2];
            objArr[0] = cVar.r0();
            objArr[1] = aVar != null ? aVar.b() : "unkown";
            a.b(str, String.format("onFailed on %s because of : %s", objArr));
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void b(c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            Object[] objArr = new Object[2];
            objArr[0] = cVar.r0();
            objArr[1] = aVar != null ? aVar.b() : "unkown";
            a.b(str, String.format("onRetry on %s because of : %s", objArr));
        }
    }

    @Override // d.k.a.d.a.d.d0
    public void c(c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        if (a.a() && cVar != null) {
            String str = f9845a;
            Object[] objArr = new Object[2];
            objArr[0] = cVar.r0();
            objArr[1] = aVar != null ? aVar.b() : "unkown";
            a.b(str, String.format("onRetryDelay on %s because of : %s", objArr));
        }
    }
}
