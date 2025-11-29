package tencent.p465o7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.h8 */
/* loaded from: classes.dex */
public final class C3780h8 extends AbstractC3810j8 {

    /* renamed from: c */
    public static final Class f15690c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    @Override // tencent.p465o7.AbstractC3810j8
    /* renamed from: a */
    public final void mo6101a(Object obj, long j) {
        Object obj2;
        List list = (List) C3737ea.m6259j(obj, j);
        if (list instanceof AbstractC3765g8) {
            obj2 = ((AbstractC3765g8) list).mo5451a();
        } else if (!f15690c.isAssignableFrom(list.getClass())) {
            if (!(list instanceof AbstractC3706c9) || !(list instanceof AbstractC4047z7)) {
                obj2 = Collections.unmodifiableList(list);
            } else {
                AbstractC4047z7 z7Var = (AbstractC4047z7) list;
                if (z7Var.mo5461e()) {
                    z7Var.mo5462d();
                    return;
                }
                return;
            }
        } else {
            return;
        }
        C3737ea.f15636d.m6282p(obj, j, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p465o7.AbstractC3810j8
    /* renamed from: b */
    public final void mo6100b(Object obj, Object obj2, long j) {
        C3750f8 f8Var;
        List list = (List) C3737ea.m6259j(obj2, j);
        int size = list.size();
        List list2 = (List) C3737ea.m6259j(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof AbstractC3765g8) {
                list2 = new C3750f8(size);
            } else if (!(list2 instanceof AbstractC3706c9) || !(list2 instanceof AbstractC4047z7)) {
                list2 = new ArrayList(size);
            } else {
                list2 = ((AbstractC4047z7) list2).mo5463c(size);
            }
            C3737ea.f15636d.m6282p(obj, j, list2);
        } else {
            if (f15690c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                C3737ea.f15636d.m6282p(obj, j, arrayList);
                f8Var = arrayList;
            } else if (list2 instanceof C4049z9) {
                C3750f8 f8Var2 = new C3750f8(list2.size() + size);
                f8Var2.addAll(f8Var2.size(), (C4049z9) list2);
                C3737ea.f15636d.m6282p(obj, j, f8Var2);
                f8Var = f8Var2;
            } else if ((list2 instanceof AbstractC3706c9) && (list2 instanceof AbstractC4047z7)) {
                AbstractC4047z7 z7Var = (AbstractC4047z7) list2;
                if (!z7Var.mo5461e()) {
                    list2 = z7Var.mo5463c(list2.size() + size);
                    C3737ea.f15636d.m6282p(obj, j, list2);
                }
            }
            list2 = f8Var;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        C3737ea.f15636d.m6282p(obj, j, list);
    }
}
