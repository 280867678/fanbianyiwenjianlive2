package com.liulishuo.filedownloader.message;

/* renamed from: com.liulishuo.filedownloader.message.c */
/* loaded from: classes2.dex */
public class MessageSnapshotFlow {

    /* renamed from: a */
    private volatile MessageSnapshotThreadPool f27528a;

    /* renamed from: b */
    private volatile AbstractC4840b f27529b;

    /* compiled from: MessageSnapshotFlow.java */
    /* renamed from: com.liulishuo.filedownloader.message.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4840b {
        /* renamed from: a */
        void mo13468a(MessageSnapshot messageSnapshot);
    }

    /* compiled from: MessageSnapshotFlow.java */
    /* renamed from: com.liulishuo.filedownloader.message.c$a */
    /* loaded from: classes2.dex */
    public static final class C4839a {

        /* renamed from: a */
        private static final MessageSnapshotFlow f27530a = new MessageSnapshotFlow();
    }

    /* renamed from: a */
    public static MessageSnapshotFlow m13611a() {
        return C4839a.f27530a;
    }

    /* renamed from: a */
    public void m13609a(AbstractC4840b bVar) {
        this.f27529b = bVar;
        if (bVar == null) {
            this.f27528a = null;
        } else {
            this.f27528a = new MessageSnapshotThreadPool(5, bVar);
        }
    }

    /* renamed from: a */
    public void m13610a(MessageSnapshot messageSnapshot) {
        if (messageSnapshot instanceof IFlowDirectly) {
            if (this.f27529b != null) {
                this.f27529b.mo13468a(messageSnapshot);
            }
        } else if (this.f27528a != null) {
            this.f27528a.m13600a(messageSnapshot);
        }
    }
}
