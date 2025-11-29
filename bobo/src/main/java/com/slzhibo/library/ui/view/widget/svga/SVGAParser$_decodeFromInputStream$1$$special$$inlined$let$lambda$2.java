package com.slzhibo.library.ui.view.widget.svga;

import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$_decodeFromInputStream$1$1$1"}, k = 3, mv = {1, 1, 15})
/* compiled from: SVGAParser.kt */
final class SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$2 implements Runnable {
    final /* synthetic */ byte[] $bytes;
    final /* synthetic */ SVGAParser$_decodeFromInputStream$1 this$0;

    SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$2(byte[] bArr, SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1) {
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
