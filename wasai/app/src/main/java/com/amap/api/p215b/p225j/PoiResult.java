package com.amap.api.p215b.p225j;

import com.amap.api.p215b.p219d.PoiItem;
import com.amap.api.p215b.p219d.SuggestionCity;
import com.amap.api.p215b.p225j.PoiSearch;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.j.d */
/* loaded from: classes.dex */
public final class PoiResult {

    /* renamed from: a */
    private int f11558a;

    /* renamed from: b */
    private ArrayList<PoiItem> f11559b;

    /* renamed from: c */
    private PoiSearch.C2399b f11560c;

    /* renamed from: d */
    private PoiSearch.C2400c f11561d;

    /* renamed from: e */
    private List<String> f11562e;

    /* renamed from: f */
    private List<SuggestionCity> f11563f;

    /* renamed from: g */
    private int f11564g;

    /* renamed from: a */
    public static PoiResult m12948a(PoiSearch.C2399b bVar, PoiSearch.C2400c cVar, List<String> list, List<SuggestionCity> list2, int i, int i2, ArrayList<PoiItem> arrayList) {
        return new PoiResult(bVar, cVar, list, list2, i, i2, arrayList);
    }

    private PoiResult(PoiSearch.C2399b bVar, PoiSearch.C2400c cVar, List<String> list, List<SuggestionCity> list2, int i, int i2, ArrayList<PoiItem> arrayList) {
        this.f11559b = new ArrayList<>();
        this.f11560c = bVar;
        this.f11561d = cVar;
        this.f11562e = list;
        this.f11563f = list2;
        this.f11564g = i;
        this.f11558a = m12949a(i2);
        this.f11559b = arrayList;
    }

    /* renamed from: a */
    public PoiSearch.C2399b m12950a() {
        return this.f11560c;
    }

    /* renamed from: b */
    public ArrayList<PoiItem> m12947b() {
        return this.f11559b;
    }

    /* renamed from: a */
    private int m12949a(int i) {
        int i2 = this.f11564g;
        return ((i + i2) - 1) / i2;
    }
}
