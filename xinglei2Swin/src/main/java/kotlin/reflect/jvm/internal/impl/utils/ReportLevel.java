package kotlin.reflect.jvm.internal.impl.utils;

import org.jetbrains.annotations.NotNull;

public enum ReportLevel {
    ;
    
    public static final Companion Companion = null;
    @NotNull
    private final String description;

    public static final class Companion {
        private Companion() {
        }
    }

    private ReportLevel(String str) {
        this.description = str;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    static {
        Companion = new Companion();
    }

    public final boolean isWarning() {
        return this == WARN;
    }

    public final boolean isIgnore() {
        return this == IGNORE;
    }
}
