package com.slzhibo.library.p115ui.view.widget.svga;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m104d2 = {"<anonymous>", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "newThread"}, m103k = 3, m102mv = {1, 1, 13})
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$Companion$threadPoolExecutor$1 */
/* loaded from: classes6.dex */
final class SVGAParser$Companion$threadPoolExecutor$1 implements ThreadFactory {
    public static final SVGAParser$Companion$threadPoolExecutor$1 INSTANCE = new SVGAParser$Companion$threadPoolExecutor$1();

    SVGAParser$Companion$threadPoolExecutor$1() {
    }

    @Override // java.util.concurrent.ThreadFactory
    @NotNull
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger;
        StringBuilder sb = new StringBuilder();
        sb.append("SVGAParser-Thread-");
        atomicInteger = SVGAParser.threadNum;
        sb.append(atomicInteger.getAndIncrement());
        return new Thread(runnable, sb.toString());
    }
}
