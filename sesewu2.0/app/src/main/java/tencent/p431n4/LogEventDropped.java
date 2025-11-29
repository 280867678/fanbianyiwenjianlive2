package tencent.p431n4;

import tencent.p125da.ProtoEnum;

/* renamed from: tencent.n4.c */
/* loaded from: classes.dex */
public final class LogEventDropped {

    /* renamed from: c */
    public static final /* synthetic */ int f14277c = 0;

    /* renamed from: a */
    public final long f14278a;

    /* renamed from: b */
    public final EnumC3387a f14279b;

    /* compiled from: LogEventDropped.java */
    /* renamed from: tencent.n4.c$a */
    /* loaded from: classes.dex */
    public enum EnumC3387a implements ProtoEnum {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);
        
        private final int number_;

        EnumC3387a(int i) {
            this.number_ = i;
        }

        @Override // tencent.p125da.ProtoEnum
        /* renamed from: a */
        public int mo6876a() {
            return this.number_;
        }
    }

    public LogEventDropped(long j, EnumC3387a aVar) {
        this.f14278a = j;
        this.f14279b = aVar;
    }
}
