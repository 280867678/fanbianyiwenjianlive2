package com.bumptech.glide.load.engine.p146a;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C2281l;
import java.util.NavigableMap;

@RequiresApi(19)
/* renamed from: com.bumptech.glide.load.engine.a.p */
/* loaded from: classes.dex */
final class SizeStrategy implements LruPoolStrategy {

    /* renamed from: a */
    private static final int f13481a = 8;

    /* renamed from: b */
    private final C2140b f13482b = new C2140b();

    /* renamed from: c */
    private final GroupedLinkedMap<C2139a, Bitmap> f13483c = new GroupedLinkedMap<>();

    /* renamed from: d */
    private final NavigableMap<Integer, Integer> f13484d = new PrettyPrintTreeMap();

    SizeStrategy() {
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: a */
    public void mo28173a(Bitmap bitmap) {
        C2139a a = this.f13482b.m28164a(C2281l.m27299b(bitmap));
        this.f13483c.m28241a(a, bitmap);
        Integer num = (Integer) this.f13484d.get(Integer.valueOf(a.f13485a));
        NavigableMap<Integer, Integer> navigableMap = this.f13484d;
        Integer valueOf = Integer.valueOf(a.f13485a);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        navigableMap.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo28174a(int i, int i2, Bitmap.Config config) {
        int a = C2281l.m27312a(i, i2, config);
        C2139a a2 = this.f13482b.m28164a(a);
        Integer ceilingKey = this.f13484d.ceilingKey(Integer.valueOf(a));
        if (!(ceilingKey == null || ceilingKey.intValue() == a || ceilingKey.intValue() > a * 8)) {
            this.f13482b.m28248a((C2140b) a2);
            a2 = this.f13482b.m28164a(ceilingKey.intValue());
        }
        Bitmap a3 = this.f13483c.m28242a((GroupedLinkedMap<C2139a, Bitmap>) a2);
        if (a3 != null) {
            a3.reconfigure(i, i2, config);
            m28172a(ceilingKey);
        }
        return a3;
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo28176a() {
        Bitmap a = this.f13483c.m28244a();
        if (a != null) {
            m28172a(Integer.valueOf(C2281l.m27299b(a)));
        }
        return a;
    }

    /* renamed from: a */
    private void m28172a(Integer num) {
        Integer num2 = (Integer) this.f13484d.get(num);
        if (num2.intValue() == 1) {
            this.f13484d.remove(num);
        } else {
            this.f13484d.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: b */
    public String mo28170b(Bitmap bitmap) {
        return m28168d(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: b */
    public String mo28171b(int i, int i2, Bitmap.Config config) {
        return m28175a(C2281l.m27312a(i, i2, config));
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: c */
    public int mo28169c(Bitmap bitmap) {
        return C2281l.m27299b(bitmap);
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f13483c + "\n  SortedSizes" + this.f13484d;
    }

    /* renamed from: d */
    private static String m28168d(Bitmap bitmap) {
        return m28175a(C2281l.m27299b(bitmap));
    }

    /* renamed from: a */
    static String m28175a(int i) {
        return "[" + i + "]";
    }

    /* compiled from: SizeStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.p$b */
    /* loaded from: classes.dex */
    static class C2140b extends BaseKeyPool<C2139a> {
        C2140b() {
        }

        /* renamed from: a */
        public C2139a m28164a(int i) {
            C2139a aVar = (C2139a) super.m28247c();
            aVar.m28166a(i);
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C2139a mo28163b() {
            return new C2139a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.p$a */
    /* loaded from: classes.dex */
    public static final class C2139a implements Poolable {

        /* renamed from: a */
        int f13485a;

        /* renamed from: b */
        private final C2140b f13486b;

        C2139a(C2140b bVar) {
            this.f13486b = bVar;
        }

        /* renamed from: a */
        public void m28166a(int i) {
            this.f13485a = i;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C2139a) && this.f13485a == ((C2139a) obj).f13485a;
        }

        public int hashCode() {
            return this.f13485a;
        }

        public String toString() {
            return SizeStrategy.m28175a(this.f13485a);
        }

        @Override // com.bumptech.glide.load.engine.p146a.Poolable
        /* renamed from: a */
        public void mo28167a() {
            this.f13486b.m28248a((C2140b) this);
        }
    }
}
