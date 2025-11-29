package com.gg.ssp.net.x.a.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.gg.ssp.net.x.a;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.a.d;

/* access modifiers changed from: package-private */
/* compiled from: TaskProxy */
public final class m extends Handler {
    static final /* synthetic */ boolean a = (!j.class.desiredAssertionStatus());

    /* synthetic */ m(k kVar) {
        this();
    }

    private m() {
        super(Looper.getMainLooper());
    }

    public void handleMessage(Message message) {
        Object[] objArr;
        if (message.obj != null) {
            j jVar = null;
            if (message.obj instanceof j) {
                jVar = (j) message.obj;
                objArr = null;
            } else if (message.obj instanceof l) {
                l lVar = (l) message.obj;
                jVar = lVar.a;
                objArr = lVar.b;
            } else {
                objArr = null;
            }
            if (jVar != null) {
                try {
                    switch (message.what) {
                        case 1000000001:
                            jVar.c.onWaiting();
                            return;
                        case 1000000002:
                            jVar.c.onStarted();
                            return;
                        case 1000000003:
                            jVar.c.onSuccess(jVar.getResult());
                            return;
                        case 1000000004:
                            if (!a) {
                                if (objArr == null) {
                                    throw new AssertionError();
                                }
                            }
                            Throwable th = (Throwable) objArr[0];
                            f.a(th.getMessage(), th);
                            jVar.c.onError(th, false);
                            return;
                        case 1000000005:
                            jVar.c.onUpdate(message.arg1, objArr);
                            return;
                        case 1000000006:
                            if (!(jVar.e)) {
                                jVar.e = true;
                                if (!a) {
                                    if (objArr == null) {
                                        throw new AssertionError();
                                    }
                                }
                                jVar.c.onCancelled((d) objArr[0]);
                                return;
                            }
                            return;
                        case 1000000007:
                            if (!(jVar.f)) {
                                jVar.f = true;
                                jVar.c.onFinished();
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                } catch (Throwable th2) {
                    jVar.setState(b.ERROR);
                    if (message.what != 1000000004) {
                        jVar.c.onError(th2, true);
                    } else if (a.a()) {
                        throw new RuntimeException(th2);
                    }
                }
            } else {
                throw new RuntimeException("msg.obj not instanceof TaskProxy");
            }
        } else {
            throw new IllegalArgumentException("msg must not be null");
        }
    }
}
