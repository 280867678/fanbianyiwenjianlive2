package d.e.b.d;

import d.e.c.e;
import java.util.Comparator;

/* compiled from: DownloadComparator.java */
/* loaded from: classes.dex */
public class a implements Comparator<e> {

    /* renamed from: a  reason: collision with root package name */
    private static a f7795a = new a();

    /* renamed from: a */
    public int compare(e eVar, e eVar2) {
        int i2 = (eVar == null || eVar.c() == null) ? -1 : 0;
        int i3 = (eVar2 == null || eVar2.c() == null) ? 1 : 0;
        if (i2 != 0 || i3 != 0) {
            return i2 + i3;
        }
        int i4 = eVar.c().f3633c;
        int i5 = eVar2.c().f3633c;
        if (i4 > i5) {
            return 1;
        }
        return i4 == i5 ? 0 : -1;
    }

    public static a a() {
        return f7795a;
    }
}
