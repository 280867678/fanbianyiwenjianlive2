package androidx.asynclayoutinflater.p012a;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.core.p029h.C0414h;
import java.util.concurrent.ArrayBlockingQueue;

/* renamed from: androidx.asynclayoutinflater.a.a */
/* loaded from: classes.dex */
public final class AsyncLayoutInflater {

    /* renamed from: d */
    private static final String f1756d = "AsyncLayoutInflater";

    /* renamed from: a */
    LayoutInflater f1757a;

    /* renamed from: e */
    private Handler.Callback f1760e = new Handler.Callback() { // from class: androidx.asynclayoutinflater.a.a.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            C0280b bVar = (C0280b) message.obj;
            if (bVar.f1766d == null) {
                bVar.f1766d = AsyncLayoutInflater.this.f1757a.inflate(bVar.f1765c, bVar.f1764b, false);
            }
            bVar.f1767e.m37393a(bVar.f1766d, bVar.f1765c, bVar.f1764b);
            AsyncLayoutInflater.this.f1759c.m37397a(bVar);
            return true;
        }
    };

    /* renamed from: b */
    Handler f1758b = new Handler(this.f1760e);

    /* renamed from: c */
    C0281c f1759c = C0281c.m37398a();

    /* compiled from: AsyncLayoutInflater.java */
    /* renamed from: androidx.asynclayoutinflater.a.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC0282d {
        /* renamed from: a */
        void m37393a(@NonNull View view, @LayoutRes int i, @Nullable ViewGroup viewGroup);
    }

    public AsyncLayoutInflater(@NonNull Context context) {
        this.f1757a = new C0279a(context);
    }

    @UiThread
    /* renamed from: a */
    public void m37399a(@LayoutRes int i, @Nullable ViewGroup viewGroup, @NonNull AbstractC0282d dVar) {
        if (dVar != null) {
            C0280b c = this.f1759c.m37394c();
            c.f1763a = this;
            c.f1765c = i;
            c.f1764b = viewGroup;
            c.f1767e = dVar;
            this.f1759c.m37395b(c);
            return;
        }
        throw new NullPointerException("callback argument may not be null!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncLayoutInflater.java */
    /* renamed from: androidx.asynclayoutinflater.a.a$b */
    /* loaded from: classes.dex */
    public static class C0280b {

        /* renamed from: a */
        AsyncLayoutInflater f1763a;

        /* renamed from: b */
        ViewGroup f1764b;

        /* renamed from: c */
        int f1765c;

        /* renamed from: d */
        View f1766d;

        /* renamed from: e */
        AbstractC0282d f1767e;

        C0280b() {
        }
    }

    /* compiled from: AsyncLayoutInflater.java */
    /* renamed from: androidx.asynclayoutinflater.a.a$a */
    /* loaded from: classes.dex */
    private static class C0279a extends LayoutInflater {

        /* renamed from: a */
        private static final String[] f1762a = {"android.widget.", "android.webkit.", "android.app."};

        C0279a(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new C0279a(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            View createView;
            for (String str2 : f1762a) {
                try {
                    createView = createView(str, str2, attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (createView != null) {
                    return createView;
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    /* compiled from: AsyncLayoutInflater.java */
    /* renamed from: androidx.asynclayoutinflater.a.a$c */
    /* loaded from: classes.dex */
    private static class C0281c extends Thread {

        /* renamed from: a */
        private static final C0281c f1768a = new C0281c();

        /* renamed from: b */
        private ArrayBlockingQueue<C0280b> f1769b = new ArrayBlockingQueue<>(10);

        /* renamed from: c */
        private C0414h.C0417c<C0280b> f1770c = new C0414h.C0417c<>(10);

        private C0281c() {
        }

        static {
            f1768a.start();
        }

        /* renamed from: a */
        public static C0281c m37398a() {
            return f1768a;
        }

        /* renamed from: b */
        public void m37396b() {
            try {
                C0280b take = this.f1769b.take();
                try {
                    take.f1766d = take.f1763a.f1757a.inflate(take.f1765c, take.f1764b, false);
                } catch (RuntimeException e) {
                    Log.w(AsyncLayoutInflater.f1756d, "Failed to inflate resource in the background! Retrying on the UI thread", e);
                }
                Message.obtain(take.f1763a.f1758b, 0, take).sendToTarget();
            } catch (InterruptedException e2) {
                Log.w(AsyncLayoutInflater.f1756d, e2);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                m37396b();
            }
        }

        /* renamed from: c */
        public C0280b m37394c() {
            C0280b a = this.f1770c.mo24236a();
            return a == null ? new C0280b() : a;
        }

        /* renamed from: a */
        public void m37397a(C0280b bVar) {
            bVar.f1767e = null;
            bVar.f1763a = null;
            bVar.f1764b = null;
            bVar.f1765c = 0;
            bVar.f1766d = null;
            this.f1770c.mo24235a(bVar);
        }

        /* renamed from: b */
        public void m37395b(C0280b bVar) {
            try {
                this.f1769b.put(bVar);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to enqueue async inflate request", e);
            }
        }
    }
}
