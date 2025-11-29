package a.r.c;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class e implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1279b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f1280c;

    public e(k kVar, ArrayList arrayList) {
        this.f1280c = kVar;
        this.f1279b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f1279b.iterator();
        while (it.hasNext()) {
            RecyclerView.z zVar = (RecyclerView.z) it.next();
            k kVar = this.f1280c;
            kVar.getClass();
            View view = zVar.f1904a;
            ViewPropertyAnimator animate = view.animate();
            kVar.o.add(zVar);
            animate.alpha(1.0f).setDuration(kVar.f1838c).setListener(new g(kVar, zVar, view, animate)).start();
        }
        this.f1279b.clear();
        this.f1280c.l.remove(this.f1279b);
    }
}
