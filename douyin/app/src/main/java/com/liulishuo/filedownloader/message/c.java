package com.liulishuo.filedownloader.message;

/* compiled from: MessageSnapshotFlow.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private volatile e f7946a;

    /* renamed from: b  reason: collision with root package name */
    private volatile b f7947b;

    /* compiled from: MessageSnapshotFlow.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final c f7948a = new c();
    }

    /* compiled from: MessageSnapshotFlow.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(MessageSnapshot messageSnapshot);
    }

    public static c a() {
        return a.f7948a;
    }

    public void a(b bVar) {
        this.f7947b = bVar;
        if (bVar == null) {
            this.f7946a = null;
        } else {
            this.f7946a = new e(5, bVar);
        }
    }

    public void a(MessageSnapshot messageSnapshot) {
        if (messageSnapshot instanceof com.liulishuo.filedownloader.message.a) {
            if (this.f7947b != null) {
                this.f7947b.a(messageSnapshot);
            }
        } else if (this.f7946a != null) {
            this.f7946a.a(messageSnapshot);
        }
    }
}
