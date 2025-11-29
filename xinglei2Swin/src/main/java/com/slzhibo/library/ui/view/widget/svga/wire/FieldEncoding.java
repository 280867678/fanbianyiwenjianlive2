package com.slzhibo.library.ui.view.widget.svga.wire;

import java.io.IOException;
import java.net.ProtocolException;

public enum FieldEncoding {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);
    
    final int value;

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$svga$wire$FieldEncoding = null;

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$widget$svga$wire$FieldEncoding = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$svga$wire$FieldEncoding;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding.VARINT;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$svga$wire$FieldEncoding;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding.FIXED32;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$svga$wire$FieldEncoding;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding.FIXED64;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$svga$wire$FieldEncoding;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding.LENGTH_DELIMITED;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding.1.<clinit>():void");
        }
    }

    private FieldEncoding(int i) {
        this.value = i;
    }

    static FieldEncoding get(int i) throws IOException {
        if (i == 0) {
            return VARINT;
        }
        if (i == 1) {
            return FIXED64;
        }
        if (i == 2) {
            return LENGTH_DELIMITED;
        }
        if (i == 5) {
            return FIXED32;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected FieldEncoding: ");
        stringBuilder.append(i);
        throw new ProtocolException(stringBuilder.toString());
    }

    public ProtoAdapter<?> rawProtoAdapter() {
        int i = AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$widget$svga$wire$FieldEncoding[ordinal()];
        if (i == 1) {
            return ProtoAdapter.UINT64;
        }
        if (i == 2) {
            return ProtoAdapter.FIXED32;
        }
        if (i == 3) {
            return ProtoAdapter.FIXED64;
        }
        if (i == 4) {
            return ProtoAdapter.BYTES;
        }
        throw new AssertionError();
    }
}
