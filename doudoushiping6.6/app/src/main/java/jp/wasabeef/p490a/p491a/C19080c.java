package jp.wasabeef.p490a.p491a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: jp.wasabeef.a.a.c */
/* loaded from: classes.dex */
public class C19080c {

    /* renamed from: f */
    private static ExecutorService f59625f = Executors.newCachedThreadPool();

    /* renamed from: a */
    private Resources f59626a;

    /* renamed from: b */
    private WeakReference<Context> f59627b;

    /* renamed from: c */
    private C19079b f59628c;

    /* renamed from: d */
    private Bitmap f59629d;

    /* renamed from: e */
    private AbstractC19083a f59630e;

    /* renamed from: jp.wasabeef.a.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC19083a {
        /* renamed from: a */
        void mo14618a(BitmapDrawable bitmapDrawable);
    }

    public C19080c(View view, C19079b bVar, AbstractC19083a aVar) {
        this.f59626a = view.getResources();
        this.f59628c = bVar;
        this.f59630e = aVar;
        this.f59627b = new WeakReference<>(view.getContext());
        view.setDrawingCacheEnabled(true);
        view.destroyDrawingCache();
        view.setDrawingCacheQuality(524288);
        this.f59629d = view.getDrawingCache();
    }

    public C19080c(Context context, Bitmap bitmap, C19079b bVar, AbstractC19083a aVar) {
        this.f59626a = context.getResources();
        this.f59628c = bVar;
        this.f59630e = aVar;
        this.f59627b = new WeakReference<>(context);
        this.f59629d = bitmap;
    }

    /* renamed from: a */
    public void m14626a() {
        f59625f.execute(new Runnable() { // from class: jp.wasabeef.a.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                final BitmapDrawable bitmapDrawable = new BitmapDrawable(C19080c.this.f59626a, C19078a.m14644a((Context) C19080c.this.f59627b.get(), C19080c.this.f59629d, C19080c.this.f59628c));
                if (C19080c.this.f59630e != null) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: jp.wasabeef.a.a.c.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C19080c.this.f59630e.mo14618a(bitmapDrawable);
                        }
                    });
                }
            }
        });
    }
}
