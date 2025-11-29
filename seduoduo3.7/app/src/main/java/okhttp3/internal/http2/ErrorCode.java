package okhttp3.internal.http2;

/* loaded from: classes3.dex */
public enum ErrorCode {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);
    

    /* renamed from: m */
    public final int f41914m;

    ErrorCode(int i) {
        this.f41914m = i;
    }

    /* renamed from: a */
    public static ErrorCode m2824a(int i) {
        ErrorCode[] values;
        for (ErrorCode errorCode : values()) {
            if (errorCode.f41914m == i) {
                return errorCode;
            }
        }
        return null;
    }
}
