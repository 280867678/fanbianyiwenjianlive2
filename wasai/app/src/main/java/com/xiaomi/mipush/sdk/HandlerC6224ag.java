package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.ag */
/* loaded from: classes2.dex */
public class HandlerC6224ag extends Handler {

    /* renamed from: a */
    final /* synthetic */ C6222af f23832a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC6224ag(C6222af afVar, Looper looper) {
        super(looper);
        this.f23832a = afVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        Context context5;
        C6222af afVar;
        EnumC6229al alVar;
        Context context6;
        HashMap<String, String> b;
        Context context7;
        Context context8;
        Context context9;
        Context context10;
        Context context11;
        Context context12;
        Context context13;
        C6222af afVar2;
        EnumC6229al alVar2;
        Context context14;
        if (message.what == 19) {
            String str = (String) message.obj;
            int i = message.arg1;
            synchronized (C6290x.class) {
                context = this.f23832a.f23821c;
                if (C6290x.m2723a(context).m2716e(str)) {
                    context2 = this.f23832a.f23821c;
                    if (C6290x.m2723a(context2).m2718c(str) < 10) {
                        if (EnumC6229al.DISABLE_PUSH.ordinal() == i) {
                            context14 = this.f23832a.f23821c;
                            if ("syncing".equals(C6290x.m2723a(context14).m2722a(EnumC6229al.DISABLE_PUSH))) {
                                afVar2 = this.f23832a;
                                alVar2 = EnumC6229al.DISABLE_PUSH;
                                afVar2.m3005a(str, alVar2, true, (HashMap<String, String>) null);
                                context4 = this.f23832a.f23821c;
                                C6290x.m2723a(context4).m2719b(str);
                            }
                        }
                        if (EnumC6229al.ENABLE_PUSH.ordinal() == i) {
                            context13 = this.f23832a.f23821c;
                            if ("syncing".equals(C6290x.m2723a(context13).m2722a(EnumC6229al.ENABLE_PUSH))) {
                                afVar2 = this.f23832a;
                                alVar2 = EnumC6229al.ENABLE_PUSH;
                                afVar2.m3005a(str, alVar2, true, (HashMap<String, String>) null);
                                context4 = this.f23832a.f23821c;
                                C6290x.m2723a(context4).m2719b(str);
                            }
                        }
                        if (EnumC6229al.UPLOAD_HUAWEI_TOKEN.ordinal() == i) {
                            context11 = this.f23832a.f23821c;
                            if ("syncing".equals(C6290x.m2723a(context11).m2722a(EnumC6229al.UPLOAD_HUAWEI_TOKEN))) {
                                afVar = this.f23832a;
                                alVar = EnumC6229al.UPLOAD_HUAWEI_TOKEN;
                                context12 = this.f23832a.f23821c;
                                b = C6240av.m2912b(context12, EnumC6236ar.ASSEMBLE_PUSH_HUAWEI);
                                afVar.m3005a(str, alVar, false, b);
                                context4 = this.f23832a.f23821c;
                                C6290x.m2723a(context4).m2719b(str);
                            }
                        }
                        if (EnumC6229al.UPLOAD_FCM_TOKEN.ordinal() == i) {
                            context9 = this.f23832a.f23821c;
                            if ("syncing".equals(C6290x.m2723a(context9).m2722a(EnumC6229al.UPLOAD_FCM_TOKEN))) {
                                afVar = this.f23832a;
                                alVar = EnumC6229al.UPLOAD_FCM_TOKEN;
                                context10 = this.f23832a.f23821c;
                                b = C6240av.m2912b(context10, EnumC6236ar.ASSEMBLE_PUSH_FCM);
                                afVar.m3005a(str, alVar, false, b);
                                context4 = this.f23832a.f23821c;
                                C6290x.m2723a(context4).m2719b(str);
                            }
                        }
                        if (EnumC6229al.UPLOAD_COS_TOKEN.ordinal() == i) {
                            context7 = this.f23832a.f23821c;
                            if ("syncing".equals(C6290x.m2723a(context7).m2722a(EnumC6229al.UPLOAD_COS_TOKEN))) {
                                afVar = this.f23832a;
                                alVar = EnumC6229al.UPLOAD_COS_TOKEN;
                                context8 = this.f23832a.f23821c;
                                b = C6240av.m2912b(context8, EnumC6236ar.ASSEMBLE_PUSH_COS);
                                afVar.m3005a(str, alVar, false, b);
                                context4 = this.f23832a.f23821c;
                                C6290x.m2723a(context4).m2719b(str);
                            }
                        }
                        if (EnumC6229al.UPLOAD_FTOS_TOKEN.ordinal() == i) {
                            context5 = this.f23832a.f23821c;
                            if ("syncing".equals(C6290x.m2723a(context5).m2722a(EnumC6229al.UPLOAD_FTOS_TOKEN))) {
                                afVar = this.f23832a;
                                alVar = EnumC6229al.UPLOAD_FTOS_TOKEN;
                                context6 = this.f23832a.f23821c;
                                b = C6240av.m2912b(context6, EnumC6236ar.ASSEMBLE_PUSH_FTOS);
                                afVar.m3005a(str, alVar, false, b);
                            }
                        }
                        context4 = this.f23832a.f23821c;
                        C6290x.m2723a(context4).m2719b(str);
                    } else {
                        context3 = this.f23832a.f23821c;
                        C6290x.m2723a(context3).m2717d(str);
                    }
                }
            }
        }
    }
}
