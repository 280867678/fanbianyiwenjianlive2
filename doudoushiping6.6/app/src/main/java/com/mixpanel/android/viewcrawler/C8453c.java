package com.mixpanel.android.viewcrawler;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.mixpanel.android.viewcrawler.c */
/* loaded from: classes3.dex */
public class C8453c extends C8464h<Activity> {

    /* renamed from: d */
    private static final String f27293d = "MixpanelAPI.EditState";

    /* renamed from: a */
    private final Handler f27294a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private final Map<String, List<AbstractC8480l>> f27295b = new HashMap();

    /* renamed from: c */
    private final Set<ViewTreeObserver$OnGlobalLayoutListenerC8455a> f27296c = new HashSet();

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo42322b(Activity activity) {
        super.mo42322b((C8453c) activity);
        m42341c();
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    public void mo42324a(Activity activity) {
        super.mo42324a((C8453c) activity);
    }

    /* renamed from: a */
    public void m42343a(Map<String, List<AbstractC8480l>> map) {
        synchronized (this.f27296c) {
            for (ViewTreeObserver$OnGlobalLayoutListenerC8455a aVar : this.f27296c) {
                aVar.m42339a();
            }
            this.f27296c.clear();
        }
        synchronized (this.f27295b) {
            this.f27295b.clear();
            this.f27295b.putAll(map);
        }
        m42341c();
    }

    /* renamed from: c */
    private void m42341c() {
        if (Thread.currentThread() == this.f27294a.getLooper().getThread()) {
            m42340d();
        } else {
            this.f27294a.post(new Runnable() { // from class: com.mixpanel.android.viewcrawler.c.1
                @Override // java.lang.Runnable
                public void run() {
                    C8453c.this.m42340d();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m42340d() {
        List<AbstractC8480l> list;
        List<AbstractC8480l> list2;
        for (Activity activity : m42325a()) {
            String canonicalName = activity.getClass().getCanonicalName();
            View rootView = activity.getWindow().getDecorView().getRootView();
            synchronized (this.f27295b) {
                list = this.f27295b.get(canonicalName);
                list2 = this.f27295b.get(null);
            }
            if (list != null) {
                m42345a(rootView, list);
            }
            if (list2 != null) {
                m42345a(rootView, list2);
            }
        }
    }

    /* renamed from: a */
    private void m42345a(View view, List<AbstractC8480l> list) {
        synchronized (this.f27296c) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f27296c.add(new ViewTreeObserver$OnGlobalLayoutListenerC8455a(view, list.get(i), this.f27294a));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.c$a */
    /* loaded from: classes3.dex */
    public static class ViewTreeObserver$OnGlobalLayoutListenerC8455a implements ViewTreeObserver.OnGlobalLayoutListener, Runnable {

        /* renamed from: c */
        private final WeakReference<View> f27300c;

        /* renamed from: d */
        private final AbstractC8480l f27301d;

        /* renamed from: e */
        private final Handler f27302e;

        /* renamed from: b */
        private boolean f27299b = true;

        /* renamed from: a */
        private volatile boolean f27298a = false;

        public ViewTreeObserver$OnGlobalLayoutListenerC8455a(View view, AbstractC8480l lVar, Handler handler) {
            this.f27301d = lVar;
            this.f27300c = new WeakReference<>(view);
            this.f27302e = handler;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
            }
            run();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            run();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f27299b) {
                View view = this.f27300c.get();
                if (view == null || this.f27298a) {
                    m42338b();
                    return;
                }
                this.f27301d.mo42238b(view);
                this.f27302e.removeCallbacks(this);
                this.f27302e.postDelayed(this, 1000L);
            }
        }

        /* renamed from: a */
        public void m42339a() {
            this.f27298a = true;
            this.f27302e.post(this);
        }

        /* renamed from: b */
        private void m42338b() {
            if (this.f27299b) {
                View view = this.f27300c.get();
                if (view != null) {
                    ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeGlobalOnLayoutListener(this);
                    }
                }
                this.f27301d.mo42240a();
            }
            this.f27299b = false;
        }
    }
}
