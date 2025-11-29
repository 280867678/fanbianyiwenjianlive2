package d.l.c;

import com.xiaomi.push.service.XMPushService;

/* loaded from: classes.dex */
class b5 extends XMPushService.i {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ int f10083b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ Exception f10084c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ z4 f10085d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(z4 z4Var, int i2, int i3, Exception exc) {
        super(i2);
        this.f10085d = z4Var;
        this.f10083b = i3;
        this.f10084c = exc;
    }

    public String a() {
        return "shutdown the connection. " + this.f10083b + ", " + this.f10084c;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5636a() {
        this.f10085d.x.a(this.f10083b, this.f10084c);
    }
}
