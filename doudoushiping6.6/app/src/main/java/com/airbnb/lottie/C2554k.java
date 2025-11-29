package com.airbnb.lottie;

import android.support.p019v4.util.ArraySet;
import android.support.p019v4.util.Pair;
import android.util.Log;
import com.airbnb.lottie.p053d.C2518d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.airbnb.lottie.k */
/* loaded from: classes2.dex */
public class C2554k {

    /* renamed from: a */
    private boolean f4916a = false;

    /* renamed from: b */
    private final Set<AbstractC2556a> f4917b = new ArraySet();

    /* renamed from: c */
    private final Map<String, C2518d> f4918c = new HashMap();

    /* renamed from: d */
    private final Comparator<Pair<String, Float>> f4919d = new Comparator<Pair<String, Float>>() { // from class: com.airbnb.lottie.k.1
        /* renamed from: a */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float floatValue = pair.second.floatValue();
            float floatValue2 = pair2.second.floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            return floatValue > floatValue2 ? -1 : 0;
        }
    };

    /* renamed from: com.airbnb.lottie.k$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2556a {
        /* renamed from: a */
        void m67381a(float f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m67386a(boolean z) {
        this.f4916a = z;
    }

    /* renamed from: a */
    public void m67387a(String str, float f) {
        if (this.f4916a) {
            C2518d dVar = this.f4918c.get(str);
            if (dVar == null) {
                dVar = new C2518d();
                this.f4918c.put(str, dVar);
            }
            dVar.m67546a(f);
            if (str.equals("__container")) {
                for (AbstractC2556a aVar : this.f4917b) {
                    aVar.m67381a(f);
                }
            }
        }
    }

    /* renamed from: a */
    public void m67388a(AbstractC2556a aVar) {
        this.f4917b.add(aVar);
    }

    /* renamed from: b */
    public void m67384b(AbstractC2556a aVar) {
        this.f4917b.add(aVar);
    }

    /* renamed from: a */
    public void m67389a() {
        this.f4918c.clear();
    }

    /* renamed from: b */
    public void m67385b() {
        if (this.f4916a) {
            List<Pair<String, Float>> c = m67383c();
            Log.d(C2522e.f4797a, "Render times:");
            for (int i = 0; i < c.size(); i++) {
                Pair<String, Float> pair = c.get(i);
                Log.d(C2522e.f4797a, String.format("\t\t%30s:%.2f", pair.first, pair.second));
            }
        }
    }

    /* renamed from: c */
    public List<Pair<String, Float>> m67383c() {
        if (!this.f4916a) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.f4918c.size());
        for (Map.Entry<String, C2518d> entry : this.f4918c.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), Float.valueOf(entry.getValue().m67547a())));
        }
        Collections.sort(arrayList, this.f4919d);
        return arrayList;
    }
}
