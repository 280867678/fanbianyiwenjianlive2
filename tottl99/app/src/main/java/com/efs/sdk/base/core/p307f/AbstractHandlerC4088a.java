package com.efs.sdk.base.core.p307f;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.p308a.C4098a;

/* renamed from: com.efs.sdk.base.core.f.a */
/* loaded from: classes.dex */
public abstract class AbstractHandlerC4088a extends Handler {

    /* renamed from: a */
    public ControllerCenter f15259a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractHandlerC4088a() {
        super(C4098a.f15284a.getLooper());
        sendEmptyMessageDelayed(0, 60000L);
    }

    /* renamed from: a */
    abstract void mo14498a();

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        mo14498a();
        sendEmptyMessageDelayed(0, 60000L);
    }
}
