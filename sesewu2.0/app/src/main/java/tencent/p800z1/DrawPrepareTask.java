package tencent.p800z1;

import android.content.Context;
import tencent.p676v1.C5708a;
import tencent.p738x1.ILoadListener;
import tencent.p738x1.ITxtTask;
import tencent.p769y1.TxtReaderContext;

/* renamed from: tencent.z1.c */
/* loaded from: classes.dex */
public class DrawPrepareTask implements ITxtTask {
    @Override // tencent.p738x1.ITxtTask
    /* renamed from: a */
    public void mo437a(ILoadListener cVar, TxtReaderContext sVar) {
        cVar.mo801c("start do DrawPrepare");
        C5708a.m2888j0("DrawPrepareTask", "do DrawPrepare");
        Context context = sVar.f26233a;
        TxtConfigInitTask.m438b(sVar.m765c(), sVar.m764d());
        sVar.m765c().f26204a.setColor(-1);
        new BitmapProduceTask().mo437a(cVar, sVar);
    }
}
