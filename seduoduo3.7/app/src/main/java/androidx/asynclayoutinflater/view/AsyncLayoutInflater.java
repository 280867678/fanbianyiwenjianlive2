package androidx.asynclayoutinflater.view;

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
import androidx.core.util.Pools;
import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: classes.dex */
public final class AsyncLayoutInflater {

    /* renamed from: a */
    public LayoutInflater f1470a;

    /* renamed from: b */
    public Handler f1471b;

    /* renamed from: c */
    public InflateThread f1472c;

    /* renamed from: androidx.asynclayoutinflater.view.AsyncLayoutInflater$1 */
    /* loaded from: classes.dex */
    public class C01861 implements Handler.Callback {
        public final /* synthetic */ AsyncLayoutInflater this$0;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            InflateRequest inflateRequest = (InflateRequest) message.obj;
            if (inflateRequest.f1477d == null) {
                inflateRequest.f1477d = this.this$0.f1470a.inflate(inflateRequest.f1476c, inflateRequest.f1475b, false);
            }
            inflateRequest.f1478e.m41546a(inflateRequest.f1477d, inflateRequest.f1476c, inflateRequest.f1475b);
            this.this$0.f1472c.m41547a(inflateRequest);
            return true;
        }
    }

    /* loaded from: classes.dex */
    private static class BasicInflater extends LayoutInflater {

        /* renamed from: a */
        public static final String[] f1473a = {"android.widget.", "android.webkit.", "android.app."};

        public BasicInflater(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new BasicInflater(context);
        }

        @Override // android.view.LayoutInflater
        public View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            View createView;
            for (String str2 : f1473a) {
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
    /* loaded from: classes.dex */
    public static class InflateRequest {

        /* renamed from: a */
        public AsyncLayoutInflater f1474a;

        /* renamed from: b */
        public ViewGroup f1475b;

        /* renamed from: c */
        public int f1476c;

        /* renamed from: d */
        public View f1477d;

        /* renamed from: e */
        public OnInflateFinishedListener f1478e;
    }

    /* loaded from: classes.dex */
    public interface OnInflateFinishedListener {
        /* renamed from: a */
        void m41546a(@NonNull View view, @LayoutRes int i, @Nullable ViewGroup viewGroup);
    }

    /* loaded from: classes.dex */
    private static class InflateThread extends Thread {

        /* renamed from: a */
        public static final InflateThread f1479a = new InflateThread();

        /* renamed from: b */
        public ArrayBlockingQueue<InflateRequest> f1480b = new ArrayBlockingQueue<>(10);

        /* renamed from: c */
        public Pools.SynchronizedPool<InflateRequest> f1481c = new Pools.SynchronizedPool<>(10);

        static {
            f1479a.start();
        }

        /* renamed from: a */
        public void m41548a() {
            try {
                InflateRequest take = this.f1480b.take();
                try {
                    take.f1477d = take.f1474a.f1470a.inflate(take.f1476c, take.f1475b, false);
                } catch (RuntimeException e) {
                    Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e);
                }
                Message.obtain(take.f1474a.f1471b, 0, take).sendToTarget();
            } catch (InterruptedException e2) {
                Log.w("AsyncLayoutInflater", e2);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                m41548a();
            }
        }

        /* renamed from: a */
        public void m41547a(InflateRequest inflateRequest) {
            inflateRequest.f1478e = null;
            inflateRequest.f1474a = null;
            inflateRequest.f1475b = null;
            inflateRequest.f1476c = 0;
            inflateRequest.f1477d = null;
            this.f1481c.mo32038a(inflateRequest);
        }
    }
}
