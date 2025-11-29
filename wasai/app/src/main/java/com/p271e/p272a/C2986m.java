package com.p271e.p272a;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.LinkedHashMap;

/* compiled from: LruCache.java */
/* renamed from: com.e.a.m */
/* loaded from: classes.dex */
public class C2986m implements AbstractC2975d {

    /* renamed from: b */
    final LinkedHashMap<String, Bitmap> f14682b;

    /* renamed from: c */
    private final int f14683c;

    /* renamed from: d */
    private int f14684d;

    /* renamed from: e */
    private int f14685e;

    /* renamed from: f */
    private int f14686f;

    /* renamed from: g */
    private int f14687g;

    /* renamed from: h */
    private int f14688h;

    public C2986m(Context context) {
        this(C2962ae.m10188c(context));
    }

    public C2986m(int i) {
        if (i > 0) {
            this.f14683c = i;
            this.f14682b = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("Max size must be positive.");
    }

    @Override // com.p271e.p272a.AbstractC2975d
    /* renamed from: a */
    public Bitmap mo10117a(String str) {
        if (str != null) {
            synchronized (this) {
                Bitmap bitmap = this.f14682b.get(str);
                if (bitmap != null) {
                    this.f14687g++;
                    return bitmap;
                }
                this.f14688h++;
                return null;
            }
        }
        throw new NullPointerException("key == null");
    }

    @Override // com.p271e.p272a.AbstractC2975d
    /* renamed from: a */
    public void mo10116a(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        synchronized (this) {
            this.f14685e++;
            this.f14684d += C2962ae.m10204a(bitmap);
            Bitmap put = this.f14682b.put(str, bitmap);
            if (put != null) {
                this.f14684d -= C2962ae.m10204a(put);
            }
        }
        m10118a(this.f14683c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m10118a(int r4) {
        /*
            r3 = this;
        L_0x0000:
            monitor-enter(r3)
            int r0 = r3.f14684d     // Catch: all -> 0x0071
            if (r0 < 0) goto L_0x0052
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.f14682b     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x0011
            int r0 = r3.f14684d     // Catch: all -> 0x0071
            if (r0 != 0) goto L_0x0052
        L_0x0011:
            int r0 = r3.f14684d     // Catch: all -> 0x0071
            if (r0 <= r4) goto L_0x0050
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.f14682b     // Catch: all -> 0x0071
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0071
            if (r0 == 0) goto L_0x001e
            goto L_0x0050
        L_0x001e:
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.f14682b     // Catch: all -> 0x0071
            java.util.Set r0 = r0.entrySet()     // Catch: all -> 0x0071
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.next()     // Catch: all -> 0x0071
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: all -> 0x0071
            java.lang.Object r1 = r0.getKey()     // Catch: all -> 0x0071
            java.lang.String r1 = (java.lang.String) r1     // Catch: all -> 0x0071
            java.lang.Object r0 = r0.getValue()     // Catch: all -> 0x0071
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: all -> 0x0071
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r2 = r3.f14682b     // Catch: all -> 0x0071
            r2.remove(r1)     // Catch: all -> 0x0071
            int r1 = r3.f14684d     // Catch: all -> 0x0071
            int r0 = com.p271e.p272a.C2962ae.m10204a(r0)     // Catch: all -> 0x0071
            int r1 = r1 - r0
            r3.f14684d = r1     // Catch: all -> 0x0071
            int r0 = r3.f14686f     // Catch: all -> 0x0071
            int r0 = r0 + 1
            r3.f14686f = r0     // Catch: all -> 0x0071
            monitor-exit(r3)     // Catch: all -> 0x0071
            goto L_0x0000
        L_0x0050:
            monitor-exit(r3)     // Catch: all -> 0x0071
            return
        L_0x0052:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: all -> 0x0071
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0071
            r0.<init>()     // Catch: all -> 0x0071
            java.lang.Class r1 = r3.getClass()     // Catch: all -> 0x0071
            java.lang.String r1 = r1.getName()     // Catch: all -> 0x0071
            r0.append(r1)     // Catch: all -> 0x0071
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: all -> 0x0071
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0071
            r4.<init>(r0)     // Catch: all -> 0x0071
            throw r4     // Catch: all -> 0x0071
        L_0x0071:
            r4 = move-exception
            monitor-exit(r3)     // Catch: all -> 0x0071
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p271e.p272a.C2986m.m10118a(int):void");
    }

    @Override // com.p271e.p272a.AbstractC2975d
    /* renamed from: a */
    public final synchronized int mo10119a() {
        return this.f14684d;
    }

    @Override // com.p271e.p272a.AbstractC2975d
    /* renamed from: b */
    public final synchronized int mo10115b() {
        return this.f14683c;
    }
}
