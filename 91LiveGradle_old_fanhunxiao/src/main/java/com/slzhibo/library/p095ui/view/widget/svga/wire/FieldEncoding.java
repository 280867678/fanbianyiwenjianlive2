package com.slzhibo.library.p095ui.view.widget.svga.wire;

import java.io.IOException;
import java.net.ProtocolException;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding */
public enum FieldEncoding {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);
    
    final int value;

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
        throw new ProtocolException("Unexpected FieldEncoding: " + i);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding$1 */
    public static /* synthetic */ class C42501 {

        /* renamed from: $SwitchMap$com$slzhibo$library$ui$view$widget$svga$wire$FieldEncoding */
        static final /* synthetic */ int[] f1980x8af90a45 = new int[FieldEncoding.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(10:0|1|2|3|4|5|6|7|8|10) */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        static {
            f1980x8af90a45[FieldEncoding.VARINT.ordinal()] = 1;
            f1980x8af90a45[FieldEncoding.FIXED32.ordinal()] = 2;
            f1980x8af90a45[FieldEncoding.FIXED64.ordinal()] = 3;
            try {
                f1980x8af90a45[FieldEncoding.LENGTH_DELIMITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public ProtoAdapter<?> rawProtoAdapter() {
        int i = C42501.f1980x8af90a45[ordinal()];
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
