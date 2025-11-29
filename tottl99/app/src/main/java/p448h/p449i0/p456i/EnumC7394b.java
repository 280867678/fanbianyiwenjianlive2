package p448h.p449i0.p456i;

import p423f.p437x.p439c.C7229g;

/* renamed from: h.i0.i.b */
/* loaded from: classes2.dex */
public enum EnumC7394b {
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
    
    public static final C7395a Companion = new C7395a(null);
    private final int httpCode;

    /* renamed from: h.i0.i.b$a */
    /* loaded from: classes2.dex */
    public static final class C7395a {
        private C7395a() {
        }

        public /* synthetic */ C7395a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final EnumC7394b mo25553a(int i) {
            EnumC7394b[] values;
            for (EnumC7394b enumC7394b : EnumC7394b.values()) {
                if (enumC7394b.getHttpCode() == i) {
                    return enumC7394b;
                }
            }
            return null;
        }
    }

    EnumC7394b(int i) {
        this.httpCode = i;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }
}
