package com.kwad.sdk.core.report;

import com.kwad.sdk.core.report.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class l<T extends c> implements j<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, T> f3389a = new LinkedHashMap();

    private synchronized void a(T t) {
        this.f3389a.put(t.f3375a, t);
    }

    @Override // com.kwad.sdk.core.report.j
    public final synchronized long a() {
        int size;
        size = this.f3389a.size();
        com.kwad.sdk.core.d.b.a("MemReportCache", "size() = " + size);
        return size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwad.sdk.core.report.j
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        a((l<T>) ((c) obj));
    }

    @Override // com.kwad.sdk.core.report.j
    public final synchronized void a(List<T> list) {
        for (T t : list) {
            this.f3389a.remove(t.f3375a);
        }
    }

    @Override // com.kwad.sdk.core.report.j
    public final synchronized List<T> b() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f3389a.size());
        for (Map.Entry<String, T> entry : this.f3389a.entrySet()) {
            arrayList.add(entry.getValue());
        }
        return arrayList;
    }
}
