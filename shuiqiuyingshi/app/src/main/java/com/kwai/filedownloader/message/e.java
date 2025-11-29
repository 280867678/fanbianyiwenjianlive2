package com.kwai.filedownloader.message;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a */
    private volatile g f3921a;

    /* renamed from: b */
    private volatile b f3922b;

    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a */
        private static final e f3923a = new e();
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(MessageSnapshot messageSnapshot);
    }

    public static e a() {
        return a.f3923a;
    }

    public final void a(MessageSnapshot messageSnapshot) {
        if (messageSnapshot instanceof com.kwai.filedownloader.message.b) {
            if (this.f3922b == null) {
                return;
            }
            this.f3922b.a(messageSnapshot);
        } else if (this.f3921a == null) {
        } else {
            this.f3921a.a(messageSnapshot);
        }
    }

    public final void a(b bVar) {
        this.f3922b = bVar;
        if (bVar == null) {
            this.f3921a = null;
        } else {
            this.f3921a = new g(5, bVar);
        }
    }
}
