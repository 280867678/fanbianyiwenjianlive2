package a.h.d;

import a.e.f;
import a.e.h;
import a.h.c.b.b;
import a.h.c.b.e;
import a.h.c.b.g;
import a.h.g.a;
import a.h.g.c;
import a.h.g.e;
import a.h.g.f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;

@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static final j f797a;

    /* renamed from: b  reason: collision with root package name */
    public static final f<String, Typeface> f798b;

    static {
        j jVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            jVar = new i();
        } else if (i >= 28) {
            jVar = new h();
        } else if (i >= 26) {
            jVar = new g();
        } else {
            if (i >= 24) {
                Method method = f.f806d;
                if (method == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                }
                if (method != null) {
                    jVar = new f();
                }
            }
            jVar = i >= 21 ? new e() : new j();
        }
        f797a = jVar;
        f798b = new f<>(16);
    }

    public static Typeface a(Context context, b bVar, Resources resources, int i, int i2, g.a aVar, Handler handler, boolean z) {
        Typeface typeface;
        if (bVar instanceof e) {
            e eVar = (e) bVar;
            boolean z2 = true;
            if (!z ? aVar != null : eVar.f783c != 0) {
                z2 = false;
            }
            int i3 = z ? eVar.f782b : -1;
            a aVar2 = eVar.f781a;
            f<String, Typeface> fVar = a.h.g.e.f832a;
            String str = aVar2.f824e + "-" + i2;
            typeface = a.h.g.e.f832a.a(str);
            if (typeface != null) {
                if (aVar != null) {
                    aVar.d(typeface);
                }
            } else if (!z2 || i3 != -1) {
                a.h.g.b bVar2 = new a.h.g.b(context, aVar2, i2, str);
                typeface = null;
                if (z2) {
                    try {
                        typeface = ((e.d) a.h.g.e.f833b.b(bVar2, i3)).f844a;
                    } catch (InterruptedException unused) {
                    }
                } else {
                    c cVar = aVar == null ? null : new c(aVar, handler);
                    synchronized (a.h.g.e.f834c) {
                        h<String, ArrayList<f.c<e.d>>> hVar = a.h.g.e.f835d;
                        ArrayList<f.c<e.d>> orDefault = hVar.getOrDefault(str, null);
                        if (orDefault == null) {
                            if (cVar != null) {
                                ArrayList<f.c<e.d>> arrayList = new ArrayList<>();
                                arrayList.add(cVar);
                                hVar.put(str, arrayList);
                            }
                            a.h.g.f fVar2 = a.h.g.e.f833b;
                            a.h.g.d dVar = new a.h.g.d(str);
                            fVar2.getClass();
                            fVar2.a(new a.h.g.g(fVar2, bVar2, new Handler(), dVar));
                        } else if (cVar != null) {
                            orDefault.add(cVar);
                        }
                    }
                }
            } else {
                e.d b2 = a.h.g.e.b(context, aVar2, i2);
                if (aVar != null) {
                    int i4 = b2.f845b;
                    if (i4 == 0) {
                        aVar.b(b2.f844a, handler);
                    } else {
                        aVar.a(i4, handler);
                    }
                }
                typeface = b2.f844a;
            }
        } else {
            typeface = f797a.a(context, (a.h.c.b.c) bVar, resources, i2);
            if (aVar != null) {
                if (typeface != null) {
                    aVar.b(typeface, handler);
                } else {
                    aVar.a(-3, handler);
                }
            }
        }
        if (typeface != null) {
            f798b.b(c(resources, i, i2), typeface);
        }
        return typeface;
    }

    public static Typeface b(Context context, Resources resources, int i, String str, int i2) {
        Typeface d2 = f797a.d(context, resources, i, str, i2);
        if (d2 != null) {
            f798b.b(c(resources, i, i2), d2);
        }
        return d2;
    }

    public static String c(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }
}
