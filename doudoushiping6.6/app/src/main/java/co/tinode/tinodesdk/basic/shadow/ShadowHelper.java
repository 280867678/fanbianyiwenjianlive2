package co.tinode.tinodesdk.basic.shadow;

import android.support.p019v4.view.ViewCompat;
import android.view.View;
import co.tinode.tinodesdk.basic.shadow.ShadowConfig;

/* loaded from: classes2.dex */
public class ShadowHelper {
    public static void setShadowBgForView(View view, ShadowConfig.Builder builder) {
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, builder.builder());
    }
}
