package tencent.p669up;

import tencent.p645u1.Closure;

/* renamed from: tencent.up.a */
/* loaded from: classes.dex */
public class PermissionManager implements Closure {
    public final /* synthetic */ C5648b this$0;

    public PermissionManager(C5648b bVar) {
        this.this$0 = bVar;
    }

    @Override // tencent.p645u1.Closure
    /* renamed from: a */
    public void mo1747a() {
        String[] a = this.this$0.m3008a();
        if (a != null && a.length > 0) {
            this.this$0.f21546a.get().requestPermissions(a, 1024);
        }
    }
}
