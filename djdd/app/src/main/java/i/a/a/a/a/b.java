package i.a.a.a.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: Header.java */
/* loaded from: classes.dex */
public class b implements Iterable<f> {

    /* renamed from: a  reason: collision with root package name */
    private final List<f> f12559a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, List<f>> f12560b = new HashMap();

    public void a(f fVar) {
        if (fVar != null) {
            String lowerCase = fVar.b().toLowerCase(Locale.US);
            List<f> list = this.f12560b.get(lowerCase);
            if (list == null) {
                list = new LinkedList<>();
                this.f12560b.put(lowerCase, list);
            }
            list.add(fVar);
            this.f12559a.add(fVar);
        }
    }

    public List<f> b(String str) {
        if (str == null) {
            return null;
        }
        List<f> list = this.f12560b.get(str.toLowerCase(Locale.US));
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        return new ArrayList(list);
    }

    public int c(String str) {
        if (str == null) {
            return 0;
        }
        List<f> remove = this.f12560b.remove(str.toLowerCase(Locale.US));
        if (remove == null || remove.isEmpty()) {
            return 0;
        }
        this.f12559a.removeAll(remove);
        return remove.size();
    }

    @Override // java.lang.Iterable
    public Iterator<f> iterator() {
        return Collections.unmodifiableList(this.f12559a).iterator();
    }

    public String toString() {
        return this.f12559a.toString();
    }

    public void b(f fVar) {
        if (fVar != null) {
            List<f> list = this.f12560b.get(fVar.b().toLowerCase(Locale.US));
            if (list == null || list.isEmpty()) {
                a(fVar);
                return;
            }
            list.clear();
            list.add(fVar);
            Iterator<f> it = this.f12559a.iterator();
            int i2 = -1;
            int i3 = 0;
            while (it.hasNext()) {
                if (it.next().b().equalsIgnoreCase(fVar.b())) {
                    it.remove();
                    if (i2 == -1) {
                        i2 = i3;
                    }
                }
                i3++;
            }
            this.f12559a.add(i2, fVar);
        }
    }

    public List<f> a() {
        return new ArrayList(this.f12559a);
    }

    public f a(String str) {
        if (str == null) {
            return null;
        }
        List<f> list = this.f12560b.get(str.toLowerCase(Locale.US));
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
