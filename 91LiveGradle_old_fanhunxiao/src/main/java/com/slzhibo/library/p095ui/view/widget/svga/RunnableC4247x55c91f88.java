package com.slzhibo.library.p095ui.view.widget.svga;

import java.io.File;
import java.io.FileOutputStream;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$2 */
/* compiled from: SVGAParser.kt */
final class RunnableC4247x55c91f88 implements Runnable {
    final /* synthetic */ byte[] $bytes;
    final /* synthetic */ SVGAParser$_decodeFromInputStream$1 this$0;

    RunnableC4247x55c91f88(byte[] bArr, SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1) {
        this.$bytes = bArr;
        this.this$0 = sVGAParser$_decodeFromInputStream$1;
    }

    public final void run() {
        File buildSvgaFile = SVGACache.INSTANCE.buildSvgaFile(this.this$0.$cacheKey);
        File file = buildSvgaFile.exists() ^ true ? buildSvgaFile : null;
        if (file != null) {
            file.createNewFile();
        }
        new FileOutputStream(buildSvgaFile).write(this.$bytes);
    }
}
