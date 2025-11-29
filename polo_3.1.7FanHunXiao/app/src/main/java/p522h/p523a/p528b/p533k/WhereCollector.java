package p522h.p523a.p528b.p533k;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.DaoException;
import p522h.p523a.p528b.AbstractDao;
import p522h.p523a.p528b.Property;
import p522h.p523a.p528b.p533k.WhereCondition;

/* renamed from: h.a.b.k.g */
/* loaded from: classes2.dex */
public class WhereCollector<T> {

    /* renamed from: a */
    public final AbstractDao<T, ?> f21083a;

    /* renamed from: b */
    public final List<WhereCondition> f21084b = new ArrayList();

    public WhereCollector(AbstractDao<T, ?> aVar, String str) {
        this.f21083a = aVar;
    }

    /* renamed from: a */
    public void m163a(WhereCondition hVar, WhereCondition... hVarArr) {
        m164a(hVar);
        this.f21084b.add(hVar);
        for (WhereCondition hVar2 : hVarArr) {
            m164a(hVar2);
            this.f21084b.add(hVar2);
        }
    }

    /* renamed from: a */
    public void m164a(WhereCondition hVar) {
        if (hVar instanceof WhereCondition.C6272b) {
            m165a(((WhereCondition.C6272b) hVar).f21088d);
        }
    }

    /* renamed from: a */
    public void m165a(Property fVar) {
        AbstractDao<T, ?> aVar = this.f21083a;
        if (aVar != null) {
            Property[] d = aVar.m249d();
            int length = d.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (fVar == d[i]) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                throw new DaoException("Property '" + fVar.f21017c + "' is not part of " + this.f21083a);
            }
        }
    }

    /* renamed from: a */
    public void m162a(StringBuilder sb, String str, List<Object> list) {
        ListIterator<WhereCondition> listIterator = this.f21084b.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            WhereCondition next = listIterator.next();
            next.mo159a(sb, str);
            next.mo161a(list);
        }
    }

    /* renamed from: a */
    public boolean m166a() {
        return this.f21084b.isEmpty();
    }
}
