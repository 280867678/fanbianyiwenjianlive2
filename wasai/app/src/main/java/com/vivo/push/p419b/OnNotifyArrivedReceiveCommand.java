package com.vivo.push.p419b;

import android.text.TextUtils;
import com.vivo.push.BundleWapper;
import com.vivo.push.p423f.InsideNotificationItem;
import com.vivo.push.p424g.MessageConvertUtil;

/* renamed from: com.vivo.push.b.m */
/* loaded from: classes2.dex */
public final class OnNotifyArrivedReceiveCommand extends OnVerifyReceiveCommand {

    /* renamed from: a */
    protected InsideNotificationItem f19075a;

    /* renamed from: b */
    private String f19076b;

    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    public final String toString() {
        return "OnNotifyArrivedCommand";
    }

    public OnNotifyArrivedReceiveCommand() {
        super(4);
    }

    /* renamed from: a */
    public final InsideNotificationItem m5376a() {
        return this.f19075a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.p419b.OnVerifyReceiveCommand, com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    /* renamed from: a */
    public final void mo5068a(BundleWapper dVar) {
        super.mo5068a(dVar);
        this.f19076b = MessageConvertUtil.m5119b(this.f19075a);
        dVar.m5322a("notification_v1", this.f19076b);
    }

    /* renamed from: o_ */
    public final String m5375o_() {
        if (!TextUtils.isEmpty(this.f19076b)) {
            return this.f19076b;
        }
        InsideNotificationItem aVar = this.f19075a;
        if (aVar == null) {
            return null;
        }
        return MessageConvertUtil.m5119b(aVar);
    }
}
