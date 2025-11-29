package com.google.android.exoplayer2.source;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;
import p013c.p017b.p018a.p019a.p040j.C0953n;

/* loaded from: classes.dex */
public final class SpannedData<V> {

    /* renamed from: a */
    public int f16874a;

    /* renamed from: b */
    public final SparseArray<V> f16875b;

    /* renamed from: c */
    public final Consumer<V> f16876c;

    public SpannedData() {
        this(C0953n.f6875a);
    }

    /* renamed from: a */
    public static /* synthetic */ void m27972a(Object obj) {
    }

    /* renamed from: a */
    public void m27973a(int i, V v) {
        boolean z = false;
        if (this.f16874a == -1) {
            Assertions.m25710b(this.f16875b.size() == 0);
            this.f16874a = 0;
        }
        if (this.f16875b.size() > 0) {
            SparseArray<V> sparseArray = this.f16875b;
            int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
            if (i >= keyAt) {
                z = true;
            }
            Assertions.m25714a(z);
            if (keyAt == i) {
                SparseArray<V> sparseArray2 = this.f16875b;
                this.f16876c.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f16875b.append(i, v);
    }

    /* renamed from: b */
    public V m27971b() {
        SparseArray<V> sparseArray = this.f16875b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* renamed from: c */
    public V m27968c(int i) {
        if (this.f16874a == -1) {
            this.f16874a = 0;
        }
        while (true) {
            int i2 = this.f16874a;
            if (i2 <= 0 || i >= this.f16875b.keyAt(i2)) {
                break;
            }
            this.f16874a--;
        }
        while (this.f16874a < this.f16875b.size() - 1 && i >= this.f16875b.keyAt(this.f16874a + 1)) {
            this.f16874a++;
        }
        return this.f16875b.valueAt(this.f16874a);
    }

    public SpannedData(Consumer<V> consumer) {
        this.f16875b = new SparseArray<>();
        this.f16876c = consumer;
        this.f16874a = -1;
    }

    /* renamed from: b */
    public void m27970b(int i) {
        int i2 = 0;
        while (i2 < this.f16875b.size() - 1) {
            int i3 = i2 + 1;
            if (i >= this.f16875b.keyAt(i3)) {
                this.f16876c.accept(this.f16875b.valueAt(i2));
                this.f16875b.removeAt(i2);
                int i4 = this.f16874a;
                if (i4 > 0) {
                    this.f16874a = i4 - 1;
                }
                i2 = i3;
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public boolean m27969c() {
        return this.f16875b.size() == 0;
    }

    /* renamed from: a */
    public void m27974a(int i) {
        for (int size = this.f16875b.size() - 1; size >= 0 && i < this.f16875b.keyAt(size); size--) {
            this.f16876c.accept(this.f16875b.valueAt(size));
            this.f16875b.removeAt(size);
        }
        this.f16874a = this.f16875b.size() > 0 ? Math.min(this.f16874a, this.f16875b.size() - 1) : -1;
    }

    /* renamed from: a */
    public void m27975a() {
        for (int i = 0; i < this.f16875b.size(); i++) {
            this.f16876c.accept(this.f16875b.valueAt(i));
        }
        this.f16874a = -1;
        this.f16875b.clear();
    }
}
