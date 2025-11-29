package com.bumptech.glide.load.engine.p146a;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C2281l;

/* renamed from: com.bumptech.glide.load.engine.a.c */
/* loaded from: classes.dex */
class AttributeStrategy implements LruPoolStrategy {

    /* renamed from: a */
    private final C2129b f13427a = new C2129b();

    /* renamed from: b */
    private final GroupedLinkedMap<C2128a, Bitmap> f13428b = new GroupedLinkedMap<>();

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: a */
    public void mo28173a(Bitmap bitmap) {
        this.f13428b.m28241a(this.f13427a.m28249a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: a */
    public Bitmap mo28174a(int i, int i2, Bitmap.Config config) {
        return this.f13428b.m28242a((GroupedLinkedMap<C2128a, Bitmap>) this.f13427a.m28249a(i, i2, config));
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: a */
    public Bitmap mo28176a() {
        return this.f13428b.m28244a();
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: b */
    public String mo28170b(Bitmap bitmap) {
        return m28252d(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: b */
    public String mo28171b(int i, int i2, Bitmap.Config config) {
        return m28253c(i, i2, config);
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: c */
    public int mo28169c(Bitmap bitmap) {
        return C2281l.m27299b(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f13428b;
    }

    /* renamed from: d */
    private static String m28252d(Bitmap bitmap) {
        return m28253c(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    /* renamed from: c */
    static String m28253c(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    /* compiled from: AttributeStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.c$b */
    /* loaded from: classes.dex */
    static class C2129b extends BaseKeyPool<C2128a> {
        C2129b() {
        }

        /* renamed from: a */
        C2128a m28249a(int i, int i2, Bitmap.Config config) {
            C2128a c = m28247c();
            c.m28251a(i, i2, config);
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C2128a mo28163b() {
            return new C2128a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AttributeStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.c$a */
    /* loaded from: classes.dex */
    public static class C2128a implements Poolable {

        /* renamed from: a */
        private final C2129b f13429a;

        /* renamed from: b */
        private int f13430b;

        /* renamed from: c */
        private int f13431c;

        /* renamed from: d */
        private Bitmap.Config f13432d;

        public C2128a(C2129b bVar) {
            this.f13429a = bVar;
        }

        /* renamed from: a */
        public void m28251a(int i, int i2, Bitmap.Config config) {
            this.f13430b = i;
            this.f13431c = i2;
            this.f13432d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2128a)) {
                return false;
            }
            C2128a aVar = (C2128a) obj;
            return this.f13430b == aVar.f13430b && this.f13431c == aVar.f13431c && this.f13432d == aVar.f13432d;
        }

        public int hashCode() {
            int i = ((this.f13430b * 31) + this.f13431c) * 31;
            Bitmap.Config config = this.f13432d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return AttributeStrategy.m28253c(this.f13430b, this.f13431c, this.f13432d);
        }

        @Override // com.bumptech.glide.load.engine.p146a.Poolable
        /* renamed from: a */
        public void mo28167a() {
            this.f13429a.m28248a(this);
        }
    }
}
