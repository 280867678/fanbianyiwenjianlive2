package a.l.a;

import a.e.a;
import a.l.a.x;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c0 f1103b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f1104c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1105d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ x.a f1106e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1107f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ View f1108g;
    public final /* synthetic */ Fragment h;
    public final /* synthetic */ Fragment i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ ArrayList k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Rect m;

    public w(c0 c0Var, a aVar, Object obj, x.a aVar2, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f1103b = c0Var;
        this.f1104c = aVar;
        this.f1105d = obj;
        this.f1106e = aVar2;
        this.f1107f = arrayList;
        this.f1108g = view;
        this.h = fragment;
        this.i = fragment2;
        this.j = z;
        this.k = arrayList2;
        this.l = obj2;
        this.m = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        a<String, View> e2 = x.e(this.f1103b, this.f1104c, this.f1105d, this.f1106e);
        if (e2 != null) {
            this.f1107f.addAll(e2.values());
            this.f1107f.add(this.f1108g);
        }
        x.c(this.h, this.i, this.j, e2, false);
        Object obj = this.f1105d;
        if (obj != null) {
            this.f1103b.t(obj, this.k, this.f1107f);
            View k = x.k(e2, this.f1106e, this.l, this.j);
            if (k != null) {
                this.f1103b.j(k, this.m);
            }
        }
    }
}
