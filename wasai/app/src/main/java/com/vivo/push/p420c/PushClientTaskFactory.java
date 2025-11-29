package com.vivo.push.p420c;

import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.vivo.push.PushClientTask;
import com.vivo.push.PushCommand;

/* renamed from: com.vivo.push.c.g */
/* loaded from: classes2.dex */
public final class PushClientTaskFactory {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static PushClientTask m5354a(PushCommand mVar) {
        int h = mVar.m5061h();
        if (h == 20) {
            return new OnUndoMsgReceiveTask(mVar);
        }
        switch (h) {
            case 0:
                break;
            case 1:
                return new OnSetTagsReceiveTask(mVar);
            case 2:
                return new OnDelTagsReceiveTask(mVar);
            case 3:
                return new OnMessageReceiveTask(mVar);
            case 4:
                return new C4592y(mVar);
            case 5:
                return new OnNotificationClickTask(mVar);
            case 6:
                return new OnPublishReceiveTask(mVar);
            case 7:
                return new OnLogReceiveTask(mVar);
            case 8:
                return new OnListTagReceiveTask(mVar);
            case 9:
                return new OnClearCacheReceiveTask(mVar);
            case 10:
                return new OnBindAppReceiveTask(mVar);
            case 11:
                return new OnUnBindAppReceiveTask(mVar);
            case 12:
                return new OnChangePushStatusReceiveTask(mVar);
            default:
                switch (h) {
                    case 100:
                        return new ChangeNetPermissionTask(mVar);
                    case 101:
                        return new InitTask(mVar);
                    default:
                        switch (h) {
                            case 2000:
                            case 2001:
                            case 2002:
                            case 2003:
                            case 2004:
                            case 2005:
                            case 2008:
                            case 2009:
                            case GLMapStaticValue.MAP_PARAMETERNAME_TRAFFIC /* 2010 */:
                            case GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE /* 2011 */:
                            case GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP /* 2012 */:
                            case GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE /* 2013 */:
                            case 2014:
                            case 2015:
                                break;
                            case 2006:
                                return new BindAppSendCommandTask(mVar);
                            case 2007:
                                return new UnbindAppSendCommandTask(mVar);
                            default:
                                return null;
                        }
                }
        }
        return new SendCommandTask(mVar);
    }
}
