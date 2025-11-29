package com.kwad.sdk.pngencrypt;

import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes6.dex */
public class DeflatedChunksSet {

    /* renamed from: a  reason: collision with root package name */
    protected byte[] f3659a;

    /* renamed from: b  reason: collision with root package name */
    State f3660b;
    protected final boolean c;
    public final String f;
    private int g;
    private int h;
    private int i;
    private Inflater j;
    private final boolean k;
    private d l;
    private long m = 0;
    private long n = 0;
    int d = -1;
    int e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public enum State {
        WAITING_FOR_INPUT,
        ROW_READY,
        DONE,
        CLOSED;

        public final boolean isClosed() {
            return this == CLOSED;
        }

        public final boolean isDone() {
            return this == DONE || this == CLOSED;
        }
    }

    public DeflatedChunksSet(String str, boolean z, int i, int i2, Inflater inflater, byte[] bArr) {
        boolean z2;
        this.f3660b = State.WAITING_FOR_INPUT;
        this.f = str;
        this.c = z;
        this.h = i;
        if (i <= 0 || i2 < i) {
            throw new PngjException("bad inital row len " + i);
        }
        if (inflater != null) {
            this.j = inflater;
            z2 = false;
        } else {
            this.j = new Inflater();
            z2 = true;
        }
        this.k = z2;
        this.f3659a = (bArr == null || bArr.length < i) ? new byte[i2] : bArr;
        this.i = -1;
        this.f3660b = State.WAITING_FOR_INPUT;
        try {
            a(i);
        } catch (RuntimeException e) {
            e();
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007d A[Catch: RuntimeException -> 0x0083, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0083, blocks: (B:2:0x0000, B:4:0x0006, B:5:0x0010, B:9:0x001a, B:11:0x001e, B:13:0x0029, B:15:0x002f, B:18:0x0037, B:19:0x0051, B:22:0x0046, B:23:0x005c, B:25:0x0062, B:26:0x0077, B:28:0x007d, B:32:0x0065, B:34:0x006d, B:35:0x0070, B:38:0x0075, B:39:0x0023), top: B:1:0x0000, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean h() {
        State state;
        int i;
        try {
            if (this.f3660b == State.ROW_READY) {
                com.kwad.sdk.core.d.b.a(new PngjException("invalid state"));
            }
            if (this.f3660b.isDone()) {
                return false;
            }
            byte[] bArr = this.f3659a;
            if (bArr == null || bArr.length < this.h) {
                this.f3659a = new byte[this.h];
            }
            if (this.g < this.h && !this.j.finished()) {
                try {
                    Inflater inflater = this.j;
                    byte[] bArr2 = this.f3659a;
                    int i2 = this.g;
                    i = inflater.inflate(bArr2, i2, this.h - i2);
                } catch (DataFormatException e) {
                    com.kwad.sdk.core.d.b.a(new PngjException("error decompressing zlib stream ", e));
                    i = 0;
                }
                this.g += i;
                this.n += i;
            }
            if (this.g != this.h) {
                if (!this.j.finished()) {
                    state = State.WAITING_FOR_INPUT;
                } else if (this.g <= 0) {
                    state = State.DONE;
                }
                this.f3660b = state;
                if (state == State.ROW_READY) {
                    return false;
                }
                a();
                return true;
            }
            state = State.ROW_READY;
            this.f3660b = state;
            if (state == State.ROW_READY) {
            }
        } catch (RuntimeException e2) {
            e();
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
    }

    public final void a(int i) {
        this.g = 0;
        this.i++;
        if (i <= 0 || this.j.finished()) {
            this.h = 0;
            f();
            return;
        }
        this.f3660b = State.WAITING_FOR_INPUT;
        this.h = i;
        if (this.c) {
            return;
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(d dVar) {
        if (!this.f.equals(dVar.a().c)) {
            com.kwad.sdk.core.d.b.a(new PngjException("Bad chunk inside IdatSet, id:" + dVar.a().c + ", expected:" + this.f));
        }
        this.l = dVar;
        int i = this.d + 1;
        this.d = i;
        int i2 = this.e;
        if (i2 >= 0) {
            dVar.a(i + i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(byte[] bArr, int i, int i2) {
        this.m += i2;
        if (i2 <= 0 || this.f3660b.isDone()) {
            return;
        }
        if (this.f3660b == State.ROW_READY) {
            com.kwad.sdk.core.d.b.a(new PngjException("this should only be called if waitingForMoreInput"));
        }
        if (this.j.needsDictionary() || !this.j.needsInput()) {
            throw new RuntimeException("should not happen");
        }
        this.j.setInput(bArr, i, i2);
        if (!this.c) {
            h();
            return;
        }
        while (h()) {
            a(b());
            c();
        }
    }

    public final boolean a(String str) {
        if (this.f3660b.isClosed()) {
            return false;
        }
        if (str.equals(this.f)) {
            return true;
        }
        if (this.f3660b.isDone()) {
            if (!this.f3660b.isClosed()) {
                e();
            }
            return false;
        }
        throw new PngjException("Unexpected chunk " + str + " while " + this.f + " set is not done");
    }

    protected int b() {
        throw new PngjException("not implemented");
    }

    public final boolean c() {
        return this.f3660b.isDone();
    }

    public final boolean d() {
        return this.f3660b.isClosed();
    }

    public void e() {
        Inflater inflater;
        try {
            if (!this.f3660b.isClosed()) {
                this.f3660b = State.CLOSED;
            }
            if (!this.k || (inflater = this.j) == null) {
                return;
            }
            inflater.end();
            this.j = null;
        } catch (Exception unused) {
        }
    }

    public final void f() {
        if (!c()) {
            this.f3660b = State.DONE;
        }
    }

    public final int g() {
        return this.i;
    }

    public String toString() {
        return new StringBuilder("idatSet : " + this.l.a().c + " state=" + this.f3660b + " rows=" + this.i + " bytes=" + this.m + "/" + this.n).toString();
    }
}
