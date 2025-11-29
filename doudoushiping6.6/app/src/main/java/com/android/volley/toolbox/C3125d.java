package com.android.volley.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.android.volley.toolbox.d */
/* loaded from: classes2.dex */
public class C3125d {

    /* renamed from: a */
    protected static final Comparator<byte[]> f9370a = new Comparator<byte[]>() { // from class: com.android.volley.toolbox.d.1
        /* renamed from: a */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    };

    /* renamed from: b */
    private List<byte[]> f9371b = new LinkedList();

    /* renamed from: c */
    private List<byte[]> f9372c = new ArrayList(64);

    /* renamed from: d */
    private int f9373d = 0;

    /* renamed from: e */
    private final int f9374e;

    public C3125d(int i) {
        this.f9374e = i;
    }

    /* renamed from: a */
    public synchronized byte[] m61676a(int i) {
        for (int i2 = 0; i2 < this.f9372c.size(); i2++) {
            byte[] bArr = this.f9372c.get(i2);
            if (bArr.length >= i) {
                this.f9373d -= bArr.length;
                this.f9372c.remove(i2);
                this.f9371b.remove(bArr);
                return bArr;
            }
        }
        return new byte[i];
    }

    /* renamed from: a */
    public synchronized void m61675a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f9374e) {
                this.f9371b.add(bArr);
                int binarySearch = Collections.binarySearch(this.f9372c, bArr, f9370a);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                this.f9372c.add(binarySearch, bArr);
                this.f9373d += bArr.length;
                m61677a();
            }
        }
    }

    /* renamed from: a */
    private synchronized void m61677a() {
        while (this.f9373d > this.f9374e) {
            byte[] remove = this.f9371b.remove(0);
            this.f9372c.remove(remove);
            this.f9373d -= remove.length;
        }
    }
}
