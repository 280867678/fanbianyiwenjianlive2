package com.seven.movie.smallweb.mvp.p105ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.smallweb.C5529R;

/* renamed from: com.seven.movie.smallweb.mvp.ui.activity.SmallWebActivity_ViewBinding */
/* loaded from: classes3.dex */
public class SmallWebActivity_ViewBinding implements Unbinder {
    private SmallWebActivity target;

    @UiThread
    public SmallWebActivity_ViewBinding(SmallWebActivity smallWebActivity) {
        this(smallWebActivity, smallWebActivity.getWindow().getDecorView());
    }

    @UiThread
    public SmallWebActivity_ViewBinding(SmallWebActivity smallWebActivity, View view) {
        this.target = smallWebActivity;
        smallWebActivity.imgClose = (ImageView) Utils.findRequiredViewAsType(view, C5529R.C5534id.img_close, "field 'imgClose'", ImageView.class);
        smallWebActivity.content = (RelativeLayout) Utils.findRequiredViewAsType(view, C5529R.C5534id.content, "field 'content'", RelativeLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SmallWebActivity smallWebActivity = this.target;
        if (smallWebActivity != null) {
            this.target = null;
            smallWebActivity.imgClose = null;
            smallWebActivity.content = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
