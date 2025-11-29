package com;

/* compiled from: ۢۢۖۢۢۖۖۢۢۖۢۢۖۖۖۢۢۢۖۖۢۢۖۖۖۖۖۢۢۖ */
/* renamed from: com.hA */
/* loaded from: classes6.dex */
public final class C7549hA implements AbstractC7633hz {

    /* renamed from: a */
    public final C13445tf f25257a = new C13445tf();

    /* renamed from: b */
    public final AbstractC3988ci f25258b;

    /* renamed from: c */
    public boolean f25259c;

    public C7549hA(AbstractC3988ci ciVar) {
        if (ciVar != null) {
            this.f25258b = ciVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override // com.AbstractC7633hz
    /* renamed from: a */
    public AbstractC7633hz mo26151a(long j) {
        if (!this.f25259c) {
            this.f25257a.mo26151a(j);
            return mo26134e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.AbstractC7633hz
    /* renamed from: a */
    public AbstractC7633hz mo26147a(String str) {
        if (!this.f25259c) {
            this.f25257a.mo26147a(str);
            mo26134e();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    /* renamed from: a */
    public AbstractC7633hz m44601a(byte[] bArr, int i, int i2) {
        if (!this.f25259c) {
            this.f25257a.m26139b(bArr, i, i2);
            mo26134e();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.AbstractC7633hz
    /* renamed from: a */
    public C13445tf mo44262a() {
        return this.f25257a;
    }

    @Override // com.AbstractC3988ci
    /* renamed from: a */
    public void mo26149a(C13445tf tfVar, long j) {
        if (!this.f25259c) {
            this.f25257a.mo26149a(tfVar, j);
            mo26134e();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.AbstractC3988ci
    /* renamed from: b */
    public C3991cl mo33664b() {
        return this.f25258b.mo33664b();
    }

    @Override // com.AbstractC3988ci, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Throwable th;
        if (!this.f25259c) {
            try {
                if (this.f25257a.f47023b > 0) {
                    this.f25258b.mo26149a(this.f25257a, this.f25257a.f47023b);
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f25258b.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f25259c = true;
            if (th != null) {
                C8514nA.m42202a(th);
                throw null;
            }
        }
    }

    @Override // com.AbstractC7633hz
    /* renamed from: e */
    public AbstractC7633hz mo26134e() {
        int i;
        if (!this.f25259c) {
            C13445tf tfVar = this.f25257a;
            long j = tfVar.f47023b;
            if (j == 0) {
                j = 0;
            } else {
                C7957jg jgVar = tfVar.f47022a.f26012g;
                if (jgVar.f26008c < 8192 && jgVar.f26010e) {
                    j -= i - jgVar.f26007b;
                }
            }
            if (j > 0) {
                this.f25258b.mo26149a(this.f25257a, j);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.AbstractC7633hz, com.AbstractC3988ci, java.io.Flushable
    public void flush() {
        if (!this.f25259c) {
            C13445tf tfVar = this.f25257a;
            long j = tfVar.f47023b;
            if (j > 0) {
                this.f25258b.mo26149a(tfVar, j);
            }
            this.f25258b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("buffer(");
        a.append(this.f25258b);
        a.append(")");
        return a.toString();
    }

    @Override // com.AbstractC7633hz
    public AbstractC7633hz write(byte[] bArr) {
        if (!this.f25259c) {
            this.f25257a.write(bArr);
            mo26134e();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.AbstractC7633hz
    public AbstractC7633hz writeByte(int i) {
        if (!this.f25259c) {
            this.f25257a.writeByte(i);
            return mo26134e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.AbstractC7633hz
    public AbstractC7633hz writeInt(int i) {
        if (!this.f25259c) {
            this.f25257a.writeInt(i);
            return mo26134e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.AbstractC7633hz
    public AbstractC7633hz writeShort(int i) {
        if (!this.f25259c) {
            this.f25257a.writeShort(i);
            mo26134e();
            return this;
        }
        throw new IllegalStateException("closed");
    }
}
