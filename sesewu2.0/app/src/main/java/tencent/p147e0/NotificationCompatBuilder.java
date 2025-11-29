package tencent.p147e0;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p643u.C5537c;

/* renamed from: tencent.e0.h */
/* loaded from: classes.dex */
public class NotificationCompatBuilder {
    /* renamed from: a */
    public static List<String> m8978a(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        C5537c cVar = new C5537c(list2.size() + list.size());
        cVar.addAll(list);
        cVar.addAll(list2);
        return new ArrayList(cVar);
    }

    /* renamed from: b */
    public static List<String> m8977b(List<Person> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (Person kVar : list) {
            Objects.requireNonNull(kVar);
            arrayList.add("");
        }
        return arrayList;
    }
}
