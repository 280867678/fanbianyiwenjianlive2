package com.slzhibo.library.ui.view.widget.svga.utils.log;

import android.support.v4.app.NotificationCompat;
import android.util.Log;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\r"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/utils/log/DefaultLogCat;", "Lcom/slzhibo/library/ui/view/widget/svga/utils/log/ILogger;", "()V", "debug", "", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "error", "", "info", "verbose", ConnectSocketParams.MESSAGE_WARN_TYPE, "TomatoLiveLibrary_release"}, k = 1, mv = {1, 1, 15})
/* compiled from: DefaultLogCat.kt */
public final class DefaultLogCat implements ILogger {
    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void verbose(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.v(str, str2);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void info(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.i(str, str2);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void debug(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.d(str, str2);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void warn(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.w(str, str2);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void error(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.e(str, str2);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void error(@NotNull String str, @NotNull Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(th, "error");
        Log.e(str, "", th);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void error(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkParameterIsNotNull(th, "error");
        Log.e(str, str2, th);
    }
}
