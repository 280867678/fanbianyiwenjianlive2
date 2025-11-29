package com.slzhibo.library.ui.view.widget.svga;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity$setClickArea$1", "Lcom/slzhibo/library/ui/view/widget/svga/IClickAreaListener;", "onResponseArea", "", "key", "", "x0", "", "y0", "x1", "y1", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGADynamicEntity$setClickArea$1 implements IClickAreaListener {
    final /* synthetic */ SVGADynamicEntity this$0;

    SVGADynamicEntity$setClickArea$1(SVGADynamicEntity sVGADynamicEntity) {
        this.this$0 = sVGADynamicEntity;
    }

    public void onResponseArea(@NotNull String str, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "key");
        HashMap mClickMap$TomatoLiveLibrary_zmRelease = this.this$0.getMClickMap$TomatoLiveLibrary_zmRelease();
        if (mClickMap$TomatoLiveLibrary_zmRelease.get(str) == null) {
            mClickMap$TomatoLiveLibrary_zmRelease.put(str, new int[]{i, i2, i3, i4});
            return;
        }
        int[] iArr = (int[]) mClickMap$TomatoLiveLibrary_zmRelease.get(str);
        if (iArr != null) {
            iArr[0] = i;
            iArr[1] = i2;
            iArr[2] = i3;
            iArr[3] = i4;
        }
    }
}
