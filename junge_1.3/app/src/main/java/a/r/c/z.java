package a.r.c;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class z extends o {
    public final /* synthetic */ y q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(y yVar, Context context) {
        super(context);
        this.q = yVar;
    }

    @Override // a.r.c.o, androidx.recyclerview.widget.RecyclerView.v
    public void c(View view, RecyclerView.w wVar, RecyclerView.v.a aVar) {
        y yVar = this.q;
        RecyclerView recyclerView = yVar.f1361a;
        if (recyclerView != null) {
            int[] a2 = yVar.a(recyclerView.getLayoutManager(), view);
            int i = a2[0];
            int i2 = a2[1];
            double g2 = g(Math.max(Math.abs(i), Math.abs(i2)));
            Double.isNaN(g2);
            Double.isNaN(g2);
            Double.isNaN(g2);
            int ceil = (int) Math.ceil(g2 / 0.3356d);
            if (ceil > 0) {
                aVar.b(i, i2, ceil, this.j);
            }
        }
    }

    @Override // a.r.c.o
    public float f(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
