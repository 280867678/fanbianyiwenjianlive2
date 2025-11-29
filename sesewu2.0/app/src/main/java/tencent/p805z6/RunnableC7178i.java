package tencent.p805z6;

import tencent.p774y6.C6958m0;
import tencent.p805z6.VideoRendererEventListener;

/* compiled from: lambda */
/* renamed from: tencent.z6.i */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC7178i implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ VideoRendererEventListener.C7192a f27263a;

    /* renamed from: b */
    public final /* synthetic */ VideoSize f27264b;

    public /* synthetic */ RunnableC7178i(VideoRendererEventListener.C7192a aVar, VideoSize zVar) {
        this.f27263a = aVar;
        this.f27264b = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoRendererEventListener.C7192a aVar = this.f27263a;
        VideoSize zVar = this.f27264b;
        VideoRendererEventListener yVar = aVar.f27377b;
        int i = C6958m0.f26345a;
        yVar.onVideoSizeChanged(zVar);
    }
}
