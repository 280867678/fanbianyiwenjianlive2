package com.niming.framework.b;

import android.view.View;

/* compiled from: ClickUtils.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final int f8247a = 500;

    /* renamed from: b  reason: collision with root package name */
    private static long f8248b;

    /* renamed from: c  reason: collision with root package name */
    private static final b f8249c = new b();

    /* compiled from: ClickUtils.java */
    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        final /* synthetic */ AbstractC0287b o0;

        a(AbstractC0287b bVar) {
            this.o0 = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!b.this.a()) {
                this.o0.a(view);
            }
        }
    }

    /* compiled from: ClickUtils.java */
    /* renamed from: com.niming.framework.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0287b {
        void a(View view);
    }

    public static b b() {
        return f8249c;
    }

    public static void c() {
        f8248b = 0L;
    }

    public synchronized boolean a() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        z = currentTimeMillis - f8248b <= 500;
        f8248b = currentTimeMillis;
        return z;
    }

    public void a(View view, AbstractC0287b bVar) {
        view.setOnClickListener(new a(bVar));
    }
}
