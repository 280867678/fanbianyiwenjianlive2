package io.fabric.sdk.android.services.concurrency;

/* loaded from: classes.dex */
public enum Priority {
    LOW,
    NORMAL,
    HIGH,
    IMMEDIATE;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <Y> int compareTo(AbstractC17660g gVar, Y y) {
        Priority priority;
        if (y instanceof AbstractC17660g) {
            priority = ((AbstractC17660g) y).mo17717b();
        } else {
            priority = NORMAL;
        }
        return priority.ordinal() - gVar.mo17717b().ordinal();
    }
}
