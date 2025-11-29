package p054c.p055a.p060e;

/* renamed from: c.a.e.b */
/* loaded from: classes.dex */
public enum ErrorCode {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8);
    

    /* renamed from: g */
    public final int f4588g;

    ErrorCode(int i) {
        this.f4588g = i;
    }

    /* renamed from: a */
    public static ErrorCode m21412a(int i) {
        ErrorCode[] values;
        for (ErrorCode bVar : values()) {
            if (bVar.f4588g == i) {
                return bVar;
            }
        }
        return null;
    }
}
