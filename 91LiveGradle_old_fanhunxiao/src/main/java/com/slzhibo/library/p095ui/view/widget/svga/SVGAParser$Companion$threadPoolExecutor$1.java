package com.slzhibo.library.p095ui.view.widget.svga;

import java.util.concurrent.ThreadFactory;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$Companion$threadPoolExecutor$1 */
/* compiled from: SVGAParser.kt */
final class SVGAParser$Companion$threadPoolExecutor$1 implements ThreadFactory {
    public static final SVGAParser$Companion$threadPoolExecutor$1 INSTANCE = new SVGAParser$Companion$threadPoolExecutor$1();

    SVGAParser$Companion$threadPoolExecutor$1() {
    }

    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "SVGAParser-Thread-" + SVGAParser.threadNum.getAndIncrement());
    }
}
