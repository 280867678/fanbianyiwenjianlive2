package com.slzhibo.library.p018ui.view.widget.svga.wire;

import com.slzhibo.library.p018ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.p018ui.view.widget.svga.wire.WireEnum;
import java.io.IOException;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.EnumAdapter */
/* loaded from: classes2.dex */
public abstract class EnumAdapter<E extends WireEnum> extends ProtoAdapter<E> {
    public EnumAdapter(Class<E> cls) {
        super(FieldEncoding.VARINT, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.p018ui.view.widget.svga.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        encode(protoWriter, (ProtoWriter) ((WireEnum) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.p018ui.view.widget.svga.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSize(Object obj) {
        return encodedSize((EnumAdapter<E>) ((WireEnum) obj));
    }

    public abstract E fromValue(int i);

    @Override // com.slzhibo.library.p018ui.view.widget.svga.wire.ProtoAdapter
    public final E decode(ProtoReader protoReader) throws IOException {
        int readVarint32 = protoReader.readVarint32();
        E fromValue = fromValue(readVarint32);
        if (fromValue != null) {
            return fromValue;
        }
        throw new ProtoAdapter.EnumConstantNotFoundException(readVarint32, this.javaType);
    }

    public final void encode(ProtoWriter protoWriter, E e) throws IOException {
        protoWriter.writeVarint32(e.getValue());
    }

    public final int encodedSize(E e) {
        return ProtoWriter.varint32Size(e.getValue());
    }
}
