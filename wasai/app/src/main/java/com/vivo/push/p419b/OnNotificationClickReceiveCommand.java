package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;
import com.vivo.push.PushCommand;
import com.vivo.push.p423f.InsideNotificationItem;
import com.vivo.push.p424g.MessageConvertUtil;

/* renamed from: com.vivo.push.b.l */
/* loaded from: classes2.dex */
public final class OnNotificationClickReceiveCommand extends PushCommand {

    /* renamed from: a */
    private String f19070a;

    /* renamed from: b */
    private String f19071b;

    /* renamed from: c */
    private byte[] f19072c;

    /* renamed from: d */
    private long f19073d;

    /* renamed from: e */
    private InsideNotificationItem f19074e;

    @Override // com.vivo.push.PushCommand
    public final String toString() {
        return "OnNotificationClickCommand";
    }

    public OnNotificationClickReceiveCommand(String str, long j, InsideNotificationItem aVar) {
        super(5);
        this.f19070a = str;
        this.f19073d = j;
        this.f19074e = aVar;
    }

    public OnNotificationClickReceiveCommand() {
        super(5);
    }

    /* renamed from: a */
    public final String m5379a() {
        return this.f19070a;
    }

    /* renamed from: n_ */
    public final long m5377n_() {
        return this.f19073d;
    }

    /* renamed from: c */
    public final InsideNotificationItem m5378c() {
        return this.f19074e;
    }

    @Override // com.vivo.push.PushCommand
    /* renamed from: a */
    protected final void mo5068a(BundleWapper dVar) {
        dVar.m5322a("package_name", this.f19070a);
        dVar.m5324a("notify_id", this.f19073d);
        dVar.m5322a("notification_v1", MessageConvertUtil.m5119b(this.f19074e));
        dVar.m5322a("open_pkg_name", this.f19071b);
        dVar.m5319a("open_pkg_name_encode", this.f19072c);
    }
}
