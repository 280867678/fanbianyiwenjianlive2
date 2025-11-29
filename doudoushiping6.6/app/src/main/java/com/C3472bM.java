package com;

import arm.c7;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Queue;

/* compiled from: ۢۖۢۖۖۢۢۢۖۢۖۖۖۢۖۖۢۢۢۢۢۢۢۖۖۖۖۢۢۖ */
/* renamed from: com.bM */
/* loaded from: classes6.dex */
public class C3472bM {

    /* renamed from: a */
    public final Queue<c7> f10375a = C12065tH.m31490a(0);

    /* renamed from: a */
    public synchronized C3727bu m60344a(ByteBuffer byteBuffer) {
        C3727bu poll;
        poll = this.f10375a.poll();
        if (poll == null) {
            poll = new C3727bu();
        }
        poll.f11132b = null;
        Arrays.fill(poll.f11131a, (byte) 0);
        poll.f11133c = new C3452av();
        poll.f11134d = 0;
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        poll.f11132b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        poll.f11132b.order(ByteOrder.LITTLE_ENDIAN);
        return poll;
    }

    /* renamed from: a */
    public synchronized void m60345a(C3727bu buVar) {
        buVar.f11132b = null;
        buVar.f11133c = null;
        this.f10375a.offer(buVar);
    }
}
