package d.l.c;

import com.xiaomi.push.service.XMPushService;

/* loaded from: classes.dex */
class a5 extends XMPushService.i {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ long f10048b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ z4 f10049c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(z4 z4Var, int i2, long j2) {
        super(i2);
        this.f10049c = z4Var;
        this.f10048b = j2;
    }

    public String a() {
        return "check the ping-pong." + this.f10048b;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5611a() {
        Thread.yield();
        if (this.f10049c.m5903c() && !this.f10049c.a(this.f10048b)) {
            this.f10049c.x.a(22, (Exception) null);
        }
    }
}
