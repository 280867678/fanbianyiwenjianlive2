package a.b.c;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import b.a.a.a.a;

/* loaded from: classes.dex */
public class b implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f17b;

    public b(c cVar) {
        this.f17b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f17b.getClass();
        c cVar = this.f17b;
        int h = cVar.f19b.h(8388611);
        DrawerLayout drawerLayout = cVar.f19b;
        View e2 = drawerLayout.e(8388611);
        if ((e2 != null ? drawerLayout.p(e2) : false) && h != 2) {
            cVar.f19b.b(8388611);
        } else if (h != 1) {
            DrawerLayout drawerLayout2 = cVar.f19b;
            View e3 = drawerLayout2.e(8388611);
            if (e3 != null) {
                drawerLayout2.r(e3, true);
                return;
            }
            StringBuilder i = a.i("No drawer view found with gravity ");
            i.append(DrawerLayout.k(8388611));
            throw new IllegalArgumentException(i.toString());
        }
    }
}
