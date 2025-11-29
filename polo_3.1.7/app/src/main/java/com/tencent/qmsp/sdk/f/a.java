package com.tencent.qmsp.sdk.f;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class a {

    /* renamed from: e  reason: collision with root package name */
    public static a f6604e = new a(102400);

    /* renamed from: f  reason: collision with root package name */
    public static final Comparator<byte[]> f6605f = new C0050a();

    /* renamed from: a  reason: collision with root package name */
    public List<byte[]> f6606a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    public List<byte[]> f6607b = new ArrayList(64);

    /* renamed from: c  reason: collision with root package name */
    public int f6608c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final int f6609d;

    /* renamed from: com.tencent.qmsp.sdk.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0050a implements Comparator<byte[]> {
        /* renamed from: a */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public a(int i2) {
        this.f6609d = i2;
    }

    public static a a() {
        return f6604e;
    }

    private synchronized void b() {
        while (this.f6608c > this.f6609d) {
            byte[] remove = this.f6606a.remove(0);
            this.f6607b.remove(remove);
            this.f6608c -= remove.length;
        }
    }

    public synchronized void a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f6609d) {
                this.f6606a.add(bArr);
                int binarySearch = Collections.binarySearch(this.f6607b, bArr, f6605f);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                this.f6607b.add(binarySearch, bArr);
                this.f6608c += bArr.length;
                b();
            }
        }
    }

    public synchronized byte[] a(int i2) {
        for (int i3 = 0; i3 < this.f6607b.size(); i3++) {
            byte[] bArr = this.f6607b.get(i3);
            if (bArr.length >= i2) {
                this.f6608c -= bArr.length;
                this.f6607b.remove(i3);
                this.f6606a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i2];
    }
}
