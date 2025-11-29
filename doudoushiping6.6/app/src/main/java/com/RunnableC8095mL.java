package com;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ۖۖۖۢۢۢۢۢۢۢۢۢۖۖۖۖۢۢۖۖۖۢۖۢۖۖۢۖۖۢ */
/* renamed from: com.mL */
/* loaded from: classes6.dex */
public class RunnableC8095mL implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f26331a;

    /* renamed from: b */
    public final /* synthetic */ Map f26332b;

    public RunnableC8095mL(AbstractC7981kD kDVar, ArrayList arrayList, Map map) {
        this.f26331a = arrayList;
        this.f26332b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int size = this.f26331a.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f26331a.get(i);
            String e = C7558hJ.m44576e(view);
            if (e != null) {
                Iterator it2 = this.f26332b.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (e.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                C7558hJ.m44584a(view, str);
            }
        }
    }
}
