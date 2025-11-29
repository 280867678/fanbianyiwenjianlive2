package g.a.a.k;

import g.a.a.a;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public class g<T> {

    /* renamed from: a  reason: collision with root package name */
    public final List<h> f3545a = new ArrayList();

    public g(a<T, ?> aVar, String str) {
    }

    public void a(StringBuilder sb, String str, List<Object> list) {
        ListIterator<h> listIterator = this.f3545a.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            h next = listIterator.next();
            next.a(sb, str);
            next.b(list);
        }
    }
}
