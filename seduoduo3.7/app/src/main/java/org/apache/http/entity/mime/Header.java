package org.apache.http.entity.mime;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public class Header implements Iterable<MinimalField> {

    /* renamed from: a */
    public final List<MinimalField> f42983a = new LinkedList();

    /* renamed from: b */
    public final Map<String, List<MinimalField>> f42984b = new HashMap();

    /* renamed from: a */
    public MinimalField m1716a(String str) {
        if (str == null) {
            return null;
        }
        List<MinimalField> list = this.f42984b.get(str.toLowerCase(Locale.ROOT));
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // java.lang.Iterable
    public Iterator<MinimalField> iterator() {
        return Collections.unmodifiableList(this.f42983a).iterator();
    }

    public String toString() {
        return this.f42983a.toString();
    }
}
