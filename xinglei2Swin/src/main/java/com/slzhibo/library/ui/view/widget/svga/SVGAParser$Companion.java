package com.slzhibo.library.ui.view.widget.svga;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$Companion;", "", "()V", "TAG", "", "mShareParser", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser;", "threadNum", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadPoolExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getThreadPoolExecutor$TomatoLiveLibrary_zmRelease", "()Ljava/util/concurrent/ExecutorService;", "setThreadPoolExecutor$TomatoLiveLibrary_zmRelease", "(Ljava/util/concurrent/ExecutorService;)V", "setThreadPoolExecutor", "", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "shareParser", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGAParser$Companion {
    private SVGAParser$Companion() {
    }

    public final ExecutorService getThreadPoolExecutor$TomatoLiveLibrary_zmRelease() {
        return SVGAParser.access$getThreadPoolExecutor$cp();
    }

    public final void setThreadPoolExecutor$TomatoLiveLibrary_zmRelease(ExecutorService executorService) {
        SVGAParser.access$setThreadPoolExecutor$cp(executorService);
    }

    public final void setThreadPoolExecutor(@NotNull ThreadPoolExecutor threadPoolExecutor) {
        Intrinsics.checkNotNullParameter(threadPoolExecutor, "executor");
        setThreadPoolExecutor$TomatoLiveLibrary_zmRelease(threadPoolExecutor);
    }

    @NotNull
    public final SVGAParser shareParser() {
        return SVGAParser.access$getMShareParser$cp();
    }
}
