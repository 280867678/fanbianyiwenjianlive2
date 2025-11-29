package org.apache.mina.proxy.event;

/* loaded from: classes2.dex */
public enum IoSessionEventType {
    CREATED(1),
    OPENED(2),
    IDLE(3),
    CLOSED(4);
    

    /* renamed from: id */
    private final int f26407id;

    IoSessionEventType(int i) {
        this.f26407id = i;
    }

    public int getId() {
        return this.f26407id;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (this) {
            case CREATED:
                return "- CREATED event -";
            case OPENED:
                return "- OPENED event -";
            case IDLE:
                return "- IDLE event -";
            case CLOSED:
                return "- CLOSED event -";
            default:
                return "- Event Id=" + this.f26407id + " -";
        }
    }
}
