package tencent.p216g6;

import java.util.Comparator;
import tencent.p216g6.RtpPacketReorderingQueue;

/* compiled from: lambda */
/* renamed from: tencent.g6.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C2103c implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C2103c f9678a = new C2103c();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return RtpPacketReorderingQueue.m8471b(((RtpPacketReorderingQueue.C2116a) obj).f9761a.f9744c, ((RtpPacketReorderingQueue.C2116a) obj2).f9761a.f9744c);
    }
}
