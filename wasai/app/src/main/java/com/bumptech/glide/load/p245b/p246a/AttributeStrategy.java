package com.bumptech.glide.load.p245b.p246a;

import android.graphics.Bitmap;
import com.bumptech.glide.p241g.C2726k;

/* renamed from: com.bumptech.glide.load.b.a.c */
/* loaded from: classes.dex */
class AttributeStrategy implements LruPoolStrategy {

    /* renamed from: a */
    private final C2752b f13774a = new C2752b();

    /* renamed from: b */
    private final GroupedLinkedMap<C2751a, Bitmap> f13775b = new GroupedLinkedMap<>();

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: a */
    public void mo10999a(Bitmap bitmap) {
        this.f13775b.m11053a(this.f13774a.m11061a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: a */
    public Bitmap mo11002a(int i, int i2, Bitmap.Config config) {
        return this.f13775b.m11054a((GroupedLinkedMap<C2751a, Bitmap>) this.f13774a.m11061a(i, i2, config));
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: a */
    public Bitmap mo11003a() {
        return this.f13775b.m11056a();
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: b */
    public String mo10994b(Bitmap bitmap) {
        return m11064d(bitmap);
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: b */
    public String mo10997b(int i, int i2, Bitmap.Config config) {
        return m11065c(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: c */
    public int mo10993c(Bitmap bitmap) {
        return C2726k.m11202a(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f13775b;
    }

    /* renamed from: d */
    private static String m11064d(Bitmap bitmap) {
        return m11065c(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    /* renamed from: c */
    static String m11065c(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    /* compiled from: AttributeStrategy.java */
    /* renamed from: com.bumptech.glide.load.b.a.c$b */
    /* loaded from: classes.dex */
    static class C2752b extends BaseKeyPool<C2751a> {
        C2752b() {
        }

        /* renamed from: a */
        C2751a m11061a(int i, int i2, Bitmap.Config config) {
            C2751a c = m11059c();
            c.m11063a(i, i2, config);
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C2751a mo10988b() {
            return new C2751a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AttributeStrategy.java */
    /* renamed from: com.bumptech.glide.load.b.a.c$a */
    /* loaded from: classes.dex */
    public static class C2751a implements Poolable {

        /* renamed from: a */
        private final C2752b f13776a;

        /* renamed from: b */
        private int f13777b;

        /* renamed from: c */
        private int f13778c;

        /* renamed from: d */
        private Bitmap.Config f13779d;

        public C2751a(C2752b bVar) {
            this.f13776a = bVar;
        }

        /* renamed from: a */
        public void m11063a(int i, int i2, Bitmap.Config config) {
            this.f13777b = i;
            this.f13778c = i2;
            this.f13779d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2751a)) {
                return false;
            }
            C2751a aVar = (C2751a) obj;
            return this.f13777b == aVar.f13777b && this.f13778c == aVar.f13778c && this.f13779d == aVar.f13779d;
        }

        public int hashCode() {
            int i = ((this.f13777b * 31) + this.f13778c) * 31;
            Bitmap.Config config = this.f13779d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return AttributeStrategy.m11065c(this.f13777b, this.f13778c, this.f13779d);
        }

        @Override // com.bumptech.glide.load.p245b.p246a.Poolable
        /* renamed from: a */
        public void mo10992a() {
            this.f13776a.m11060a(this);
        }
    }
}
