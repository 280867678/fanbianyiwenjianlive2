package a.l.a;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1091b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c0 f1092c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View f1093d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Fragment f1094e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1095f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1096g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ Object i;

    public u(Object obj, c0 c0Var, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f1091b = obj;
        this.f1092c = c0Var;
        this.f1093d = view;
        this.f1094e = fragment;
        this.f1095f = arrayList;
        this.f1096g = arrayList2;
        this.h = arrayList3;
        this.i = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj = this.f1091b;
        if (obj != null) {
            this.f1092c.m(obj, this.f1093d);
            this.f1096g.addAll(x.h(this.f1092c, this.f1091b, this.f1094e, this.f1095f, this.f1093d));
        }
        if (this.h != null) {
            if (this.i != null) {
                ArrayList<View> arrayList = new ArrayList<>();
                arrayList.add(this.f1093d);
                this.f1092c.n(this.i, this.h, arrayList);
            }
            this.h.clear();
            this.h.add(this.f1093d);
        }
    }
}
