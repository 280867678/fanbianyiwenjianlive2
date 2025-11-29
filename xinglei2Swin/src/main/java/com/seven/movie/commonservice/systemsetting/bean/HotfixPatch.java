package com.seven.movie.commonservice.systemsetting.bean;

import com.common.use.util.StringUtils;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0004J\u0006\u0010\u001f\u001a\u00020\u0004J\u0006\u0010 \u001a\u00020\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\b¨\u0006!"}, d2 = {"Lcom/seven/movie/commonservice/systemsetting/bean/HotfixPatch;", "", "()V", "patchContent", "", "getPatchContent", "()Ljava/lang/String;", "setPatchContent", "(Ljava/lang/String;)V", "patchContentUrl", "getPatchContentUrl", "setPatchContentUrl", "patchMd5", "getPatchMd5", "setPatchMd5", "patchNumber", "", "getPatchNumber", "()Ljava/lang/Integer;", "setPatchNumber", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "patchStatus", "getPatchStatus", "setPatchStatus", "versionNumber", "getVersionNumber", "setVersionNumber", "checkFullFile", "", "fileMd5", "fixFileName", "isPatchUsable", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class HotfixPatch {
    @Nullable
    private String patchContent;
    @Nullable
    private String patchContentUrl;
    @Nullable
    private String patchMd5;
    @Nullable
    private Integer patchNumber;
    @Nullable
    private Integer patchStatus;
    @Nullable
    private String versionNumber;

    public HotfixPatch() {
        String str = "";
        this.patchContent = str;
        this.patchContentUrl = str;
        this.patchMd5 = str;
        Integer valueOf = Integer.valueOf(0);
        this.patchNumber = valueOf;
        this.patchStatus = valueOf;
        this.versionNumber = str;
    }

    @Nullable
    public final String getPatchContent() {
        return this.patchContent;
    }

    public final void setPatchContent(@Nullable String str) {
        this.patchContent = str;
    }

    @Nullable
    public final String getPatchContentUrl() {
        return this.patchContentUrl;
    }

    public final void setPatchContentUrl(@Nullable String str) {
        this.patchContentUrl = str;
    }

    @Nullable
    public final String getPatchMd5() {
        return this.patchMd5;
    }

    public final void setPatchMd5(@Nullable String str) {
        this.patchMd5 = str;
    }

    @Nullable
    public final Integer getPatchNumber() {
        return this.patchNumber;
    }

    public final void setPatchNumber(@Nullable Integer num) {
        this.patchNumber = num;
    }

    @Nullable
    public final Integer getPatchStatus() {
        return this.patchStatus;
    }

    public final void setPatchStatus(@Nullable Integer num) {
        this.patchStatus = num;
    }

    @Nullable
    public final String getVersionNumber() {
        return this.versionNumber;
    }

    public final void setVersionNumber(@Nullable String str) {
        this.versionNumber = str;
    }

    public final boolean isPatchUsable() {
        Integer num = this.patchStatus;
        if (num != null) {
            if (num.intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String fixFileName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.versionNumber);
        stringBuilder.append('.');
        stringBuilder.append(this.patchNumber);
        stringBuilder.append(ShareConstants.DEX_SUFFIX);
        return stringBuilder.toString();
    }

    public final boolean checkFullFile(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "fileMd5");
        return StringUtils.equalsIgnoreCase(this.patchMd5, str);
    }
}
