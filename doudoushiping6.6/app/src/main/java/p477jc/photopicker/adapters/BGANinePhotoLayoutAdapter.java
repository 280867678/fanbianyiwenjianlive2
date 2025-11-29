package p477jc.photopicker.adapters;

import android.databinding.AbstractC0170d;
import java.util.ArrayList;
import p477jc.photopicker.widget.BGANinePhotoLayout;

/* renamed from: jc.photopicker.adapters.BGANinePhotoLayoutAdapter */
/* loaded from: classes.dex */
public class BGANinePhotoLayoutAdapter {
    @AbstractC0170d(m72314a = {"bga_npl_delegate"})
    public static void setDelegate(BGANinePhotoLayout bGANinePhotoLayout, BGANinePhotoLayout.Delegate delegate) {
        bGANinePhotoLayout.setDelegate(delegate);
    }

    @AbstractC0170d(m72314a = {"bga_npl_data"})
    public static void setData(BGANinePhotoLayout bGANinePhotoLayout, ArrayList<String> arrayList) {
        bGANinePhotoLayout.setData(arrayList);
    }
}
