package a.r.c;

import a.r.c.k;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class d implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1277b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f1278c;

    public d(k kVar, ArrayList arrayList) {
        this.f1278c = kVar;
        this.f1277b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f1277b.iterator();
        while (it.hasNext()) {
            k.a aVar = (k.a) it.next();
            k kVar = this.f1278c;
            kVar.getClass();
            RecyclerView.z zVar = aVar.f1303a;
            View view = null;
            View view2 = zVar == null ? null : zVar.f1904a;
            RecyclerView.z zVar2 = aVar.f1304b;
            if (zVar2 != null) {
                view = zVar2.f1904a;
            }
            if (view2 != null) {
                ViewPropertyAnimator duration = view2.animate().setDuration(kVar.f1841f);
                kVar.r.add(aVar.f1303a);
                duration.translationX(aVar.f1307e - aVar.f1305c);
                duration.translationY(aVar.f1308f - aVar.f1306d);
                duration.alpha(0.0f).setListener(new i(kVar, aVar, duration, view2)).start();
            }
            if (view != null) {
                ViewPropertyAnimator animate = view.animate();
                kVar.r.add(aVar.f1304b);
                animate.translationX(0.0f).translationY(0.0f).setDuration(kVar.f1841f).alpha(1.0f).setListener(new j(kVar, aVar, animate, view)).start();
            }
        }
        this.f1277b.clear();
        this.f1278c.n.remove(this.f1277b);
    }
}
