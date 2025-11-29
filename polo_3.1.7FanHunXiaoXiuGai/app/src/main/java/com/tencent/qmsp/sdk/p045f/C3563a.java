package com.tencent.qmsp.sdk.p045f;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.tencent.qmsp.sdk.f.a */
/* loaded from: classes2.dex */
public class C3563a {

    /* renamed from: e */
    public static C3563a f10621e = new C3563a(102400);

    /* renamed from: f */
    public static final Comparator<byte[]> f10622f = new C3564a();

    /* renamed from: a */
    public List<byte[]> f10623a = new LinkedList();

    /* renamed from: b */
    public List<byte[]> f10624b = new ArrayList(64);

    /* renamed from: c */
    public int f10625c = 0;

    /* renamed from: d */
    public final int f10626d;

    /* renamed from: com.tencent.qmsp.sdk.f.a$a */
    /* loaded from: classes2.dex */
    public static class C3564a implements Comparator<byte[]> {
        /* renamed from: a */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public C3563a(int i) {
        this.f10626d = i;
    }

    /* renamed from: a */
    public static C3563a m12134a() {
        return f10621e;
    }

    /* renamed from: b */
    private synchronized void m12131b() {
        while (this.f10625c > this.f10626d) {
            byte[] remove = this.f10623a.remove(0);
            this.f10624b.remove(remove);
            this.f10625c -= remove.length;
        }
    }

    /* renamed from: a */
    public synchronized void m12132a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f10626d) {
                this.f10623a.add(bArr);
                int binarySearch = Collections.binarySearch(this.f10624b, bArr, f10622f);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                this.f10624b.add(binarySearch, bArr);
                this.f10625c += bArr.length;
                m12131b();
            }
        }
    }

    /* renamed from: a */
    public synchronized byte[] m12133a(int i) {
        for (int i2 = 0; i2 < this.f10624b.size(); i2++) {
            byte[] bArr = this.f10624b.get(i2);
            if (bArr.length >= i) {
                this.f10625c -= bArr.length;
                this.f10624b.remove(i2);
                this.f10623a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i];
    }
}
