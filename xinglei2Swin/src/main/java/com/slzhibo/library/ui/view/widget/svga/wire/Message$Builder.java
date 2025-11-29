package com.slzhibo.library.ui.view.widget.svga.wire;

import okio.Buffer;
import okio.ByteString;

public abstract class Message$Builder<M extends Message<M, B>, B extends Message$Builder<M, B>> {
    transient Buffer unknownFieldsBuffer;
    transient ByteString unknownFieldsByteString = ByteString.EMPTY;
    transient ProtoWriter unknownFieldsWriter;

    public abstract M build();

    protected Message$Builder() {
    }

    public final com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder<M, B> addUnknownFields(okio.ByteString r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r2.size();
        if (r0 <= 0) goto L_0x0015;
    L_0x0006:
        r1.prepareForNewUnknownFields();
        r0 = r1.unknownFieldsWriter;	 Catch:{ IOException -> 0x000f }
        r0.writeBytes(r2);	 Catch:{ IOException -> 0x000f }
        goto L_0x0015;
    L_0x000f:
        r2 = new java.lang.AssertionError;
        r2.<init>();
        throw r2;
    L_0x0015:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder.addUnknownFields(okio.ByteString):com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder<M, B>");
    }

    public final com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder<M, B> addUnknownField(int r2, com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding r3, java.lang.Object r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r1.prepareForNewUnknownFields();
        r3 = r3.rawProtoAdapter();	 Catch:{ IOException -> 0x000d }
        r0 = r1.unknownFieldsWriter;	 Catch:{ IOException -> 0x000d }
        r3.encodeWithTag(r0, r2, r4);	 Catch:{ IOException -> 0x000d }
        return r1;
    L_0x000d:
        r2 = new java.lang.AssertionError;
        r2.<init>();
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder.addUnknownField(int, com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding, java.lang.Object):com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder<M, B>");
    }

    public final Message$Builder<M, B> clearUnknownFields() {
        this.unknownFieldsByteString = ByteString.EMPTY;
        Buffer buffer = this.unknownFieldsBuffer;
        if (buffer != null) {
            buffer.clear();
            this.unknownFieldsBuffer = null;
        }
        this.unknownFieldsWriter = null;
        return this;
    }

    public final ByteString buildUnknownFields() {
        Buffer buffer = this.unknownFieldsBuffer;
        if (buffer != null) {
            this.unknownFieldsByteString = buffer.readByteString();
            this.unknownFieldsBuffer = null;
            this.unknownFieldsWriter = null;
        }
        return this.unknownFieldsByteString;
    }

    private void prepareForNewUnknownFields() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.unknownFieldsBuffer;
        if (r0 != 0) goto L_0x0026;
    L_0x0004:
        r0 = new okio.Buffer;
        r0.<init>();
        r2.unknownFieldsBuffer = r0;
        r0 = new com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
        r1 = r2.unknownFieldsBuffer;
        r0.<init>(r1);
        r2.unknownFieldsWriter = r0;
        r0 = r2.unknownFieldsWriter;	 Catch:{ IOException -> 0x0020 }
        r1 = r2.unknownFieldsByteString;	 Catch:{ IOException -> 0x0020 }
        r0.writeBytes(r1);	 Catch:{ IOException -> 0x0020 }
        r0 = okio.ByteString.EMPTY;
        r2.unknownFieldsByteString = r0;
        goto L_0x0026;
    L_0x0020:
        r0 = new java.lang.AssertionError;
        r0.<init>();
        throw r0;
    L_0x0026:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder.prepareForNewUnknownFields():void");
    }
}
