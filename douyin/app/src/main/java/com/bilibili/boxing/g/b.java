package com.bilibili.boxing.g;

import android.content.ContentResolver;
import androidx.annotation.NonNull;
import com.bilibili.boxing.g.d.b.c;
import com.bilibili.boxing.model.config.BoxingConfig;

/* compiled from: BoxingManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static final b f3359b = new b();

    /* renamed from: a  reason: collision with root package name */
    private BoxingConfig f3360a;

    /* compiled from: BoxingManager.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ com.bilibili.boxing.g.d.a o0;
        final /* synthetic */ ContentResolver p0;
        final /* synthetic */ int q0;
        final /* synthetic */ String r0;
        final /* synthetic */ com.bilibili.boxing.g.c.b s0;

        a(com.bilibili.boxing.g.d.a aVar, ContentResolver contentResolver, int i, String str, com.bilibili.boxing.g.c.b bVar) {
            this.o0 = aVar;
            this.p0 = contentResolver;
            this.q0 = i;
            this.r0 = str;
            this.s0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.a(this.p0, this.q0, this.r0, this.s0);
        }
    }

    /* compiled from: BoxingManager.java */
    /* renamed from: com.bilibili.boxing.g.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0125b implements Runnable {
        final /* synthetic */ ContentResolver o0;
        final /* synthetic */ com.bilibili.boxing.g.c.a p0;

        RunnableC0125b(ContentResolver contentResolver, com.bilibili.boxing.g.c.a aVar) {
            this.o0 = contentResolver;
            this.p0 = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            new com.bilibili.boxing.g.d.b.a().a(this.o0, this.p0);
        }
    }

    private b() {
    }

    public static b b() {
        return f3359b;
    }

    public void a(BoxingConfig boxingConfig) {
        this.f3360a = boxingConfig;
    }

    public BoxingConfig a() {
        return this.f3360a;
    }

    public void a(@NonNull ContentResolver contentResolver, int i, String str, @NonNull com.bilibili.boxing.g.c.b bVar) {
        com.bilibili.boxing.utils.a.c().b(new a(this.f3360a.u() ? new c(this.f3360a) : new com.bilibili.boxing.g.d.b.b(), contentResolver, i, str, bVar));
    }

    public void a(@NonNull ContentResolver contentResolver, @NonNull com.bilibili.boxing.g.c.a aVar) {
        com.bilibili.boxing.utils.a.c().b(new RunnableC0125b(contentResolver, aVar));
    }
}
