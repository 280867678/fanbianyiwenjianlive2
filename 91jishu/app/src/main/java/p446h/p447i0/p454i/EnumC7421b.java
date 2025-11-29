package p446h.p447i0.p454i;

import p421f.p435x.p437c.C7256g;

/* renamed from: h.i0.i.b */
/* loaded from: classes2.dex */
public enum EnumC7421b {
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
    
    public static final C7422a Companion = new C7422a(null);
    private final int httpCode;

    /* renamed from: h.i0.i.b$a */
    /* loaded from: classes2.dex */
    public static final class C7422a {
        private C7422a() {
        }

        public /* synthetic */ C7422a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final EnumC7421b m1187a(int i) {
            EnumC7421b[] values;
            for (EnumC7421b enumC7421b : EnumC7421b.values()) {
                if (enumC7421b.getHttpCode() == i) {
                    return enumC7421b;
                }
            }
            return null;
        }
    }

    EnumC7421b(int i) {
        this.httpCode = i;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }
}
