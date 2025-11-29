package com.p271e.p273b;

import com.p271e.p273b.Message;
import com.p271e.p273b.Message.AbstractC3006a;
import java.io.IOException;
import java.io.Serializable;
import p462d.Buffer;
import p462d.ByteString;

/* renamed from: com.e.b.d */
/* loaded from: classes.dex */
public abstract class Message<M extends Message<M, B>, B extends AbstractC3006a<M, B>> implements Serializable {

    /* renamed from: a */
    private final transient ProtoAdapter<M> f14827a;

    /* renamed from: b */
    private final transient ByteString f14828b;

    /* renamed from: r */
    transient int f14829r = 0;

    /* renamed from: s */
    protected transient int f14830s = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    public Message(ProtoAdapter<M> fVar, ByteString fVar2) {
        if (fVar == null) {
            throw new NullPointerException("adapter == null");
        } else if (fVar2 != null) {
            this.f14827a = fVar;
            this.f14828b = fVar2;
        } else {
            throw new NullPointerException("unknownFields == null");
        }
    }

    /* renamed from: a */
    public final ByteString m10028a() {
        ByteString fVar = this.f14828b;
        return fVar != null ? fVar : ByteString.f26230b;
    }

    public String toString() {
        return this.f14827a.m10014c(this);
    }

    /* renamed from: b */
    public final byte[] m10027b() {
        return this.f14827a.m10015b((ProtoAdapter<M>) this);
    }

    /* compiled from: Message.java */
    /* renamed from: com.e.b.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3006a<M extends Message<M, B>, B extends AbstractC3006a<M, B>> {

        /* renamed from: j */
        transient ByteString f14831j = ByteString.f26230b;

        /* renamed from: k */
        transient Buffer f14832k;

        /* renamed from: l */
        transient ProtoWriter f14833l;

        /* renamed from: a */
        public final AbstractC3006a<M, B> m10025a(int i, FieldEncoding cVar, Object obj) {
            m10026a();
            try {
                cVar.m10029a().mo9963a(this.f14833l, i, obj);
                return this;
            } catch (IOException unused) {
                throw new AssertionError();
            }
        }

        /* renamed from: b */
        public final ByteString m10024b() {
            Buffer cVar = this.f14832k;
            if (cVar != null) {
                this.f14831j = cVar.m283o();
                this.f14832k = null;
                this.f14833l = null;
            }
            return this.f14831j;
        }

        /* renamed from: a */
        private void m10026a() {
            if (this.f14832k == null) {
                this.f14832k = new Buffer();
                this.f14833l = new ProtoWriter(this.f14832k);
                try {
                    this.f14833l.m9942a(this.f14831j);
                    this.f14831j = ByteString.f26230b;
                } catch (IOException unused) {
                    throw new AssertionError();
                }
            }
        }
    }
}
