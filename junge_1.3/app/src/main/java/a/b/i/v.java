package a.b.i;

import a.b.h.i.p;
import a.b.i.w;
import android.annotation.SuppressLint;
import android.view.View;

/* loaded from: classes.dex */
public class v extends h0 {
    public final /* synthetic */ w.d k;
    public final /* synthetic */ w l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, View view, w.d dVar) {
        super(view);
        this.l = wVar;
        this.k = dVar;
    }

    @Override // a.b.i.h0
    public p b() {
        return this.k;
    }

    @Override // a.b.i.h0
    @SuppressLint({"SyntheticAccessor"})
    public boolean c() {
        if (this.l.getInternalPopup().b()) {
            return true;
        }
        this.l.b();
        return true;
    }
}
