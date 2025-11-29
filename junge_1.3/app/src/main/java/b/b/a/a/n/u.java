package b.b.a.a.n;

import a.r.c.o;
import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class u extends LinearLayoutManager {

    /* loaded from: classes.dex */
    public class a extends o {
        public a(u uVar, Context context) {
            super(context);
        }

        @Override // a.r.c.o
        public float f(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public u(Context context, int i, boolean z) {
        super(i, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public void V0(RecyclerView recyclerView, RecyclerView.w wVar, int i) {
        a aVar = new a(this, recyclerView.getContext());
        aVar.f1877a = i;
        W0(aVar);
    }
}
