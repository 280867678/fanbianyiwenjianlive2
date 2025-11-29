package com.amap.api.p213a.p214a;

import com.autonavi.p231ae.gmap.style.StyleItem;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.amap.api.a.a.dk */
/* loaded from: classes.dex */
public class StyleParserResult {

    /* renamed from: a */
    private Map<Integer, StyleItem> f9307a = new ConcurrentHashMap();

    /* renamed from: b */
    private Object f9308b = null;

    /* renamed from: c */
    private StyleItem[] f9309c;

    /* renamed from: a */
    public Map<Integer, StyleItem> m15601a() {
        return this.f9307a;
    }

    /* renamed from: b */
    public StyleItem[] m15600b() {
        Map<Integer, StyleItem> map = this.f9307a;
        if (map == null || map.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StyleItem styleItem : this.f9307a.values()) {
            if (styleItem.isValid()) {
                arrayList.add(styleItem);
            }
        }
        int size = arrayList.size();
        if (size <= 0) {
            return null;
        }
        this.f9309c = (StyleItem[]) arrayList.toArray(new StyleItem[size]);
        return this.f9309c;
    }

    /* renamed from: c */
    public StyleItem[] m15599c() {
        return this.f9309c;
    }

    /* renamed from: d */
    public Object m15598d() {
        return this.f9308b;
    }
}
