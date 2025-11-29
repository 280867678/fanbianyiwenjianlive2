package p013c.p017b.p018a.p019a.p040j;

import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.util.Consumer;

/* compiled from: lambda */
/* renamed from: c.b.a.a.j.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C0952m implements Consumer {

    /* renamed from: a */
    public static final /* synthetic */ C0952m f6874a = new C0952m();

    private /* synthetic */ C0952m() {
    }

    @Override // com.google.android.exoplayer2.util.Consumer
    public final void accept(Object obj) {
        ((SampleQueue.SharedSampleMetadata) obj).f16809b.release();
    }
}
