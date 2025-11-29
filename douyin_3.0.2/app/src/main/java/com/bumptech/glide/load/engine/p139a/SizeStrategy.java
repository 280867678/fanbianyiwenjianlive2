package com.bumptech.glide.load.engine.p139a;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C1996l;
import java.util.NavigableMap;

@RequiresApi(19)
/* renamed from: com.bumptech.glide.load.engine.a.p */
/* loaded from: classes.dex */
final class SizeStrategy implements LruPoolStrategy {

    /* renamed from: a */
    private static final int f11737a = 8;

    /* renamed from: b */
    private final C1855b f11738b = new C1855b();

    /* renamed from: c */
    private final GroupedLinkedMap<C1854a, Bitmap> f11739c = new GroupedLinkedMap<>();

    /* renamed from: d */
    private final NavigableMap<Integer, Integer> f11740d = new PrettyPrintTreeMap();

    SizeStrategy() {
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: a */
    public void mo25040a(Bitmap bitmap) {
        C1854a a = this.f11738b.m25031a(C1996l.m24166b(bitmap));
        this.f11739c.m25108a(a, bitmap);
        Integer num = (Integer) this.f11740d.get(Integer.valueOf(a.f11741a));
        NavigableMap<Integer, Integer> navigableMap = this.f11740d;
        Integer valueOf = Integer.valueOf(a.f11741a);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        navigableMap.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo25041a(int i, int i2, Bitmap.Config config) {
        int a = C1996l.m24179a(i, i2, config);
        C1854a a2 = this.f11738b.m25031a(a);
        Integer ceilingKey = this.f11740d.ceilingKey(Integer.valueOf(a));
        if (!(ceilingKey == null || ceilingKey.intValue() == a || ceilingKey.intValue() > a * 8)) {
            this.f11738b.m25115a((C1855b) a2);
            a2 = this.f11738b.m25031a(ceilingKey.intValue());
        }
        Bitmap a3 = this.f11739c.m25109a((GroupedLinkedMap<C1854a, Bitmap>) a2);
        if (a3 != null) {
            a3.reconfigure(i, i2, config);
            m25039a(ceilingKey);
        }
        return a3;
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo25043a() {
        Bitmap a = this.f11739c.m25111a();
        if (a != null) {
            m25039a(Integer.valueOf(C1996l.m24166b(a)));
        }
        return a;
    }

    /* renamed from: a */
    private void m25039a(Integer num) {
        Integer num2 = (Integer) this.f11740d.get(num);
        if (num2.intValue() == 1) {
            this.f11740d.remove(num);
        } else {
            this.f11740d.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: b */
    public String mo25037b(Bitmap bitmap) {
        return m25035d(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: b */
    public String mo25038b(int i, int i2, Bitmap.Config config) {
        return m25042a(C1996l.m24179a(i, i2, config));
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: c */
    public int mo25036c(Bitmap bitmap) {
        return C1996l.m24166b(bitmap);
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f11739c + "\n  SortedSizes" + this.f11740d;
    }

    /* renamed from: d */
    private static String m25035d(Bitmap bitmap) {
        return m25042a(C1996l.m24166b(bitmap));
    }

    /* renamed from: a */
    static String m25042a(int i) {
        return "[" + i + "]";
    }

    /* compiled from: SizeStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.p$b */
    /* loaded from: classes.dex */
    static class C1855b extends BaseKeyPool<C1854a> {
        C1855b() {
        }

        /* renamed from: a */
        public C1854a m25031a(int i) {
            C1854a aVar = (C1854a) super.m25114c();
            aVar.m25033a(i);
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C1854a mo25030b() {
            return new C1854a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.p$a */
    /* loaded from: classes.dex */
    public static final class C1854a implements Poolable {

        /* renamed from: a */
        int f11741a;

        /* renamed from: b */
        private final C1855b f11742b;

        C1854a(C1855b bVar) {
            this.f11742b = bVar;
        }

        /* renamed from: a */
        public void m25033a(int i) {
            this.f11741a = i;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C1854a) && this.f11741a == ((C1854a) obj).f11741a;
        }

        public int hashCode() {
            return this.f11741a;
        }

        public String toString() {
            return SizeStrategy.m25042a(this.f11741a);
        }

        @Override // com.bumptech.glide.load.engine.p139a.Poolable
        /* renamed from: a */
        public void mo25034a() {
            this.f11742b.m25115a((C1855b) this);
        }
    }
}
