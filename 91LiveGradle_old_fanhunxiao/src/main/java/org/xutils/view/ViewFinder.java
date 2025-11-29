package org.xutils.view;

import android.app.Activity;
import android.view.View;

final class ViewFinder {
    private Activity activity;
    private View view;

    public ViewFinder(View view2) {
        this.view = view2;
    }

    public ViewFinder(Activity activity2) {
        this.activity = activity2;
    }

    public View findViewById(int i) {
        View view2 = this.view;
        if (view2 != null) {
            return view2.findViewById(i);
        }
        Activity activity2 = this.activity;
        if (activity2 != null) {
            return activity2.findViewById(i);
        }
        return null;
    }

    public View findViewByInfo(ViewInfo viewInfo) {
        return findViewById(viewInfo.value, viewInfo.parentId);
    }

    public View findViewById(int i, int i2) {
        View findViewById = i2 > 0 ? findViewById(i2) : null;
        if (findViewById != null) {
            return findViewById.findViewById(i);
        }
        return findViewById(i);
    }
}
