package cn.jiguang.p084aq;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* renamed from: cn.jiguang.aq.g */
/* loaded from: classes.dex */
public class C0966g<E> {

    /* renamed from: a */
    private Comparator<E> f5362a;

    /* renamed from: b */
    private int f5363b;

    public C0966g(Comparator<E> comparator) {
        m20693a(comparator);
    }

    /* renamed from: a */
    private boolean m20692a(List<E> list, int i, int i2, E e) {
        while (i <= i2) {
            int i3 = (i + i2) >> 1;
            int compare = this.f5362a.compare(list.get(i3), e);
            if (compare == 0) {
                this.f5363b = i3;
                return true;
            } else if (compare < 0) {
                i = i3 + 1;
            } else {
                i2 = i3 - 1;
            }
        }
        this.f5363b = i;
        return false;
    }

    /* renamed from: a */
    public List<E> m20691a(List<E> list, List<E> list2) {
        if (this.f5362a == null || list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return null;
        }
        int size = list.size();
        int size2 = list2.size();
        int i = size - 1;
        int i2 = size2 - 1;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size && i4 < size2) {
            E e = list.get(i3);
            E e2 = list2.get(i4);
            int compare = this.f5362a.compare(e, e2);
            if (compare == 0) {
                arrayList.add(e);
            } else if (compare >= 0) {
                if (m20692a(list2, i4 + 1, i2, e)) {
                    arrayList.add(e);
                    i4 = this.f5363b + 1;
                } else {
                    i4 = this.f5363b;
                }
                i3++;
            } else if (m20692a(list, i3 + 1, i, e2)) {
                arrayList.add(e2);
                i3 = this.f5363b;
            } else {
                i3 = this.f5363b;
                i4++;
            }
            i3++;
            i4++;
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m20693a(Comparator<E> comparator) {
        this.f5362a = comparator;
    }
}
