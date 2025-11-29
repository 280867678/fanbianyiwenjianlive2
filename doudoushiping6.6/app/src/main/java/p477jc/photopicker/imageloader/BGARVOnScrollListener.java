package p477jc.photopicker.imageloader;

import android.app.Activity;
import android.support.p022v7.widget.RecyclerView;

/* renamed from: jc.photopicker.imageloader.BGARVOnScrollListener */
/* loaded from: classes.dex */
public class BGARVOnScrollListener extends RecyclerView.OnScrollListener {
    private Activity mActivity;

    public BGARVOnScrollListener(Activity activity) {
        this.mActivity = activity;
    }

    @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (i == 0) {
            BGAImage.resume(this.mActivity);
        } else if (i == 1) {
            BGAImage.pause(this.mActivity);
        }
    }
}
