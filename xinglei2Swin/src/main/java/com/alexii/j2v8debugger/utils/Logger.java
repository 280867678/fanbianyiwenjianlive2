package com.alexii.j2v8debugger.utils;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ%\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ%\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/alexii/j2v8debugger/utils/Logger;", "", "()V", "d", "", "tag", "", "msg", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "e", "tr", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/Integer;", "getStackTraceString", "i", "w", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
public final class Logger {
    @Nullable
    public final Integer d(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, "msg");
        return LogUtils.getEnabled() ? Integer.valueOf(Log.d(str, str2)) : null;
    }

    @Nullable
    public final Integer i(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, "msg");
        return LogUtils.getEnabled() ? Integer.valueOf(Log.i(str, str2)) : null;
    }

    @Nullable
    public final Integer w(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, "msg");
        return LogUtils.getEnabled() ? Integer.valueOf(Log.w(str, str2)) : null;
    }

    @Nullable
    public final Integer w(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, "msg");
        Intrinsics.checkParameterIsNotNull(th, "tr");
        return LogUtils.getEnabled() ? Integer.valueOf(Log.w(str, str2, th)) : null;
    }

    @Nullable
    public final Integer e(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, "msg");
        Intrinsics.checkParameterIsNotNull(th, "tr");
        return LogUtils.getEnabled() ? Integer.valueOf(Log.e(str, str2, th)) : null;
    }

    @NotNull
    public final String getStackTraceString(@NotNull Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "tr");
        th = Log.getStackTraceString(th);
        Intrinsics.checkExpressionValueIsNotNull(th, "Log.getStackTraceString(tr)");
        return th;
    }
}
