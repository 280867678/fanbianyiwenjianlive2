package org.apache.http.message;

import java.util.NoSuchElementException;
import org.apache.http.HeaderIterator;
import org.apache.http.ParseException;
import org.apache.http.TokenIterator;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicTokenIterator implements TokenIterator {

    /* renamed from: a */
    public final HeaderIterator f44113a;

    /* renamed from: b */
    public String f44114b;

    /* renamed from: c */
    public String f44115c;

    /* renamed from: d */
    public int f44116d = m676a(-1);

    public BasicTokenIterator(HeaderIterator headerIterator) {
        Args.m475a(headerIterator, "Header iterator");
        this.f44113a = headerIterator;
    }

    /* renamed from: a */
    public int m676a(int i) throws ParseException {
        int i2;
        if (i >= 0) {
            i2 = m671c(i);
        } else if (!this.f44113a.hasNext()) {
            return -1;
        } else {
            this.f44114b = this.f44113a.mo682e().getValue();
            i2 = 0;
        }
        int d = m669d(i2);
        if (d < 0) {
            this.f44115c = null;
            return -1;
        }
        int b = m673b(d);
        this.f44115c = m675a(this.f44114b, d, b);
        return b;
    }

    /* renamed from: b */
    public int m673b(int i) {
        Args.m478a(i, "Search position");
        int length = this.f44114b.length();
        do {
            i++;
            if (i >= length) {
                break;
            }
        } while (m674b(this.f44114b.charAt(i)));
        return i;
    }

    /* renamed from: c */
    public int m671c(int i) {
        Args.m478a(i, "Search position");
        int length = this.f44114b.length();
        boolean z = false;
        while (!z && i < length) {
            char charAt = this.f44114b.charAt(i);
            if (m672c(charAt)) {
                z = true;
            } else if (m670d(charAt)) {
                i++;
            } else if (m674b(charAt)) {
                throw new ParseException("Tokens without separator (pos " + i + "): " + this.f44114b);
            } else {
                throw new ParseException("Invalid character after token (pos " + i + "): " + this.f44114b);
            }
        }
        return i;
    }

    /* renamed from: c */
    public boolean m672c(char c) {
        return c == ',';
    }

    /* renamed from: d */
    public int m669d(int i) {
        Args.m478a(i, "Search position");
        int i2 = i;
        boolean z = false;
        while (!z) {
            String str = this.f44114b;
            if (str == null) {
                break;
            }
            int length = str.length();
            while (!z && i2 < length) {
                char charAt = this.f44114b.charAt(i2);
                if (m672c(charAt) || m670d(charAt)) {
                    i2++;
                } else if (m674b(this.f44114b.charAt(i2))) {
                    z = true;
                } else {
                    throw new ParseException("Invalid character before token (pos " + i2 + "): " + this.f44114b);
                }
            }
            if (!z) {
                if (this.f44113a.hasNext()) {
                    this.f44114b = this.f44113a.mo682e().getValue();
                    i2 = 0;
                } else {
                    this.f44114b = null;
                }
            }
        }
        if (z) {
            return i2;
        }
        return -1;
    }

    @Override // org.apache.http.TokenIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f44115c != null;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException, ParseException {
        return nextToken();
    }

    @Override // org.apache.http.TokenIterator
    public String nextToken() throws NoSuchElementException, ParseException {
        String str = this.f44115c;
        if (str != null) {
            this.f44116d = m676a(this.f44116d);
            return str;
        }
        throw new NoSuchElementException("Iteration already finished.");
    }

    @Override // java.util.Iterator
    public final void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Removing tokens is not supported.");
    }

    /* renamed from: b */
    public boolean m674b(char c) {
        if (Character.isLetterOrDigit(c)) {
            return true;
        }
        return !Character.isISOControl(c) && !m677a(c);
    }

    /* renamed from: a */
    public String m675a(String str, int i, int i2) {
        return str.substring(i, i2);
    }

    /* renamed from: a */
    public boolean m677a(char c) {
        return " ,;=()<>@:\\\"/[]?{}\t".indexOf(c) >= 0;
    }

    /* renamed from: d */
    public boolean m670d(char c) {
        return c == '\t' || Character.isSpaceChar(c);
    }
}
