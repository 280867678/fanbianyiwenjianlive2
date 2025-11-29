package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import java.util.TreeSet;
import p013c.p017b.p018a.p019a.p040j.p046e.C0937b;

/* loaded from: classes.dex */
public final class RtpPacketReorderingQueue {

    /* renamed from: a */
    public final TreeSet<RtpPacketContainer> f17705a = new TreeSet<>(C0937b.f6844a);

    /* renamed from: b */
    public int f17706b;

    /* renamed from: c */
    public int f17707c;

    /* renamed from: d */
    public boolean f17708d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class RtpPacketContainer {

        /* renamed from: a */
        public final RtpPacket f17709a;

        /* renamed from: b */
        public final long f17710b;

        public RtpPacketContainer(RtpPacket rtpPacket, long j) {
            this.f17709a = rtpPacket;
            this.f17710b = j;
        }
    }

    public RtpPacketReorderingQueue() {
        m27292a();
    }

    /* renamed from: b */
    public static int m27285b(int i) {
        if (i == 0) {
            return 65534;
        }
        return (i - 1) % 65535;
    }

    /* renamed from: a */
    public synchronized void m27292a() {
        this.f17705a.clear();
        this.f17708d = false;
        this.f17707c = -1;
        this.f17706b = -1;
    }

    /* renamed from: a */
    public synchronized boolean m27288a(RtpPacket rtpPacket, long j) {
        int i = rtpPacket.f17692h;
        if (!this.f17708d) {
            m27292a();
            this.f17707c = m27285b(i);
            this.f17708d = true;
            m27287a(new RtpPacketContainer(rtpPacket, j));
            return true;
        } else if (Math.abs(m27290a(i, m27291a(this.f17706b))) >= 1000) {
            this.f17707c = m27285b(i);
            this.f17705a.clear();
            m27287a(new RtpPacketContainer(rtpPacket, j));
            return true;
        } else if (m27290a(i, this.f17707c) <= 0) {
            return false;
        } else {
            m27287a(new RtpPacketContainer(rtpPacket, j));
            return true;
        }
    }

    @Nullable
    /* renamed from: a */
    public synchronized RtpPacket m27289a(long j) {
        if (this.f17705a.isEmpty()) {
            return null;
        }
        RtpPacketContainer first = this.f17705a.first();
        int i = first.f17709a.f17692h;
        if (i != m27291a(this.f17707c) && j < first.f17710b) {
            return null;
        }
        this.f17705a.pollFirst();
        this.f17707c = i;
        return first.f17709a;
    }

    /* renamed from: a */
    public final synchronized void m27287a(RtpPacketContainer rtpPacketContainer) {
        this.f17706b = rtpPacketContainer.f17709a.f17692h;
        this.f17705a.add(rtpPacketContainer);
    }

    /* renamed from: a */
    public static int m27291a(int i) {
        return (i + 1) % 65535;
    }

    /* renamed from: a */
    public static int m27290a(int i, int i2) {
        int min;
        int i3 = i - i2;
        return (Math.abs(i3) <= 1000 || (min = (Math.min(i, i2) - Math.max(i, i2)) + 65535) >= 1000) ? i3 : i < i2 ? min : -min;
    }
}
