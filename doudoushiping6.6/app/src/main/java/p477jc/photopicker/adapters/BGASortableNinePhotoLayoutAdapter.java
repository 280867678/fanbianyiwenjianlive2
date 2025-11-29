package p477jc.photopicker.adapters;

import android.databinding.AbstractC0170d;
import java.util.ArrayList;
import p477jc.photopicker.widget.BGASortableNinePhotoLayout;

/* renamed from: jc.photopicker.adapters.BGASortableNinePhotoLayoutAdapter */
/* loaded from: classes.dex */
public class BGASortableNinePhotoLayoutAdapter {
    @AbstractC0170d(m72314a = {"bga_snpl_delegate"})
    public static void setDelegate(BGASortableNinePhotoLayout bGASortableNinePhotoLayout, BGASortableNinePhotoLayout.Delegate delegate) {
        bGASortableNinePhotoLayout.setDelegate(delegate);
    }

    @AbstractC0170d(m72314a = {"bga_snpl_data"})
    public static void setData(BGASortableNinePhotoLayout bGASortableNinePhotoLayout, ArrayList<String> arrayList) {
        bGASortableNinePhotoLayout.setData(arrayList);
    }

    @AbstractC0170d(m72314a = {"bga_snpl_editable"})
    public static void setData(BGASortableNinePhotoLayout bGASortableNinePhotoLayout, boolean z) {
        bGASortableNinePhotoLayout.setEditable(z);
    }
}
