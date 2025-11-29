package com.google.zxing.qrcode.decoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* compiled from: DataMask.java */
/* loaded from: classes2.dex */
abstract class c extends Enum<c> {
    public static final c o0 = new a("DATA_MASK_000", 0);
    public static final c p0 = new c("DATA_MASK_001", 1) { // from class: com.google.zxing.qrcode.decoder.c.b
        @Override // com.google.zxing.qrcode.decoder.c
        boolean a(int i, int i2) {
            return (i & 1) == 0;
        }
    };
    public static final c q0 = new c("DATA_MASK_010", 2) { // from class: com.google.zxing.qrcode.decoder.c.c
        @Override // com.google.zxing.qrcode.decoder.c
        boolean a(int i, int i2) {
            return i2 % 3 == 0;
        }
    };
    public static final c r0 = new c("DATA_MASK_011", 3) { // from class: com.google.zxing.qrcode.decoder.c.d
        @Override // com.google.zxing.qrcode.decoder.c
        boolean a(int i, int i2) {
            return (i + i2) % 3 == 0;
        }
    };
    public static final c s0 = new c("DATA_MASK_100", 4) { // from class: com.google.zxing.qrcode.decoder.c.e
        @Override // com.google.zxing.qrcode.decoder.c
        boolean a(int i, int i2) {
            return (((i / 2) + (i2 / 3)) & 1) == 0;
        }
    };
    public static final c t0 = new c("DATA_MASK_101", 5) { // from class: com.google.zxing.qrcode.decoder.c.f
        @Override // com.google.zxing.qrcode.decoder.c
        boolean a(int i, int i2) {
            return (i * i2) % 6 == 0;
        }
    };
    public static final c u0 = new c("DATA_MASK_110", 6) { // from class: com.google.zxing.qrcode.decoder.c.g
        @Override // com.google.zxing.qrcode.decoder.c
        boolean a(int i, int i2) {
            return (i * i2) % 6 < 3;
        }
    };
    public static final c v0 = new c("DATA_MASK_111", 7) { // from class: com.google.zxing.qrcode.decoder.c.h
        @Override // com.google.zxing.qrcode.decoder.c
        boolean a(int i, int i2) {
            return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
        }
    };
    private static final /* synthetic */ c[] w0 = {o0, p0, q0, r0, s0, t0, u0, v0};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: DataMask.java */
    /* loaded from: classes2.dex */
    static class a extends c {
        a(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.zxing.qrcode.decoder.c
        boolean a(int i, int i2) {
            return ((i + i2) & 1) == 0;
        }
    }

    private c(String str, int i) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) w0.clone();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(com.google.zxing.common.b bVar, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                if (a(i2, i3)) {
                    bVar.a(i3, i2);
                }
            }
        }
    }

    abstract boolean a(int i, int i2);

    /* synthetic */ c(String str, int i, a aVar) {
        this(str, i);
    }
}
