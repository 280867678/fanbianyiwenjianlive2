package com.airbnb.lottie;

import android.support.v4.util.ArraySet;
import android.support.v4.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: PerformanceTracker.java */
/* loaded from: classes.dex */
public class j {
    private boolean a = false;
    private final Set<b> b = new ArraySet();
    private final Map<String, b3> c = new HashMap();

    /* compiled from: PerformanceTracker.java */
    /* loaded from: classes.dex */
    class a implements Comparator<Pair<String, Float>> {
        a(j jVar) {
        }

        /* renamed from: a */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float floatValue = pair.second.floatValue();
            float floatValue2 = pair2.second.floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            return floatValue > floatValue2 ? -1 : 0;
        }
    }

    /* compiled from: PerformanceTracker.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(float f);
    }

    public j() {
        new a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.a = z;
    }

    public void a(String str, float f) {
        if (this.a) {
            b3 b3Var = this.c.get(str);
            if (b3Var == null) {
                b3Var = new b3();
                this.c.put(str, b3Var);
            }
            b3Var.a(f);
            if (str.equals("__container")) {
                for (b bVar : this.b) {
                    bVar.a(f);
                }
            }
        }
    }
}
