package com.alexii.j2v8debugger.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m104d2 = {"logger", "Lcom/alexii/j2v8debugger/utils/Logger;", "getLogger", "()Lcom/alexii/j2v8debugger/utils/Logger;", "setLogger", "(Lcom/alexii/j2v8debugger/utils/Logger;)V", "j2v8-debugger_release"}, m103k = 2, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class LoggerKt {
    @NotNull
    private static Logger logger = new Logger();

    @NotNull
    public static final Logger getLogger() {
        return logger;
    }

    public static final void setLogger(@NotNull Logger logger2) {
        Intrinsics.checkParameterIsNotNull(logger2, "<set-?>");
        logger = logger2;
    }
}
