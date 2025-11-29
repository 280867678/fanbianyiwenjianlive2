package com.efs.sdk.base.core.p311f;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.p312a.C4192a;

/* renamed from: com.efs.sdk.base.core.f.a */
/* loaded from: classes.dex */
public abstract class AbstractHandlerC4182a extends Handler {

    /* renamed from: a */
    public ControllerCenter f15443a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractHandlerC4182a() {
        super(C4192a.f15468a.getLooper());
        sendEmptyMessageDelayed(0, 60000L);
    }

    /* renamed from: a */
    abstract void mo13493a();

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        mo13493a();
        sendEmptyMessageDelayed(0, 60000L);
    }
}
