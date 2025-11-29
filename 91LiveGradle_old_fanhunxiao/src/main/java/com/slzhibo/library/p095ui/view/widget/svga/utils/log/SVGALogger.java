package com.slzhibo.library.p095ui.view.widget.svga.utils.log;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.utils.log.SVGALogger */
/* compiled from: SVGALogger.kt */
public final class SVGALogger {
    public static final SVGALogger INSTANCE = new SVGALogger();
    private static boolean isLogEnabled;
    private static ILogger mLogger = new DefaultLogCat();

    private SVGALogger() {
    }

    public final ILogger getSVGALogger() {
        return mLogger;
    }

    public final boolean isLogEnabled() {
        return isLogEnabled;
    }
}
