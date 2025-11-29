package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Bitmap;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0005"}, d2 = {"<anonymous>", "", "run", "com/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity$setDynamicImage$1$1$1$1$1", "com/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity$setDynamicImage$1$$special$$inlined$let$lambda$1", "com/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity$setDynamicImage$1$$special$$inlined$use$lambda$1"}, k = 3, mv = {1, 4, 0})
final class SVGADynamicEntity$setDynamicImage$1$$special$$inlined$let$lambda$2 implements Runnable {
    final /* synthetic */ Bitmap $it;
    final /* synthetic */ SVGADynamicEntity$setDynamicImage$1 this$0;

    SVGADynamicEntity$setDynamicImage$1$$special$$inlined$let$lambda$2(Bitmap bitmap, SVGADynamicEntity$setDynamicImage$1 sVGADynamicEntity$setDynamicImage$1) {
        this.$it = bitmap;
        this.this$0 = sVGADynamicEntity$setDynamicImage$1;
    }

    public final void run() {
        SVGADynamicEntity$setDynamicImage$1 sVGADynamicEntity$setDynamicImage$1 = this.this$0;
        sVGADynamicEntity$setDynamicImage$1.this$0.setDynamicImage(this.$it, sVGADynamicEntity$setDynamicImage$1.$forKey);
    }
}
