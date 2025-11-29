package com.xiaomi.push;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.Date;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.eo */
/* loaded from: classes5.dex */
public class C16935eo implements AbstractC16940es {

    /* renamed from: a */
    final /* synthetic */ C16933en f53189a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16935eo(C16933en enVar) {
        this.f53189a = enVar;
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: a */
    public void mo19577a(AbstractC16936ep epVar) {
        AbstractC16662c.m22015c("[Slim] " + this.f53189a.f53180b.format(new Date()) + " Connection reconnected (" + this.f53189a.f53181c.hashCode() + ")");
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: a */
    public void mo19576a(AbstractC16936ep epVar, int i, Exception exc) {
        AbstractC16662c.m22015c("[Slim] " + this.f53189a.f53180b.format(new Date()) + " Connection closed (" + this.f53189a.f53181c.hashCode() + ")");
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: a */
    public void mo19575a(AbstractC16936ep epVar, Exception exc) {
        AbstractC16662c.m22015c("[Slim] " + this.f53189a.f53180b.format(new Date()) + " Reconnection failed due to an exception (" + this.f53189a.f53181c.hashCode() + ")");
        exc.printStackTrace();
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: b */
    public void mo19555b(AbstractC16936ep epVar) {
        AbstractC16662c.m22015c("[Slim] " + this.f53189a.f53180b.format(new Date()) + " Connection started (" + this.f53189a.f53181c.hashCode() + ")");
    }
}
