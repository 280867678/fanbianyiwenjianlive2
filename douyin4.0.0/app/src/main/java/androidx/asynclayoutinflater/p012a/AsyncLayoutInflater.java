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
import androidx.core.p032h.C0534h;
import java.util.concurrent.ArrayBlockingQueue;

/* renamed from: androidx.asynclayoutinflater.a.a */
/* loaded from: classes.dex */
public final class AsyncLayoutInflater {

    /* renamed from: d */
    private static final String f1748d = "AsyncLayoutInflater";

    /* renamed from: a */
    LayoutInflater f1749a;

    /* renamed from: e */
    private Handler.Callback f1752e = new Handler.Callback() { // from class: androidx.asynclayoutinflater.a.a.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            C0285b bVar = (C0285b) message.obj;
            if (bVar.f1758d == null) {
                bVar.f1758d = AsyncLayoutInflater.this.f1749a.inflate(bVar.f1757c, bVar.f1756b, false);
            }
            bVar.f1759e.m42315a(bVar.f1758d, bVar.f1757c, bVar.f1756b);
            AsyncLayoutInflater.this.f1751c.m42319a(bVar);
            return true;
        }
    };

    /* renamed from: b */
    Handler f1750b = new Handler(this.f1752e);

    /* renamed from: c */
    C0286c f1751c = C0286c.m42320a();

    /* compiled from: AsyncLayoutInflater.java */
    /* renamed from: androidx.asynclayoutinflater.a.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC0287d {
        /* renamed from: a */
        void m42315a(@NonNull View view, @LayoutRes int i, @Nullable ViewGroup viewGroup);
    }

    public AsyncLayoutInflater(@NonNull Context context) {
        this.f1749a = new C0284a(context);
    }

    @UiThread
    /* renamed from: a */
    public void m42321a(@LayoutRes int i, @Nullable ViewGroup viewGroup, @NonNull AbstractC0287d dVar) {
        if (dVar != null) {
            C0285b c = this.f1751c.m42316c();
            c.f1755a = this;
            c.f1757c = i;
            c.f1756b = viewGroup;
            c.f1759e = dVar;
            this.f1751c.m42317b(c);
            return;
        }
        throw new NullPointerException("callback argument may not be null!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncLayoutInflater.java */
    /* renamed from: androidx.asynclayoutinflater.a.a$b */
    /* loaded from: classes.dex */
    public static class C0285b {

        /* renamed from: a */
        AsyncLayoutInflater f1755a;

        /* renamed from: b */
        ViewGroup f1756b;

        /* renamed from: c */
        int f1757c;

        /* renamed from: d */
        View f1758d;

        /* renamed from: e */
        AbstractC0287d f1759e;

        C0285b() {
        }
    }

    /* compiled from: AsyncLayoutInflater.java */
    /* renamed from: androidx.asynclayoutinflater.a.a$a */
    /* loaded from: classes.dex */
    private static class C0284a extends LayoutInflater {

        /* renamed from: a */
        private static final String[] f1754a = {"android.widget.", "android.webkit.", "android.app."};

        C0284a(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new C0284a(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            View createView;
            for (String str2 : f1754a) {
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
    private static class C0286c extends Thread {

        /* renamed from: a */
        private static final C0286c f1760a = new C0286c();

        /* renamed from: b */
        private ArrayBlockingQueue<C0285b> f1761b = new ArrayBlockingQueue<>(10);

        /* renamed from: c */
        private C0534h.C0537c<C0285b> f1762c = new C0534h.C0537c<>(10);

        private C0286c() {
        }

        static {
            f1760a.start();
        }

        /* renamed from: a */
        public static C0286c m42320a() {
            return f1760a;
        }

        /* renamed from: b */
        public void m42318b() {
            try {
                C0285b take = this.f1761b.take();
                try {
                    take.f1758d = take.f1755a.f1749a.inflate(take.f1757c, take.f1756b, false);
                } catch (RuntimeException e) {
                    Log.w(AsyncLayoutInflater.f1748d, "Failed to inflate resource in the background! Retrying on the UI thread", e);
                }
                Message.obtain(take.f1755a.f1750b, 0, take).sendToTarget();
            } catch (InterruptedException e2) {
                Log.w(AsyncLayoutInflater.f1748d, e2);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                m42318b();
            }
        }

        /* renamed from: c */
        public C0285b m42316c() {
            C0285b a = this.f1762c.mo27369a();
            return a == null ? new C0285b() : a;
        }

        /* renamed from: a */
        public void m42319a(C0285b bVar) {
            bVar.f1759e = null;
            bVar.f1755a = null;
            bVar.f1756b = null;
            bVar.f1757c = 0;
            bVar.f1758d = null;
            this.f1762c.mo27368a(bVar);
        }

        /* renamed from: b */
        public void m42317b(C0285b bVar) {
            try {
                this.f1761b.put(bVar);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to enqueue async inflate request", e);
            }
        }
    }
}
