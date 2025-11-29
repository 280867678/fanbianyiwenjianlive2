package com.slzhibo.library.p095ui.view.widget.svga.utils.log;

import android.support.p002v4.app.NotificationCompat;
import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.utils.log.DefaultLogCat */
/* compiled from: DefaultLogCat.kt */
public final class DefaultLogCat implements ILogger {
    @Override // com.slzhibo.library.p095ui.view.widget.svga.utils.log.ILogger
    public void info(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.i(str, str2);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.svga.utils.log.ILogger
    public void debug(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.d(str, str2);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.svga.utils.log.ILogger
    public void warn(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.w(str, str2);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.svga.utils.log.ILogger
    public void error(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.e(str, str2);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.svga.utils.log.ILogger
    public void error(String str, String str2, Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkParameterIsNotNull(th, "error");
        Log.e(str, str2, th);
    }
}
