package org.apache.http.message;

/* loaded from: classes3.dex */
public class ParserCursor {

    /* renamed from: a */
    public final int f44122a;

    /* renamed from: b */
    public final int f44123b;

    /* renamed from: c */
    public int f44124c;

    public ParserCursor(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Lower bound cannot be negative");
        } else if (i <= i2) {
            this.f44122a = i;
            this.f44123b = i2;
            this.f44124c = i;
        } else {
            throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
    }

    /* renamed from: a */
    public void m644a(int i) {
        if (i < this.f44122a) {
            throw new IndexOutOfBoundsException("pos: " + i + " < lowerBound: " + this.f44122a);
        } else if (i <= this.f44123b) {
            this.f44124c = i;
        } else {
            throw new IndexOutOfBoundsException("pos: " + i + " > upperBound: " + this.f44123b);
        }
    }

    /* renamed from: b */
    public int m643b() {
        return this.f44124c;
    }

    /* renamed from: c */
    public int m642c() {
        return this.f44123b;
    }

    public String toString() {
        return '[' + Integer.toString(this.f44122a) + '>' + Integer.toString(this.f44124c) + '>' + Integer.toString(this.f44123b) + ']';
    }

    /* renamed from: a */
    public boolean m645a() {
        return this.f44124c >= this.f44123b;
    }
}
