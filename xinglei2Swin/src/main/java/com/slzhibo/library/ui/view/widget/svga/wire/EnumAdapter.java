package com.slzhibo.library.ui.view.widget.svga.wire;

import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter.EnumConstantNotFoundException;
import java.io.IOException;

public abstract class EnumAdapter<E extends WireEnum> extends ProtoAdapter<E> {
    protected abstract E fromValue(int i);

    protected EnumAdapter(Class<E> cls) {
        super(FieldEncoding.VARINT, cls);
    }

    public final int encodedSize(E e) {
        return ProtoWriter.varint32Size(e.getValue());
    }

    public final void encode(ProtoWriter protoWriter, E e) throws IOException {
        protoWriter.writeVarint32(e.getValue());
    }

    public final E decode(ProtoReader protoReader) throws IOException {
        protoReader = protoReader.readVarint32();
        E fromValue = fromValue(protoReader);
        if (fromValue != null) {
            return fromValue;
        }
        throw new EnumConstantNotFoundException(protoReader, this.javaType);
    }
}
