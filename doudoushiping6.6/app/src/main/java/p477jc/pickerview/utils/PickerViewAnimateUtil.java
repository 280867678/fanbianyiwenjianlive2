package p477jc.pickerview.utils;

import co.tinode.tinodesdk.C1908R;

/* renamed from: jc.pickerview.utils.PickerViewAnimateUtil */
/* loaded from: classes.dex */
public class PickerViewAnimateUtil {
    private static final int INVALID = -1;

    public static int getAnimationResource(int i, boolean z) {
        if (i != 80) {
            return -1;
        }
        return z ? C1908R.C1909anim.jccore_pickerview_slide_in_bottom : C1908R.C1909anim.jccore_pickerview_slide_out_bottom;
    }
}
