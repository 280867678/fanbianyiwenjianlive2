package g.a.a.k;

import g.a.a.d;
import java.util.List;

/* loaded from: classes.dex */
public class e<T> extends c<T> {

    /* renamed from: f  reason: collision with root package name */
    public final b<T> f3538f;

    /* loaded from: classes.dex */
    public static final class b<T2> extends g.a.a.k.b<T2, e<T2>> {

        /* renamed from: e  reason: collision with root package name */
        public final int f3539e;

        /* renamed from: f  reason: collision with root package name */
        public final int f3540f;

        public b(g.a.a.a<T2, ?> aVar, String str, String[] strArr, int i, int i2) {
            super(aVar, str, strArr);
            this.f3539e = i;
            this.f3540f = i2;
        }
    }

    public e(b bVar, g.a.a.a aVar, String str, String[] strArr, int i, int i2, a aVar2) {
        super(aVar, str, strArr, i, i2);
        this.f3538f = bVar;
    }

    public static <T2> e<T2> a(g.a.a.a<T2, ?> aVar, String str, Object[] objArr, int i, int i2) {
        int length = objArr.length;
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = objArr[i3];
            if (obj != null) {
                strArr[i3] = obj.toString();
            } else {
                strArr[i3] = null;
            }
        }
        return new b(aVar, str, strArr, i, i2).a();
    }

    public List<T> b() {
        if (Thread.currentThread() == this.f3533e) {
            return this.f3530b.f3484a.loadAllAndCloseCursor(this.f3529a.getDatabase().f(this.f3531c, this.f3532d));
        }
        throw new d("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
    }
}
