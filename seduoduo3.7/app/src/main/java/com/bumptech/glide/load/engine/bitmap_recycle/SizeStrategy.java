package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.Util;
import java.util.NavigableMap;

/* loaded from: classes.dex */
public final class SizeStrategy implements LruPoolStrategy {

    /* renamed from: a */
    public final KeyPool f11729a = new KeyPool();

    /* renamed from: b */
    public final GroupedLinkedMap<Key, Bitmap> f11730b = new GroupedLinkedMap<>();

    /* renamed from: c */
    public final NavigableMap<Integer, Integer> f11731c = new PrettyPrintTreeMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class Key implements Poolable {

        /* renamed from: a */
        public final KeyPool f11732a;

        /* renamed from: b */
        public int f11733b;

        public Key(KeyPool keyPool) {
            this.f11732a = keyPool;
        }

        /* renamed from: a */
        public void m32748a(int i) {
            this.f11733b = i;
        }

        public boolean equals(Object obj) {
            return (obj instanceof Key) && this.f11733b == ((Key) obj).f11733b;
        }

        public int hashCode() {
            return this.f11733b;
        }

        public String toString() {
            return SizeStrategy.m32757a(this.f11733b);
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        /* renamed from: a */
        public void mo32749a() {
            this.f11732a.m32813a((KeyPool) this);
        }
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    static class KeyPool extends BaseKeyPool<Key> {
        /* renamed from: a */
        public Key m32746a(int i) {
            Key key = (Key) super.m32812b();
            key.m32748a(i);
            return key;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Key mo32747a() {
            return new Key(this);
        }
    }

    /* renamed from: d */
    public static String m32750d(Bitmap bitmap) {
        return m32757a(Util.m32069a(bitmap));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: a */
    public void mo32755a(Bitmap bitmap) {
        Key a = this.f11729a.m32746a(Util.m32069a(bitmap));
        this.f11730b.m32807a(a, bitmap);
        Integer num = (Integer) this.f11731c.get(Integer.valueOf(a.f11733b));
        NavigableMap<Integer, Integer> navigableMap = this.f11731c;
        Integer valueOf = Integer.valueOf(a.f11733b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        navigableMap.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: b */
    public String mo32752b(Bitmap bitmap) {
        return m32750d(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: c */
    public int mo32751c(Bitmap bitmap) {
        return Util.m32069a(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    @Nullable
    public Bitmap removeLast() {
        Bitmap a = this.f11730b.m32810a();
        if (a != null) {
            m32754a(Integer.valueOf(Util.m32069a(a)));
        }
        return a;
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f11730b + "\n  SortedSizes" + this.f11731c;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: b */
    public String mo32753b(int i, int i2, Bitmap.Config config) {
        return m32757a(Util.m32071a(i, i2, config));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo32756a(int i, int i2, Bitmap.Config config) {
        int a = Util.m32071a(i, i2, config);
        Key a2 = this.f11729a.m32746a(a);
        Integer ceilingKey = this.f11731c.ceilingKey(Integer.valueOf(a));
        if (!(ceilingKey == null || ceilingKey.intValue() == a || ceilingKey.intValue() > a * 8)) {
            this.f11729a.m32813a((KeyPool) a2);
            a2 = this.f11729a.m32746a(ceilingKey.intValue());
        }
        Bitmap a3 = this.f11730b.m32808a((GroupedLinkedMap<Key, Bitmap>) a2);
        if (a3 != null) {
            a3.reconfigure(i, i2, config);
            m32754a(ceilingKey);
        }
        return a3;
    }

    /* renamed from: a */
    public final void m32754a(Integer num) {
        Integer num2 = (Integer) this.f11731c.get(num);
        if (num2.intValue() == 1) {
            this.f11731c.remove(num);
        } else {
            this.f11731c.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    /* renamed from: a */
    public static String m32757a(int i) {
        return "[" + i + "]";
    }
}
