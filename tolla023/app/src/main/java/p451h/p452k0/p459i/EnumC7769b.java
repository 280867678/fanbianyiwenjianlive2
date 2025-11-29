package p451h.p452k0.p459i;

import p426f.p440x.p442c.C7598g;

/* renamed from: h.k0.i.b */
/* loaded from: classes2.dex */
public enum EnumC7769b {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);
    
    public static final C7770a Companion = new C7770a(null);
    private final int httpCode;

    /* renamed from: h.k0.i.b$a */
    /* loaded from: classes2.dex */
    public static final class C7770a {
        private C7770a() {
        }

        public /* synthetic */ C7770a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final EnumC7769b m1286a(int i) {
            EnumC7769b[] values;
            for (EnumC7769b enumC7769b : EnumC7769b.values()) {
                if (enumC7769b.getHttpCode() == i) {
                    return enumC7769b;
                }
            }
            return null;
        }
    }

    EnumC7769b(int i) {
        this.httpCode = i;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }
}
