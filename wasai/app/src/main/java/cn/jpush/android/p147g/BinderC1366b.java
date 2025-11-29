package cn.jpush.android.p147g;

import android.content.Intent;
import android.text.TextUtils;
import cn.jiguang.push.asus.PushMessageReceiver;
import cn.jpush.android.p146f.C1362c;
import cn.jpush.android.p149i.C1386b;
import cn.p065a.p066a.AbstractBinderC0903c;
import cn.p065a.p066a.C0901a;

/* renamed from: cn.jpush.android.g.b */
/* loaded from: classes.dex */
public final class BinderC1366b extends AbstractBinderC0903c {
    @Override // cn.p065a.p066a.AbstractC0902b
    public final void call(C0901a aVar) {
        try {
            C1386b.m18315a("ClientAIDLCallBack", "[call] data:" + String.valueOf(aVar) + ",cmd:" + aVar.f5185a);
            String str = aVar.f5185a;
            long j = aVar.f5186b.getLong("message_rid", -1L);
            String string = aVar.f5186b.getString("message_content");
            String b = C1362c.m18408b(C1362c.f6754a);
            if (!TextUtils.isEmpty(b)) {
                ((PushMessageReceiver) Class.forName(b).newInstance()).m19067a(C1362c.f6754a, j, str, string);
            } else {
                Intent intent = new Intent();
                aVar.f5186b.putString("message_cmd", aVar.f5185a);
                intent.putExtras(aVar.f5186b);
                intent.setAction("com.ups.push.PUSH_RESPONSE");
                intent.setPackage(C1362c.f6756c);
                C1362c.f6754a.sendBroadcast(intent);
            }
        } catch (Throwable unused) {
        }
    }
}
