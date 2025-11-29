package com.koushikdutta.async.http.filter;

import b.b.a.K;
import b.b.a.c.b.a;
import b.b.a.n;
import b.b.a.p;
import b.b.a.u;

/* loaded from: classes3.dex */
public class ChunkedInputFilter extends u {
    public static final /* synthetic */ boolean h = !ChunkedInputFilter.class.desiredAssertionStatus();
    public int i = 0;
    public int j = 0;
    public State k = State.CHUNK_LEN;
    public n l = new n();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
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

    @Override // b.b.a.u, b.b.a.a.c
    public void a(p pVar, n nVar) {
        int i;
        int i2;
        int i3;
        State state;
        if (this.k == State.ERROR) {
            nVar.l();
            return;
        }
        while (nVar.m() > 0) {
            try {
                switch (a.f78a[this.k.ordinal()]) {
                    case 1:
                        char c = nVar.c();
                        if (c == '\r') {
                            this.k = State.CHUNK_LEN_CR;
                        } else {
                            this.i *= 16;
                            if (c >= 'a' && c <= 'f') {
                                i = this.i;
                                i2 = c - 'a';
                            } else if (c >= '0' && c <= '9') {
                                i = this.i;
                                i3 = c - '0';
                                this.i = i + i3;
                            } else if (c < 'A' || c > 'F') {
                                StringBuilder sb = new StringBuilder();
                                sb.append("invalid chunk length: ");
                                sb.append(c);
                                b(new ChunkedDataException(sb.toString()));
                                return;
                            } else {
                                i = this.i;
                                i2 = c - 'A';
                            }
                            i3 = i2 + 10;
                            this.i = i + i3;
                        }
                        this.j = this.i;
                        continue;
                        break;
                    case 2:
                        if (b(nVar.c())) {
                            state = State.CHUNK;
                            break;
                        } else {
                            return;
                        }
                    case 3:
                        int min = Math.min(this.j, nVar.m());
                        this.j -= min;
                        if (this.j == 0) {
                            this.k = State.CHUNK_CR;
                        }
                        if (min == 0) {
                            continue;
                        } else {
                            nVar.a(this.l, min);
                            K.a(this, this.l);
                        }
                    case 4:
                        if (a(nVar.c())) {
                            state = State.CHUNK_CRLF;
                            break;
                        } else {
                            return;
                        }
                    case 5:
                        if (b(nVar.c())) {
                            if (this.i > 0) {
                                this.k = State.CHUNK_LEN;
                            } else {
                                this.k = State.COMPLETE;
                                b((Exception) null);
                            }
                            this.i = 0;
                            continue;
                        } else {
                            return;
                        }
                    case 6:
                        if (!h) {
                            throw new AssertionError();
                        }
                        return;
                    default:
                        continue;
                }
                this.k = state;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
    }

    public final boolean a(char c) {
        return a(c, '\r');
    }

    public final boolean a(char c, char c2) {
        if (c == c2) {
            return true;
        }
        this.k = State.ERROR;
        b(new ChunkedDataException(c2 + " was expected, got " + c));
        return false;
    }

    @Override // b.b.a.q
    public void b(Exception exc) {
        if (exc == null && this.k != State.COMPLETE) {
            exc = new ChunkedDataException("chunked input ended before final chunk");
        }
        super.b(exc);
    }

    public final boolean b(char c) {
        return a(c, '\n');
    }
}
