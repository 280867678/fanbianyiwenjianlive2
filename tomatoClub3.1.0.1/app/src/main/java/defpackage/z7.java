package defpackage;

import android.text.TextUtils;
import com.fm.openinstall.c.b;
import com.fm.openinstall.c.c;

/* renamed from: z7  reason: default package */
/* loaded from: classes.dex */
class z7 implements w6 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public z7(y7 y7Var) {
    }

    @Override // defpackage.w6
    public void a(b bVar) {
        if (bVar.a() == c.SUCCESS) {
            if (b8.a) {
                b8.a("reportStatistics success", new Object[0]);
            }
            if (!TextUtils.isEmpty(bVar.c()) && b8.a) {
                b8.b("reportStatistics warning : %s", bVar.c());
            }
        } else if (b8.a) {
            b8.c("reportStatistics fail : %s", bVar.c());
        }
    }
}
