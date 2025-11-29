package a.r.c;

import a.r.c.k;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1275b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f1276c;

    public c(k kVar, ArrayList arrayList) {
        this.f1276c = kVar;
        this.f1275b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f1275b.iterator();
        while (it.hasNext()) {
            k.b bVar = (k.b) it.next();
            k kVar = this.f1276c;
            RecyclerView.z zVar = bVar.f1309a;
            int i = bVar.f1310b;
            int i2 = bVar.f1311c;
            int i3 = bVar.f1312d;
            int i4 = bVar.f1313e;
            kVar.getClass();
            View view = zVar.f1904a;
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (i5 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i6 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator animate = view.animate();
            kVar.p.add(zVar);
            animate.setDuration(kVar.f1840e).setListener(new h(kVar, zVar, i5, view, i6, animate)).start();
        }
        this.f1275b.clear();
        this.f1276c.m.remove(this.f1275b);
    }
}
