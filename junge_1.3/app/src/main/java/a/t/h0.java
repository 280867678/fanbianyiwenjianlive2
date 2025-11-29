package a.t;

import a.t.j;
import android.view.View;
import android.view.ViewGroup;
import com.junge.algorithmAide.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class h0 extends m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1409a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f1410b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f1411c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i0 f1412d;

    public h0(i0 i0Var, ViewGroup viewGroup, View view, View view2) {
        this.f1412d = i0Var;
        this.f1409a = viewGroup;
        this.f1410b = view;
        this.f1411c = view2;
    }

    @Override // a.t.m, a.t.j.d
    public void a(j jVar) {
        w.a(this.f1409a).b(this.f1410b);
    }

    @Override // a.t.m, a.t.j.d
    public void b(j jVar) {
        if (this.f1410b.getParent() == null) {
            w.a(this.f1409a).a(this.f1410b);
            return;
        }
        i0 i0Var = this.f1412d;
        int size = i0Var.n.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            i0Var.n.get(size).cancel();
        }
        ArrayList<j.d> arrayList = i0Var.r;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) i0Var.r.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((j.d) arrayList2.get(i)).d(i0Var);
            }
        }
    }

    @Override // a.t.j.d
    public void e(j jVar) {
        this.f1411c.setTag(R.id.save_overlay_view, null);
        w.a(this.f1409a).b(this.f1410b);
        jVar.v(this);
    }
}
