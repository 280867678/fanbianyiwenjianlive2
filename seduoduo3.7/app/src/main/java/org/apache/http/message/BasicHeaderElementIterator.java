package org.apache.http.message;

import java.util.NoSuchElementException;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HeaderElementIterator;
import org.apache.http.HeaderIterator;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class BasicHeaderElementIterator implements HeaderElementIterator {

    /* renamed from: a */
    public final HeaderIterator f44070a;

    /* renamed from: b */
    public final HeaderValueParser f44071b;

    /* renamed from: c */
    public HeaderElement f44072c;

    /* renamed from: d */
    public CharArrayBuffer f44073d;

    /* renamed from: e */
    public ParserCursor f44074e;

    public BasicHeaderElementIterator(HeaderIterator headerIterator, HeaderValueParser headerValueParser) {
        this.f44072c = null;
        this.f44073d = null;
        this.f44074e = null;
        Args.m475a(headerIterator, "Header iterator");
        this.f44070a = headerIterator;
        Args.m475a(headerValueParser, "Parser");
        this.f44071b = headerValueParser;
    }

    /* renamed from: a */
    public final void m723a() {
        this.f44074e = null;
        this.f44073d = null;
        while (this.f44070a.hasNext()) {
            Header e = this.f44070a.mo682e();
            if (e instanceof FormattedHeader) {
                FormattedHeader formattedHeader = (FormattedHeader) e;
                this.f44073d = formattedHeader.mo666m();
                this.f44074e = new ParserCursor(0, this.f44073d.length());
                this.f44074e.m644a(formattedHeader.mo667d());
                return;
            }
            String value = e.getValue();
            if (value != null) {
                this.f44073d = new CharArrayBuffer(value.length());
                this.f44073d.m450a(value);
                this.f44074e = new ParserCursor(0, this.f44073d.length());
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m722b() {
        /*
            r3 = this;
        L0:
            org.apache.http.HeaderIterator r0 = r3.f44070a
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto Le
            org.apache.http.message.ParserCursor r0 = r3.f44074e
            if (r0 == 0) goto Ld
            goto Le
        Ld:
            return
        Le:
            org.apache.http.message.ParserCursor r0 = r3.f44074e
            if (r0 == 0) goto L18
            boolean r0 = r0.m645a()
            if (r0 == 0) goto L1b
        L18:
            r3.m723a()
        L1b:
            org.apache.http.message.ParserCursor r0 = r3.f44074e
            if (r0 == 0) goto L0
        L1f:
            org.apache.http.message.ParserCursor r0 = r3.f44074e
            boolean r0 = r0.m645a()
            if (r0 != 0) goto L44
            org.apache.http.message.HeaderValueParser r0 = r3.f44071b
            org.apache.http.util.CharArrayBuffer r1 = r3.f44073d
            org.apache.http.message.ParserCursor r2 = r3.f44074e
            org.apache.http.HeaderElement r0 = r0.mo654a(r1, r2)
            java.lang.String r1 = r0.getName()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L41
            java.lang.String r1 = r0.getValue()
            if (r1 == 0) goto L1f
        L41:
            r3.f44072c = r0
            return
        L44:
            org.apache.http.message.ParserCursor r0 = r3.f44074e
            boolean r0 = r0.m645a()
            if (r0 == 0) goto L0
            r0 = 0
            r3.f44074e = r0
            r3.f44073d = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.message.BasicHeaderElementIterator.m722b():void");
    }

    @Override // org.apache.http.HeaderElementIterator, java.util.Iterator
    public boolean hasNext() {
        if (this.f44072c == null) {
            m722b();
        }
        return this.f44072c != null;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return nextElement();
    }

    @Override // org.apache.http.HeaderElementIterator
    public HeaderElement nextElement() throws NoSuchElementException {
        if (this.f44072c == null) {
            m722b();
        }
        HeaderElement headerElement = this.f44072c;
        if (headerElement != null) {
            this.f44072c = null;
            return headerElement;
        }
        throw new NoSuchElementException("No more header elements available");
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Remove not supported");
    }

    public BasicHeaderElementIterator(HeaderIterator headerIterator) {
        this(headerIterator, BasicHeaderValueParser.f44081b);
    }
}
