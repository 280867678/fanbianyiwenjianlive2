package com.slzhibo.library.p115ui.view.widget.pickView.utils;

import com.slzhibo.library.C6128R;

/* renamed from: com.slzhibo.library.ui.view.widget.pickView.utils.PickerViewAnimateUtil */
/* loaded from: classes11.dex */
public class PickerViewAnimateUtil {
    private static final int INVALID = -1;

    public static int getAnimationResource(int i, boolean z) {
        if (i != 80) {
            return -1;
        }
        return z ? C6128R.C6129anim.base_pickerview_slide_in_bottom : C6128R.C6129anim.base_pickerview_slide_out_bottom;
    }
}
