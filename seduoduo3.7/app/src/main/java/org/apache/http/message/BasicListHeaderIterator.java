package org.apache.http.message;

import java.util.List;
import java.util.NoSuchElementException;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

/* loaded from: classes3.dex */
public class BasicListHeaderIterator implements HeaderIterator {

    /* renamed from: a */
    public final List<Header> f44101a;

    /* renamed from: b */
    public int f44102b = m683b(-1);

    /* renamed from: c */
    public int f44103c = -1;

    /* renamed from: d */
    public String f44104d;

    public BasicListHeaderIterator(List<Header> list, String str) {
        Args.m475a(list, "Header list");
        this.f44101a = list;
        this.f44104d = str;
    }

    /* renamed from: a */
    public boolean m684a(int i) {
        if (this.f44104d == null) {
            return true;
        }
        return this.f44104d.equalsIgnoreCase(this.f44101a.get(i).getName());
    }

    /* renamed from: b */
    public int m683b(int i) {
        if (i < -1) {
            return -1;
        }
        int size = this.f44101a.size() - 1;
        boolean z = false;
        while (!z && i < size) {
            i++;
            z = m684a(i);
        }
        if (z) {
            return i;
        }
        return -1;
    }

    @Override // org.apache.http.HeaderIterator
    /* renamed from: e */
    public Header mo682e() throws NoSuchElementException {
        int i = this.f44102b;
        if (i >= 0) {
            this.f44103c = i;
            this.f44102b = m683b(i);
            return this.f44101a.get(i);
        }
        throw new NoSuchElementException("Iteration already finished.");
    }

    @Override // org.apache.http.HeaderIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f44102b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return mo682e();
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        Asserts.m467a(this.f44103c >= 0, "No header to remove");
        this.f44101a.remove(this.f44103c);
        this.f44103c = -1;
        this.f44102b--;
    }
}
