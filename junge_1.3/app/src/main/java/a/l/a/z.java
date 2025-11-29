package a.l.a;

import a.h.j.m;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class z implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1129b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1130c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1131d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1132e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1133f;

    public z(c0 c0Var, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f1129b = i;
        this.f1130c = arrayList;
        this.f1131d = arrayList2;
        this.f1132e = arrayList3;
        this.f1133f = arrayList4;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i = 0; i < this.f1129b; i++) {
            m.B((View) this.f1130c.get(i), (String) this.f1131d.get(i));
            m.B((View) this.f1132e.get(i), (String) this.f1133f.get(i));
        }
    }
}
