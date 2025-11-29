package p013c.p017b.p018a.p019a.p040j.p046e;

import com.google.android.exoplayer2.source.rtsp.RtpPacketReorderingQueue;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: c.b.a.a.j.e.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0937b implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C0937b f6844a = new C0937b();

    private /* synthetic */ C0937b() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int a;
        a = RtpPacketReorderingQueue.m27290a(((RtpPacketReorderingQueue.RtpPacketContainer) obj).f17709a.f17692h, ((RtpPacketReorderingQueue.RtpPacketContainer) obj2).f17709a.f17692h);
        return a;
    }
}
