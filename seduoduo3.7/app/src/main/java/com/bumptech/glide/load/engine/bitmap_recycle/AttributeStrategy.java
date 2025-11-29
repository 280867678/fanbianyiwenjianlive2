package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
public class AttributeStrategy implements LruPoolStrategy {

    /* renamed from: a */
    public final KeyPool f11683a = new KeyPool();

    /* renamed from: b */
    public final GroupedLinkedMap<Key, Bitmap> f11684b = new GroupedLinkedMap<>();

    @VisibleForTesting
    /* loaded from: classes.dex */
    static class KeyPool extends BaseKeyPool<Key> {
        /* renamed from: a */
        public Key m32814a(int i, int i2, Bitmap.Config config) {
            Key b = m32812b();
            b.m32815a(i, i2, config);
            return b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        /* renamed from: a */
        public Key mo32747a() {
            return new Key(this);
        }
    }

    /* renamed from: d */
    public static String m32816d(Bitmap bitmap) {
        return m32817c(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: a */
    public void mo32755a(Bitmap bitmap) {
        this.f11684b.m32807a(this.f11683a.m32814a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: b */
    public String mo32752b(Bitmap bitmap) {
        return m32816d(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: c */
    public int mo32751c(Bitmap bitmap) {
        return Util.m32069a(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap removeLast() {
        return this.f11684b.m32810a();
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f11684b;
    }

    /* renamed from: c */
    public static String m32817c(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: b */
    public String mo32753b(int i, int i2, Bitmap.Config config) {
        return m32817c(i, i2, config);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class Key implements Poolable {

        /* renamed from: a */
        public final KeyPool f11685a;

        /* renamed from: b */
        public int f11686b;

        /* renamed from: c */
        public int f11687c;

        /* renamed from: d */
        public Bitmap.Config f11688d;

        public Key(KeyPool keyPool) {
            this.f11685a = keyPool;
        }

        /* renamed from: a */
        public void m32815a(int i, int i2, Bitmap.Config config) {
            this.f11686b = i;
            this.f11687c = i2;
            this.f11688d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return this.f11686b == key.f11686b && this.f11687c == key.f11687c && this.f11688d == key.f11688d;
        }

        public int hashCode() {
            int i = ((this.f11686b * 31) + this.f11687c) * 31;
            Bitmap.Config config = this.f11688d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return AttributeStrategy.m32817c(this.f11686b, this.f11687c, this.f11688d);
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        /* renamed from: a */
        public void mo32749a() {
            this.f11685a.m32813a(this);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: a */
    public Bitmap mo32756a(int i, int i2, Bitmap.Config config) {
        return this.f11684b.m32808a((GroupedLinkedMap<Key, Bitmap>) this.f11683a.m32814a(i, i2, config));
    }
}
