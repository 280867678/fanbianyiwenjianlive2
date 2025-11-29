package d.k.a.d.a.i;

import android.util.SparseArray;
import com.ss.android.socialbase.downloader.d.a;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.i;

/* compiled from: DownloadListenerUtils.java */
/* loaded from: classes.dex */
public class c {
    public static void a(int i2, SparseArray<d0> sparseArray, boolean z, com.ss.android.socialbase.downloader.f.c cVar, a aVar) {
        if (z && sparseArray != null) {
            try {
                synchronized (sparseArray) {
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        d0 d0Var = sparseArray.get(sparseArray.keyAt(i3));
                        if (d0Var != null) {
                            switch (i2) {
                                case -7:
                                    if (!(d0Var instanceof i)) {
                                        break;
                                    } else {
                                        ((i) d0Var).i(cVar);
                                        continue;
                                    }
                                case -6:
                                    d0Var.d(cVar);
                                    continue;
                                case -5:
                                case -2:
                                    d0Var.g(cVar);
                                    continue;
                                case -4:
                                    d0Var.e(cVar);
                                    continue;
                                case -3:
                                    d0Var.h(cVar);
                                    continue;
                                case -1:
                                    d0Var.a(cVar, aVar);
                                    continue;
                                case 0:
                                case 3:
                                default:
                                    continue;
                                case 1:
                                    d0Var.a(cVar);
                                    continue;
                                case 2:
                                    d0Var.b(cVar);
                                    continue;
                                case 4:
                                    d0Var.c(cVar);
                                    continue;
                                case 5:
                                    d0Var.b(cVar, aVar);
                                    continue;
                                case 6:
                                    d0Var.f(cVar);
                                    continue;
                                case 7:
                                    d0Var.c(cVar, aVar);
                                    continue;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
