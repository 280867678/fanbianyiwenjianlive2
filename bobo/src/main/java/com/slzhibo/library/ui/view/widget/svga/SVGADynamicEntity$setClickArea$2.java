package com.slzhibo.library.ui.view.widget.svga;

import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity$setClickArea$2", "Lcom/slzhibo/library/ui/view/widget/svga/IClickAreaListener;", "onResponseArea", "", TransferTable.COLUMN_KEY, "", "x0", "", "y0", "x1", "y1", "TomatoLiveLibrary_release"}, k = 1, mv = {1, 1, 15})
/* compiled from: SVGADynamicEntity.kt */
public final class SVGADynamicEntity$setClickArea$2 implements IClickAreaListener {
    final /* synthetic */ SVGADynamicEntity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    SVGADynamicEntity$setClickArea$2(SVGADynamicEntity sVGADynamicEntity) {
        this.this$0 = sVGADynamicEntity;
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.IClickAreaListener
    public void onResponseArea(@NotNull String str, int i, int i2, int i3, int i4) {
        Intrinsics.checkParameterIsNotNull(str, TransferTable.COLUMN_KEY);
        HashMap<String, int[]> mClickMap$TomatoLiveLibrary_release = this.this$0.getMClickMap$TomatoLiveLibrary_release();
        if (mClickMap$TomatoLiveLibrary_release.get(str) == null) {
            mClickMap$TomatoLiveLibrary_release.put(str, new int[]{i, i2, i3, i4});
            return;
        }
        int[] iArr = mClickMap$TomatoLiveLibrary_release.get(str);
        if (iArr != null) {
            iArr[0] = i;
            iArr[1] = i2;
            iArr[2] = i3;
            iArr[3] = i4;
        }
    }
}
