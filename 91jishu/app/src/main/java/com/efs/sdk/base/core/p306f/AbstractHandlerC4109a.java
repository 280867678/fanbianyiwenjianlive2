package com.efs.sdk.base.core.p306f;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.p307a.C4119a;

/* renamed from: com.efs.sdk.base.core.f.a */
/* loaded from: classes.dex */
public abstract class AbstractHandlerC4109a extends Handler {

    /* renamed from: a */
    public ControllerCenter f15270a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractHandlerC4109a() {
        super(C4119a.f15295a.getLooper());
        sendEmptyMessageDelayed(0, 60000L);
    }

    /* renamed from: a */
    abstract void mo12582a();

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        mo12582a();
        sendEmptyMessageDelayed(0, 60000L);
    }
}
