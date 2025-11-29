package h.a.b.k;

import h.a.b.a;
import h.a.b.f;
import h.a.b.k.h;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.DaoException;

/* compiled from: WhereCollector.java */
/* loaded from: classes2.dex */
public class g<T> {

    /* renamed from: a  reason: collision with root package name */
    public final a<T, ?> f14783a;

    /* renamed from: b  reason: collision with root package name */
    public final List<h> f14784b = new ArrayList();

    public g(a<T, ?> aVar, String str) {
        this.f14783a = aVar;
    }

    public void a(h hVar, h... hVarArr) {
        a(hVar);
        this.f14784b.add(hVar);
        for (h hVar2 : hVarArr) {
            a(hVar2);
            this.f14784b.add(hVar2);
        }
    }

    public void a(h hVar) {
        if (hVar instanceof h.b) {
            a(((h.b) hVar).f14788d);
        }
    }

    public void a(f fVar) {
        a<T, ?> aVar = this.f14783a;
        if (aVar != null) {
            f[] d2 = aVar.d();
            int length = d2.length;
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (fVar == d2[i2]) {
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (!z) {
                throw new DaoException("Property '" + fVar.f14721c + "' is not part of " + this.f14783a);
            }
        }
    }

    public void a(StringBuilder sb, String str, List<Object> list) {
        ListIterator<h> listIterator = this.f14784b.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            h next = listIterator.next();
            next.a(sb, str);
            next.a(list);
        }
    }

    public boolean a() {
        return this.f14784b.isEmpty();
    }
}
