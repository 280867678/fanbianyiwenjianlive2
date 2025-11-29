package com.kwai.filedownloader;

import com.kwai.filedownloader.x;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes6.dex */
final class q {

    /* renamed from: a  reason: collision with root package name */
    private final b f3940a = new b();

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final q f3941a = new q();

        static {
            com.kwai.filedownloader.message.e.a().a(new aa());
        }
    }

    /* loaded from: classes6.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        private ThreadPoolExecutor f3942a;

        /* renamed from: b  reason: collision with root package name */
        private LinkedBlockingQueue<Runnable> f3943b;

        b() {
            a();
        }

        private void a() {
            LinkedBlockingQueue<Runnable> linkedBlockingQueue = new LinkedBlockingQueue<>();
            this.f3943b = linkedBlockingQueue;
            this.f3942a = com.kwai.filedownloader.e.b.a(3, linkedBlockingQueue, "LauncherTask");
        }

        public final void a(x.b bVar) {
            this.f3942a.execute(new c(bVar));
        }

        public final void b(x.b bVar) {
            this.f3943b.remove(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final x.b f3944a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f3945b = false;

        c(x.b bVar) {
            this.f3944a = bVar;
        }

        public final boolean equals(Object obj) {
            return super.equals(obj) || obj == this.f3944a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f3945b) {
                return;
            }
            this.f3944a.o();
        }
    }

    q() {
    }

    public static q a() {
        return a.f3941a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a(x.b bVar) {
        this.f3940a.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void b(x.b bVar) {
        this.f3940a.b(bVar);
    }
}
