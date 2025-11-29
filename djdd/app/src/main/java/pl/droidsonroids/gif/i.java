package pl.droidsonroids.gif;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: GifRenderingExecutor.java */
/* loaded from: classes.dex */
final class i extends ScheduledThreadPoolExecutor {

    /* compiled from: GifRenderingExecutor.java */
    /* loaded from: classes.dex */
    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private static final i f13196a = new i();

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i a() {
        return b.f13196a;
    }

    private i() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }
}
