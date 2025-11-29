package com.alexii.j2v8debugger.utils;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ%\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ%\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\f¨\u0006\u0010"}, m104d2 = {"Lcom/alexii/j2v8debugger/utils/Logger;", "", "()V", "d", "", "tag", "", "msg", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "e", "tr", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/Integer;", "getStackTraceString", "i", "w", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class Logger {
    @Nullable
    /* renamed from: d */
    public final Integer m2517d(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        if (LogUtils.getEnabled()) {
            return Integer.valueOf(Log.d(tag, msg));
        }
        return null;
    }

    @Nullable
    /* renamed from: i */
    public final Integer m2515i(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        if (LogUtils.getEnabled()) {
            return Integer.valueOf(Log.i(tag, msg));
        }
        return null;
    }

    @Nullable
    /* renamed from: w */
    public final Integer m2514w(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        if (LogUtils.getEnabled()) {
            return Integer.valueOf(Log.w(tag, msg));
        }
        return null;
    }

    @Nullable
    /* renamed from: w */
    public final Integer m2513w(@NotNull String tag, @NotNull String msg, @NotNull Throwable tr) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Intrinsics.checkParameterIsNotNull(tr, "tr");
        if (LogUtils.getEnabled()) {
            return Integer.valueOf(Log.w(tag, msg, tr));
        }
        return null;
    }

    @Nullable
    /* renamed from: e */
    public final Integer m2516e(@NotNull String tag, @NotNull String msg, @NotNull Throwable tr) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Intrinsics.checkParameterIsNotNull(tr, "tr");
        if (LogUtils.getEnabled()) {
            return Integer.valueOf(Log.e(tag, msg, tr));
        }
        return null;
    }

    @NotNull
    public final String getStackTraceString(@NotNull Throwable tr) {
        Intrinsics.checkParameterIsNotNull(tr, "tr");
        String stackTraceString = Log.getStackTraceString(tr);
        Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(tr)");
        return stackTraceString;
    }
}
