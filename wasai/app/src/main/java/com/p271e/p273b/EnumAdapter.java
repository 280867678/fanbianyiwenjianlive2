package com.p271e.p273b;

import com.p271e.p273b.ProtoAdapter;
import com.p271e.p273b.WireEnum;
import java.io.IOException;

/* renamed from: com.e.b.b */
/* loaded from: classes.dex */
public abstract class EnumAdapter<E extends WireEnum> extends ProtoAdapter<E> {
    /* renamed from: b */
    protected abstract E mo6914b(int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p271e.p273b.ProtoAdapter
    /* renamed from: a */
    public /* bridge */ /* synthetic */ int mo6897a(Object obj) {
        return m10030a((EnumAdapter<E>) ((WireEnum) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p271e.p273b.ProtoAdapter
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo6899a(ProtoWriter hVar, Object obj) throws IOException {
        m10031a(hVar, (ProtoWriter) ((WireEnum) obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EnumAdapter(Class<E> cls) {
        super(FieldEncoding.VARINT, cls);
    }

    /* renamed from: a */
    public final int m10030a(E e) {
        return ProtoWriter.m9936c(e.mo6917a());
    }

    /* renamed from: a */
    public final void m10031a(ProtoWriter hVar, E e) throws IOException {
        hVar.m9929g(e.mo6917a());
    }

    /* renamed from: a */
    public final E mo6896b(ProtoReader gVar) throws IOException {
        int f = gVar.m9951f();
        E b = mo6914b(f);
        if (b != null) {
            return b;
        }
        throw new ProtoAdapter.C3022a(f, this.f14849a);
    }
}
