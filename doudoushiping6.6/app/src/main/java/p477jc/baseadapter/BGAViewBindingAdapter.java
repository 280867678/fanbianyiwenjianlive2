package p477jc.baseadapter;

import android.databinding.AbstractC0170d;
import android.view.View;

/* renamed from: jc.baseadapter.BGAViewBindingAdapter */
/* loaded from: classes.dex */
public class BGAViewBindingAdapter {
    @AbstractC0170d(m72314a = {"onNoDoubleClick"})
    public static void onNoDoubleClick(View view, final View.OnClickListener onClickListener) {
        view.setOnClickListener(new BGAOnNoDoubleClickListener() { // from class: jc.baseadapter.BGAViewBindingAdapter.1
            @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
            public void onNoDoubleClick(View view2) {
                onClickListener.onClick(view2);
            }
        });
    }
}
