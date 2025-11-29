package com.koushikdutta.async.http.filter;

import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0601K;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.C0716u;
import p007b.p012b.p013a.p016c.p018b.C0643a;

public class ChunkedInputFilter extends C0716u {

    /* renamed from: h */
    public static final /* synthetic */ boolean f1583h = (!ChunkedInputFilter.class.desiredAssertionStatus());

    /* renamed from: i */
    public int f1584i = 0;

    /* renamed from: j */
    public int f1585j = 0;

    /* renamed from: k */
    public State f1586k = State.CHUNK_LEN;

    /* renamed from: l */
    public C0707n f1587l = new C0707n();

    /* access modifiers changed from: private */
    public enum State {
        CHUNK_LEN,
        CHUNK_LEN_CR,
        CHUNK_LEN_CRLF,
        CHUNK,
        CHUNK_CR,
        CHUNK_CRLF,
        COMPLETE,
        ERROR
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0606c, p007b.p012b.p013a.C0716u
    /* renamed from: a */
    public void mo11251a(AbstractC0710p pVar, C0707n nVar) {
        int i;
        int i2;
        int i3;
        State state;
        if (this.f1586k == State.ERROR) {
            nVar.mo11462l();
            return;
        }
        while (nVar.mo11463m() > 0) {
            try {
                switch (C0643a.f214a[this.f1586k.ordinal()]) {
                    case 1:
                        char c = nVar.mo11453c();
                        if (c == '\r') {
                            this.f1586k = State.CHUNK_LEN_CR;
                        } else {
                            this.f1584i *= 16;
                            if (c >= 'a' && c <= 'f') {
                                i = this.f1584i;
                                i2 = c - 'a';
                            } else if (c >= '0' && c <= '9') {
                                i = this.f1584i;
                                i3 = c - '0';
                                this.f1584i = i + i3;
                            } else if (c < 'A' || c > 'F') {
                                StringBuilder sb = new StringBuilder();
                                sb.append("invalid chunk length: ");
                                sb.append(c);
                                mo11341b(new ChunkedDataException(sb.toString()));
                                return;
                            } else {
                                i = this.f1584i;
                                i2 = c - 'A';
                            }
                            i3 = i2 + 10;
                            this.f1584i = i + i3;
                        }
                        this.f1585j = this.f1584i;
                        continue;
                        break;
                    case 2:
                        if (mo34579b(nVar.mo11453c())) {
                            state = State.CHUNK;
                            break;
                        } else {
                            return;
                        }
                    case 3:
                        int min = Math.min(this.f1585j, nVar.mo11463m());
                        this.f1585j -= min;
                        if (this.f1585j == 0) {
                            this.f1586k = State.CHUNK_CR;
                        }
                        if (min == 0) {
                            continue;
                        } else {
                            nVar.mo11447a(this.f1587l, min);
                            C0601K.m93a(this, this.f1587l);
                        }
                    case 4:
                        if (mo34577a(nVar.mo11453c())) {
                            state = State.CHUNK_CRLF;
                            break;
                        } else {
                            return;
                        }
                    case 5:
                        if (mo34579b(nVar.mo11453c())) {
                            if (this.f1584i > 0) {
                                this.f1586k = State.CHUNK_LEN;
                            } else {
                                this.f1586k = State.COMPLETE;
                                mo11341b((Exception) null);
                            }
                            this.f1584i = 0;
                            continue;
                        } else {
                            return;
                        }
                    case 6:
                        if (!f1583h) {
                            throw new AssertionError();
                        }
                        return;
                    default:
                        continue;
                }
                this.f1586k = state;
            } catch (Exception e) {
                mo11341b(e);
                return;
            }
        }
    }

    /* renamed from: a */
    public final boolean mo34577a(char c) {
        return mo34578a(c, '\r');
    }

    /* renamed from: a */
    public final boolean mo34578a(char c, char c2) {
        if (c == c2) {
            return true;
        }
        this.f1586k = State.ERROR;
        mo11341b(new ChunkedDataException(c2 + " was expected, got " + c));
        return false;
    }

    @Override // p007b.p012b.p013a.AbstractC0711q
    /* renamed from: b */
    public void mo11341b(Exception exc) {
        if (exc == null && this.f1586k != State.COMPLETE) {
            exc = new ChunkedDataException("chunked input ended before final chunk");
        }
        super.mo11341b(exc);
    }

    /* renamed from: b */
    public final boolean mo34579b(char c) {
        return mo34578a(c, '\n');
    }
}
