package cn.jpush.android.asus;

import android.content.Context;
import cn.jiguang.push.asus.PushMessageReceiver;
import cn.jpush.android.p140ac.C1315c;
import cn.jpush.android.p143c.C1349a;

/* loaded from: classes.dex */
public class AsusPushMessageReceiver extends PushMessageReceiver {
    @Override // cn.jiguang.push.asus.PushMessageReceiver
    /* renamed from: a */
    public void mo18559a(Context context, C1349a aVar) {
    }

    @Override // cn.jiguang.push.asus.PushMessageReceiver
    /* renamed from: a */
    public void mo18558a(Context context, String str) {
        C1315c.m18700a().m18698a(context, (byte) 6, str);
    }
}
