package com.seven.movie.commonservice.im.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/seven/movie/commonservice/im/bean/LogInfo;", "", "logName", "", "logPath", "(Ljava/lang/String;Ljava/lang/String;)V", "getLogName", "()Ljava/lang/String;", "setLogName", "(Ljava/lang/String;)V", "getLogPath", "setLogPath", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class LogInfo {
    @Nullable
    private String logName;
    @Nullable
    private String logPath;

    public LogInfo() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ LogInfo copy$default(LogInfo logInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = logInfo.logName;
        }
        if ((i & 2) != 0) {
            str2 = logInfo.logPath;
        }
        return logInfo.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.logName;
    }

    @Nullable
    public final String component2() {
        return this.logPath;
    }

    @NotNull
    public final LogInfo copy(@Nullable String str, @Nullable String str2) {
        return new LogInfo(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof LogInfo) {
                LogInfo logInfo = (LogInfo) obj;
                if (Intrinsics.areEqual(this.logName, logInfo.logName) && Intrinsics.areEqual(this.logPath, logInfo.logPath)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.logName;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.logPath;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LogInfo(logName=");
        stringBuilder.append(this.logName);
        stringBuilder.append(", logPath=");
        stringBuilder.append(this.logPath);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public LogInfo(@Nullable String str, @Nullable String str2) {
        this.logName = str;
        this.logPath = str2;
    }

    @Nullable
    public final String getLogName() {
        return this.logName;
    }

    public final void setLogName(@Nullable String str) {
        this.logName = str;
    }

    public /* synthetic */ LogInfo(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != null) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        this(str, str2);
    }

    @Nullable
    public final String getLogPath() {
        return this.logPath;
    }

    public final void setLogPath(@Nullable String str) {
        this.logPath = str;
    }
}
