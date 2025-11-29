package io.fabric.sdk.android.services.concurrency;

/* loaded from: classes2.dex */
public enum Priority {
    LOW,
    NORMAL,
    HIGH,
    IMMEDIATE;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <Y> int compareTo(g gVar, Y y) {
        Priority priority;
        if (y instanceof g) {
            priority = ((g) y).getPriority();
        } else {
            priority = NORMAL;
        }
        return priority.ordinal() - gVar.getPriority().ordinal();
    }
}
