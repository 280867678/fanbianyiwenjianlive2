package androidx.asynclayoutinflater.a;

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
import androidx.core.i.h;
import java.util.concurrent.ArrayBlockingQueue;

/* compiled from: AsyncLayoutInflater.java */
/* loaded from: classes.dex */
public final class a {
    private static final String e = "AsyncLayoutInflater";

    /* renamed from: a  reason: collision with root package name */
    LayoutInflater f310a;

    /* renamed from: d  reason: collision with root package name */
    private Handler.Callback f313d = new C0006a();

    /* renamed from: b  reason: collision with root package name */
    Handler f311b = new Handler(this.f313d);

    /* renamed from: c  reason: collision with root package name */
    d f312c = d.c();

    /* compiled from: AsyncLayoutInflater.java */
    /* renamed from: androidx.asynclayoutinflater.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0006a implements Handler.Callback {
        C0006a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.f318d == null) {
                cVar.f318d = a.this.f310a.inflate(cVar.f317c, cVar.f316b, false);
            }
            cVar.e.a(cVar.f318d, cVar.f317c, cVar.f316b);
            a.this.f312c.b(cVar);
            return true;
        }
    }

    /* compiled from: AsyncLayoutInflater.java */
    /* loaded from: classes.dex */
    private static class b extends LayoutInflater {

        /* renamed from: a  reason: collision with root package name */
        private static final String[] f314a = {"android.widget.", "android.webkit.", "android.app."};

        b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            View createView;
            for (String str2 : f314a) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncLayoutInflater.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        a f315a;

        /* renamed from: b  reason: collision with root package name */
        ViewGroup f316b;

        /* renamed from: c  reason: collision with root package name */
        int f317c;

        /* renamed from: d  reason: collision with root package name */
        View f318d;
        e e;

        c() {
        }
    }

    /* compiled from: AsyncLayoutInflater.java */
    /* loaded from: classes.dex */
    public interface e {
        void a(@NonNull View view, @LayoutRes int i, @Nullable ViewGroup viewGroup);
    }

    public a(@NonNull Context context) {
        this.f310a = new b(context);
    }

    @UiThread
    public void a(@LayoutRes int i, @Nullable ViewGroup viewGroup, @NonNull e eVar) {
        if (eVar != null) {
            c a2 = this.f312c.a();
            a2.f315a = this;
            a2.f317c = i;
            a2.f316b = viewGroup;
            a2.e = eVar;
            this.f312c.a(a2);
            return;
        }
        throw new NullPointerException("callback argument may not be null!");
    }

    /* compiled from: AsyncLayoutInflater.java */
    /* loaded from: classes.dex */
    private static class d extends Thread {
        private static final d q0 = new d();
        private ArrayBlockingQueue<c> o0 = new ArrayBlockingQueue<>(10);
        private h.c<c> p0 = new h.c<>(10);

        static {
            q0.start();
        }

        private d() {
        }

        public static d c() {
            return q0;
        }

        public c a() {
            c a2 = this.p0.a();
            return a2 == null ? new c() : a2;
        }

        public void b() {
            try {
                c take = this.o0.take();
                try {
                    take.f318d = take.f315a.f310a.inflate(take.f317c, take.f316b, false);
                } catch (RuntimeException e) {
                    Log.w(a.e, "Failed to inflate resource in the background! Retrying on the UI thread", e);
                }
                Message.obtain(take.f315a.f311b, 0, take).sendToTarget();
            } catch (InterruptedException e2) {
                Log.w(a.e, e2);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                b();
            }
        }

        public void a(c cVar) {
            try {
                this.o0.put(cVar);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to enqueue async inflate request", e);
            }
        }

        public void b(c cVar) {
            cVar.e = null;
            cVar.f315a = null;
            cVar.f316b = null;
            cVar.f317c = 0;
            cVar.f318d = null;
            this.p0.a(cVar);
        }
    }
}
