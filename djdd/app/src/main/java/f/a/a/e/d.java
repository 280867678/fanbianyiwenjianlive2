package f.a.a.e;

import com.alibaba.wireless.security.open.middletier.fc.FCAction;
import com.alibaba.wireless.security.open.middletier.fc.IFCActionCallback;
import com.taobao.tao.remotebusiness.b.e;
import f.c.d.i;
import f.c.g.a;
import f.c.g.b;
import java.util.HashMap;

/* compiled from: FCDuplexFilter.java */
/* loaded from: classes.dex */
final class d implements IFCActionCallback {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ e f11418a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ b f11419b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ a f11420c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ i f11421d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar, e eVar, b bVar, a aVar, i iVar) {
        this.f11418a = eVar;
        this.f11419b = bVar;
        this.f11420c = aVar;
        this.f11421d = iVar;
    }

    public final void onAction(long j2, FCAction.FCMainAction fCMainAction, long j3, HashMap hashMap) {
        String str = this.f11418a.h;
        f.c.j.d.a(str != null ? str.hashCode() : hashCode(), new e(this, j2, fCMainAction, j3, hashMap));
    }

    public final void onPreAction(long j2, boolean z) {
        this.f11418a.g.j0 = String.valueOf(j2);
        this.f11418a.g.k0 = z;
    }
}
