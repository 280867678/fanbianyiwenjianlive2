package tencent.p805z6;

import tencent.p774y6.C6958m0;
import tencent.p805z6.VideoRendererEventListener;

/* compiled from: lambda */
/* renamed from: tencent.z6.f */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC7175f implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ VideoRendererEventListener.C7192a f27253a;

    /* renamed from: b */
    public final /* synthetic */ Object f27254b;

    /* renamed from: c */
    public final /* synthetic */ long f27255c;

    public /* synthetic */ RunnableC7175f(VideoRendererEventListener.C7192a aVar, Object obj, long j) {
        this.f27253a = aVar;
        this.f27254b = obj;
        this.f27255c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoRendererEventListener.C7192a aVar = this.f27253a;
        Object obj = this.f27254b;
        long j = this.f27255c;
        VideoRendererEventListener yVar = aVar.f27377b;
        int i = C6958m0.f26345a;
        yVar.onRenderedFirstFrame(obj, j);
    }
}
