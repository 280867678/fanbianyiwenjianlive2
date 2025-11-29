package org.apache.http.message;

import java.util.NoSuchElementException;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicHeaderIterator implements HeaderIterator {

    /* renamed from: a */
    public final Header[] f44075a;

    /* renamed from: b */
    public int f44076b = m720b(-1);

    /* renamed from: c */
    public String f44077c;

    public BasicHeaderIterator(Header[] headerArr, String str) {
        Args.m475a(headerArr, "Header array");
        this.f44075a = headerArr;
        this.f44077c = str;
    }

    /* renamed from: a */
    public boolean m721a(int i) {
        String str = this.f44077c;
        return str == null || str.equalsIgnoreCase(this.f44075a[i].getName());
    }

    /* renamed from: b */
    public int m720b(int i) {
        if (i < -1) {
            return -1;
        }
        int length = this.f44075a.length - 1;
        boolean z = false;
        while (!z && i < length) {
            i++;
            z = m721a(i);
        }
        if (z) {
            return i;
        }
        return -1;
    }

    @Override // org.apache.http.HeaderIterator
    /* renamed from: e */
    public Header mo682e() throws NoSuchElementException {
        int i = this.f44076b;
        if (i >= 0) {
            this.f44076b = m720b(i);
            return this.f44075a[i];
        }
        throw new NoSuchElementException("Iteration already finished.");
    }

    @Override // org.apache.http.HeaderIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f44076b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return mo682e();
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Removing headers is not supported.");
    }
}
