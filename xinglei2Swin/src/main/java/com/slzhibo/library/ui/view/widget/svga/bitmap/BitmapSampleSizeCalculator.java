package com.slzhibo.library.ui.view.widget.svga.bitmap;

import android.graphics.BitmapFactory.Options;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/bitmap/BitmapSampleSizeCalculator;", "", "()V", "calculate", "", "options", "Landroid/graphics/BitmapFactory$Options;", "reqWidth", "reqHeight", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class BitmapSampleSizeCalculator {
    public static final BitmapSampleSizeCalculator INSTANCE = new BitmapSampleSizeCalculator();

    private BitmapSampleSizeCalculator() {
    }

    public final int calculate(@NotNull Options options, int i, int i2) {
        Intrinsics.checkNotNullParameter(options, "options");
        options = TuplesKt.to(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int intValue = ((Number) options.component1()).intValue();
        options = ((Number) options.component2()).intValue();
        int i3 = 1;
        if (i2 > 0) {
            if (i > 0) {
                if (intValue > i2 || options > i) {
                    intValue /= 2;
                    options /= 2;
                    while (intValue / i3 >= i2 && options / i3 >= i) {
                        i3 *= 2;
                    }
                }
            }
        }
        return i3;
    }
}
