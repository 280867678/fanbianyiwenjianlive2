package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.C13404l;
import java.util.TimerTask;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.e */
/* loaded from: classes5.dex */
public class C13412e extends TimerTask {

    /* renamed from: a */
    final /* synthetic */ C13411d f46932a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C13412e(C13411d dVar) {
        this.f46932a = dVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        Context context;
        if (StatConfig.isDebugEnable()) {
            C13404l.m26245b().m26285i("TimerTask run");
        }
        context = this.f46932a.f46931c;
        StatServiceImpl.m26362e(context);
        cancel();
        this.f46932a.m26188a();
    }
}
