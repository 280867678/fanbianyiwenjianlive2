package d.l.c;

import android.util.Log;
import d.l.c.m;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m2 extends m.b {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ l2 f10615a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m2(l2 l2Var) {
        this.f10615a = l2Var;
    }

    @Override // d.l.c.m.b
    /* renamed from: b */
    public void mo5714b() {
        List list;
        String str;
        String str2;
        list = l2.f10559g;
        if (!list.isEmpty()) {
            try {
                if (!b.d()) {
                    str2 = this.f10615a.f10560b;
                    Log.w(str2, "SDCard is unavailable.");
                    return;
                }
                this.f10615a.a();
            } catch (Exception e2) {
                str = this.f10615a.f10560b;
                Log.e(str, "", e2);
            }
        }
    }
}
