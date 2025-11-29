package com;

import android.text.TextUtils;
import arm.sa;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ۢۖۖۖۢۢۢۢۢۖۖۖۢۖۖۢۖۖۖۢۖۖۖۖۢۢۢۢۖۢ */
/* renamed from: com.oH */
/* loaded from: classes6.dex */
public final class C8574oH implements AbstractC8544ne {

    /* renamed from: b */
    public final Map<String, List<sa>> f27655b;

    /* renamed from: c */
    public volatile Map<String, String> f27656c;

    public C8574oH(Map<String, List<sa>> map) {
        this.f27655b = Collections.unmodifiableMap(map);
    }

    @Override // com.AbstractC8544ne
    /* renamed from: a */
    public Map<String, String> mo42116a() {
        if (this.f27656c == null) {
            synchronized (this) {
                if (this.f27656c == null) {
                    this.f27656c = Collections.unmodifiableMap(m42115b());
                }
            }
        }
        return this.f27656c;
    }

    /* renamed from: b */
    public final Map<String, String> m42115b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<sa>> entry : this.f27655b.entrySet()) {
            List<sa> value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = value.size();
            for (int i = 0; i < size; i++) {
                String a = value.get(i).mo42117a();
                if (!TextUtils.isEmpty(a)) {
                    sb.append(a);
                    if (i != value.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                hashMap.put(entry.getKey(), sb2);
            }
        }
        return hashMap;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C8574oH) {
            return this.f27655b.equals(((C8574oH) obj).f27655b);
        }
        return false;
    }

    public int hashCode() {
        return this.f27655b.hashCode();
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("LazyHeaders{headers=");
        a.append(this.f27655b);
        a.append('}');
        return a.toString();
    }
}
