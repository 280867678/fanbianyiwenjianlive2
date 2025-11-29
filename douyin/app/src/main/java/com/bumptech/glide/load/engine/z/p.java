package com.bumptech.glide.load.engine.z;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.l;
import java.util.NavigableMap;

/* compiled from: SizeStrategy.java */
@RequiresApi(19)
/* loaded from: classes.dex */
final class p implements l {

    /* renamed from: d  reason: collision with root package name */
    private static final int f3900d = 8;

    /* renamed from: a  reason: collision with root package name */
    private final b f3901a = new b();

    /* renamed from: b  reason: collision with root package name */
    private final h<a, Bitmap> f3902b = new h<>();

    /* renamed from: c  reason: collision with root package name */
    private final NavigableMap<Integer, Integer> f3903c = new n();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeStrategy.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f3904a;

        /* renamed from: b  reason: collision with root package name */
        int f3905b;

        a(b bVar) {
            this.f3904a = bVar;
        }

        public void a(int i) {
            this.f3905b = i;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.f3905b == ((a) obj).f3905b;
        }

        public int hashCode() {
            return this.f3905b;
        }

        public String toString() {
            return p.a(this.f3905b);
        }

        @Override // com.bumptech.glide.load.engine.z.m
        public void a() {
            this.f3904a.a((b) this);
        }
    }

    /* compiled from: SizeStrategy.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    static class b extends d<a> {
        b() {
        }

        public a a(int i) {
            a aVar = (a) super.b();
            aVar.a(i);
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.z.d
        public a a() {
            return new a(this);
        }
    }

    p() {
    }

    private static String d(Bitmap bitmap) {
        return a(l.a(bitmap));
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public void a(Bitmap bitmap) {
        a a2 = this.f3901a.a(l.a(bitmap));
        this.f3902b.a(a2, bitmap);
        Integer num = (Integer) this.f3903c.get(Integer.valueOf(a2.f3905b));
        NavigableMap<Integer, Integer> navigableMap = this.f3903c;
        Integer valueOf = Integer.valueOf(a2.f3905b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        navigableMap.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public String b(int i, int i2, Bitmap.Config config) {
        return a(l.a(i, i2, config));
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public String c(Bitmap bitmap) {
        return d(bitmap);
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f3902b + "\n  SortedSizes" + this.f3903c;
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public int b(Bitmap bitmap) {
        return l.a(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.z.l
    @Nullable
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        int a2 = l.a(i, i2, config);
        a a3 = this.f3901a.a(a2);
        Integer ceilingKey = this.f3903c.ceilingKey(Integer.valueOf(a2));
        if (!(ceilingKey == null || ceilingKey.intValue() == a2 || ceilingKey.intValue() > a2 * 8)) {
            this.f3901a.a((b) a3);
            a3 = this.f3901a.a(ceilingKey.intValue());
        }
        Bitmap a4 = this.f3902b.a((h<a, Bitmap>) a3);
        if (a4 != null) {
            a4.reconfigure(i, i2, config);
            a(ceilingKey);
        }
        return a4;
    }

    @Override // com.bumptech.glide.load.engine.z.l
    @Nullable
    public Bitmap a() {
        Bitmap a2 = this.f3902b.a();
        if (a2 != null) {
            a(Integer.valueOf(l.a(a2)));
        }
        return a2;
    }

    private void a(Integer num) {
        Integer num2 = (Integer) this.f3903c.get(num);
        if (num2.intValue() == 1) {
            this.f3903c.remove(num);
        } else {
            this.f3903c.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    static String a(int i) {
        return "[" + i + "]";
    }
}
