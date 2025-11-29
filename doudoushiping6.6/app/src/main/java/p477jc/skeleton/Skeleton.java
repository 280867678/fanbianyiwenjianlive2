package p477jc.skeleton;

import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import p477jc.skeleton.RecyclerViewSkeletonScreen;
import p477jc.skeleton.ViewSkeletonScreen;

/* renamed from: jc.skeleton.Skeleton */
/* loaded from: classes.dex */
public class Skeleton {
    public static RecyclerViewSkeletonScreen.Builder bind(RecyclerView recyclerView) {
        return new RecyclerViewSkeletonScreen.Builder(recyclerView);
    }

    public static ViewSkeletonScreen.Builder bind(View view) {
        return new ViewSkeletonScreen.Builder(view);
    }
}
