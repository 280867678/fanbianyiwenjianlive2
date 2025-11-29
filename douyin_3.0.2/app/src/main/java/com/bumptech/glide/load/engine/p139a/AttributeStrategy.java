package com.bumptech.glide.load.engine.p139a;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C1996l;

/* renamed from: com.bumptech.glide.load.engine.a.c */
/* loaded from: classes.dex */
class AttributeStrategy implements LruPoolStrategy {

    /* renamed from: a */
    private final C1844b f11683a = new C1844b();

    /* renamed from: b */
    private final GroupedLinkedMap<C1843a, Bitmap> f11684b = new GroupedLinkedMap<>();

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: a */
    public void mo25040a(Bitmap bitmap) {
        this.f11684b.m25108a(this.f11683a.m25116a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: a */
    public Bitmap mo25041a(int i, int i2, Bitmap.Config config) {
        return this.f11684b.m25109a((GroupedLinkedMap<C1843a, Bitmap>) this.f11683a.m25116a(i, i2, config));
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: a */
    public Bitmap mo25043a() {
        return this.f11684b.m25111a();
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: b */
    public String mo25037b(Bitmap bitmap) {
        return m25119d(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: b */
    public String mo25038b(int i, int i2, Bitmap.Config config) {
        return m25120c(i, i2, config);
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: c */
    public int mo25036c(Bitmap bitmap) {
        return C1996l.m24166b(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f11684b;
    }

    /* renamed from: d */
    private static String m25119d(Bitmap bitmap) {
        return m25120c(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    /* renamed from: c */
    static String m25120c(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    /* compiled from: AttributeStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.c$b */
    /* loaded from: classes.dex */
    static class C1844b extends BaseKeyPool<C1843a> {
        C1844b() {
        }

        /* renamed from: a */
        C1843a m25116a(int i, int i2, Bitmap.Config config) {
            C1843a c = m25114c();
            c.m25118a(i, i2, config);
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C1843a mo25030b() {
            return new C1843a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AttributeStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.c$a */
    /* loaded from: classes.dex */
    public static class C1843a implements Poolable {

        /* renamed from: a */
        private final C1844b f11685a;

        /* renamed from: b */
        private int f11686b;

        /* renamed from: c */
        private int f11687c;

        /* renamed from: d */
        private Bitmap.Config f11688d;

        public C1843a(C1844b bVar) {
            this.f11685a = bVar;
        }

        /* renamed from: a */
        public void m25118a(int i, int i2, Bitmap.Config config) {
            this.f11686b = i;
            this.f11687c = i2;
            this.f11688d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1843a)) {
                return false;
            }
            C1843a aVar = (C1843a) obj;
            return this.f11686b == aVar.f11686b && this.f11687c == aVar.f11687c && this.f11688d == aVar.f11688d;
        }

        public int hashCode() {
            int i = ((this.f11686b * 31) + this.f11687c) * 31;
            Bitmap.Config config = this.f11688d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return AttributeStrategy.m25120c(this.f11686b, this.f11687c, this.f11688d);
        }

        @Override // com.bumptech.glide.load.engine.p139a.Poolable
        /* renamed from: a */
        public void mo25034a() {
            this.f11685a.m25115a(this);
        }
    }
}
