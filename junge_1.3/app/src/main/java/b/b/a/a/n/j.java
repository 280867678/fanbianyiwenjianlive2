package b.b.a.a.n;

import android.view.View;
import b.b.a.a.n.f;

/* loaded from: classes.dex */
public class j implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f2177b;

    public j(f fVar) {
        this.f2177b = fVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f fVar = this.f2177b;
        f.e eVar = f.e.DAY;
        f.e eVar2 = fVar.a0;
        f.e eVar3 = f.e.YEAR;
        if (eVar2 == eVar3) {
            fVar.f0(eVar);
        } else if (eVar2 == eVar) {
            fVar.f0(eVar3);
        }
    }
}
