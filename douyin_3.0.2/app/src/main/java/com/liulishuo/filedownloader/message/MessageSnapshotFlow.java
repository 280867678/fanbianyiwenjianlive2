package com.liulishuo.filedownloader.message;

/* renamed from: com.liulishuo.filedownloader.message.c */
/* loaded from: classes2.dex */
public class MessageSnapshotFlow {

    /* renamed from: a */
    private volatile MessageSnapshotThreadPool f25344a;

    /* renamed from: b */
    private volatile AbstractC4451b f25345b;

    /* compiled from: MessageSnapshotFlow.java */
    /* renamed from: com.liulishuo.filedownloader.message.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4451b {
        /* renamed from: a */
        void mo11066a(MessageSnapshot messageSnapshot);
    }

    /* compiled from: MessageSnapshotFlow.java */
    /* renamed from: com.liulishuo.filedownloader.message.c$a */
    /* loaded from: classes2.dex */
    public static final class C4450a {

        /* renamed from: a */
        private static final MessageSnapshotFlow f25346a = new MessageSnapshotFlow();
    }

    /* renamed from: a */
    public static MessageSnapshotFlow m11209a() {
        return C4450a.f25346a;
    }

    /* renamed from: a */
    public void m11207a(AbstractC4451b bVar) {
        this.f25345b = bVar;
        if (bVar == null) {
            this.f25344a = null;
        } else {
            this.f25344a = new MessageSnapshotThreadPool(5, bVar);
        }
    }

    /* renamed from: a */
    public void m11208a(MessageSnapshot messageSnapshot) {
        if (messageSnapshot instanceof IFlowDirectly) {
            if (this.f25345b != null) {
                this.f25345b.mo11066a(messageSnapshot);
            }
        } else if (this.f25344a != null) {
            this.f25344a.m11198a(messageSnapshot);
        }
    }
}
