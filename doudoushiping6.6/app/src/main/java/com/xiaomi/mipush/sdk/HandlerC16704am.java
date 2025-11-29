package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.am */
/* loaded from: classes3.dex */
public class HandlerC16704am extends Handler {

    /* renamed from: a */
    final /* synthetic */ C16702al f52509a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC16704am(C16702al alVar, Looper looper) {
        super(looper);
        this.f52509a = alVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        Context context5;
        C16702al alVar;
        EnumC16711at atVar;
        Context context6;
        HashMap<String, String> c;
        Context context7;
        Context context8;
        Context context9;
        Context context10;
        Context context11;
        Context context12;
        Context context13;
        C16702al alVar2;
        EnumC16711at atVar2;
        Context context14;
        if (message.what == 19) {
            String str = (String) message.obj;
            int i = message.arg1;
            synchronized (C16693ac.class) {
                context = this.f52509a.f52498c;
                if (C16693ac.m21879a(context).m21872e(str)) {
                    context2 = this.f52509a.f52498c;
                    if (C16693ac.m21879a(context2).m21874c(str) < 10) {
                        if (EnumC16711at.DISABLE_PUSH.ordinal() == i) {
                            context14 = this.f52509a.f52498c;
                            if ("syncing".equals(C16693ac.m21879a(context14).m21878a(EnumC16711at.DISABLE_PUSH))) {
                                alVar2 = this.f52509a;
                                atVar2 = EnumC16711at.DISABLE_PUSH;
                                alVar2.m21825a(str, atVar2, true, (HashMap<String, String>) null);
                                context4 = this.f52509a.f52498c;
                                C16693ac.m21879a(context4).m21875b(str);
                            }
                        }
                        if (EnumC16711at.ENABLE_PUSH.ordinal() == i) {
                            context13 = this.f52509a.f52498c;
                            if ("syncing".equals(C16693ac.m21879a(context13).m21878a(EnumC16711at.ENABLE_PUSH))) {
                                alVar2 = this.f52509a;
                                atVar2 = EnumC16711at.ENABLE_PUSH;
                                alVar2.m21825a(str, atVar2, true, (HashMap<String, String>) null);
                                context4 = this.f52509a.f52498c;
                                C16693ac.m21879a(context4).m21875b(str);
                            }
                        }
                        if (EnumC16711at.UPLOAD_HUAWEI_TOKEN.ordinal() == i) {
                            context11 = this.f52509a.f52498c;
                            if ("syncing".equals(C16693ac.m21879a(context11).m21878a(EnumC16711at.UPLOAD_HUAWEI_TOKEN))) {
                                alVar = this.f52509a;
                                atVar = EnumC16711at.UPLOAD_HUAWEI_TOKEN;
                                context12 = this.f52509a.f52498c;
                                c = C16720ba.m21708c(context12, EnumC16739e.ASSEMBLE_PUSH_HUAWEI);
                                alVar.m21825a(str, atVar, false, c);
                                context4 = this.f52509a.f52498c;
                                C16693ac.m21879a(context4).m21875b(str);
                            }
                        }
                        if (EnumC16711at.UPLOAD_FCM_TOKEN.ordinal() == i) {
                            context9 = this.f52509a.f52498c;
                            if ("syncing".equals(C16693ac.m21879a(context9).m21878a(EnumC16711at.UPLOAD_FCM_TOKEN))) {
                                alVar = this.f52509a;
                                atVar = EnumC16711at.UPLOAD_FCM_TOKEN;
                                context10 = this.f52509a.f52498c;
                                c = C16720ba.m21708c(context10, EnumC16739e.ASSEMBLE_PUSH_FCM);
                                alVar.m21825a(str, atVar, false, c);
                                context4 = this.f52509a.f52498c;
                                C16693ac.m21879a(context4).m21875b(str);
                            }
                        }
                        if (EnumC16711at.UPLOAD_COS_TOKEN.ordinal() == i) {
                            context7 = this.f52509a.f52498c;
                            if ("syncing".equals(C16693ac.m21879a(context7).m21878a(EnumC16711at.UPLOAD_COS_TOKEN))) {
                                alVar = this.f52509a;
                                atVar = EnumC16711at.UPLOAD_COS_TOKEN;
                                context8 = this.f52509a.f52498c;
                                c = C16720ba.m21708c(context8, EnumC16739e.ASSEMBLE_PUSH_COS);
                                alVar.m21825a(str, atVar, false, c);
                                context4 = this.f52509a.f52498c;
                                C16693ac.m21879a(context4).m21875b(str);
                            }
                        }
                        if (EnumC16711at.UPLOAD_FTOS_TOKEN.ordinal() == i) {
                            context5 = this.f52509a.f52498c;
                            if ("syncing".equals(C16693ac.m21879a(context5).m21878a(EnumC16711at.UPLOAD_FTOS_TOKEN))) {
                                alVar = this.f52509a;
                                atVar = EnumC16711at.UPLOAD_FTOS_TOKEN;
                                context6 = this.f52509a.f52498c;
                                c = C16720ba.m21708c(context6, EnumC16739e.ASSEMBLE_PUSH_FTOS);
                                alVar.m21825a(str, atVar, false, c);
                            }
                        }
                        context4 = this.f52509a.f52498c;
                        C16693ac.m21879a(context4).m21875b(str);
                    } else {
                        context3 = this.f52509a.f52498c;
                        C16693ac.m21879a(context3).m21873d(str);
                    }
                }
            }
        }
    }
}
