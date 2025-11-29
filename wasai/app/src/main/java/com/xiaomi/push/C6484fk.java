package com.xiaomi.push;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.Date;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.fk */
/* loaded from: classes2.dex */
public class C6484fk implements AbstractC6489fo {

    /* renamed from: a */
    final /* synthetic */ C6482fj f24619a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6484fk(C6482fj fjVar) {
        this.f24619a = fjVar;
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: a */
    public void mo882a(AbstractC6485fl flVar) {
        AbstractC6188c.m3165c("[Slim] " + this.f24619a.f24614a.format(new Date()) + " Connection started (" + this.f24619a.f24611a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: a */
    public void mo881a(AbstractC6485fl flVar, int i, Exception exc) {
        AbstractC6188c.m3165c("[Slim] " + this.f24619a.f24614a.format(new Date()) + " Connection closed (" + this.f24619a.f24611a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: a */
    public void mo880a(AbstractC6485fl flVar, Exception exc) {
        AbstractC6188c.m3165c("[Slim] " + this.f24619a.f24614a.format(new Date()) + " Reconnection failed due to an exception (" + this.f24619a.f24611a.hashCode() + ")");
        exc.printStackTrace();
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: b */
    public void mo852b(AbstractC6485fl flVar) {
        AbstractC6188c.m3165c("[Slim] " + this.f24619a.f24614a.format(new Date()) + " Connection reconnected (" + this.f24619a.f24611a.hashCode() + ")");
    }
}
