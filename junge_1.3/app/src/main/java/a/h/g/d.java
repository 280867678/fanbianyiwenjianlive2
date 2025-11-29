package a.h.g;

import a.e.h;
import a.h.g.e;
import a.h.g.f;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d implements f.c<e.d> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f831a;

    public d(String str) {
        this.f831a = str;
    }

    /* renamed from: b */
    public void a(e.d dVar) {
        synchronized (e.f834c) {
            h<String, ArrayList<f.c<e.d>>> hVar = e.f835d;
            ArrayList<f.c<e.d>> arrayList = hVar.get(this.f831a);
            if (arrayList != null) {
                hVar.remove(this.f831a);
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).a(dVar);
                }
            }
        }
    }
}
