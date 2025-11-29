package kotlin.reflect.jvm.internal.impl.utils;

import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public enum ReportLevel {
    IGNORE("ignore"),
    WARN(ConnectSocketParams.MESSAGE_WARN_TYPE),
    STRICT("strict");
    
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String description;

    ReportLevel(String str) {
        this.description = str;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean isWarning() {
        return this == WARN;
    }

    public final boolean isIgnore() {
        return this == IGNORE;
    }
}
