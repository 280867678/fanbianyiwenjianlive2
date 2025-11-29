package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.NotExistActivity_ViewBinding */
/* loaded from: classes2.dex */
public class NotExistActivity_ViewBinding implements Unbinder {
    private NotExistActivity target;

    @UiThread
    public NotExistActivity_ViewBinding(NotExistActivity notExistActivity) {
        this(notExistActivity, notExistActivity.getWindow().getDecorView());
    }

    @UiThread
    public NotExistActivity_ViewBinding(NotExistActivity notExistActivity, View view) {
        this.target = notExistActivity;
        notExistActivity.imgEmpty = (ImageView) Utils.findRequiredViewAsType(view, C5080R.C5085id.img_empty, "field 'imgEmpty'", ImageView.class);
        notExistActivity.tvEmpty = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_empty, "field 'tvEmpty'", TextView.class);
        notExistActivity.tvBtnEmpty = (TextView) Utils.findRequiredViewAsType(view, C5080R.C5085id.tv_btn_empty, "field 'tvBtnEmpty'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        NotExistActivity notExistActivity = this.target;
        if (notExistActivity != null) {
            this.target = null;
            notExistActivity.imgEmpty = null;
            notExistActivity.tvEmpty = null;
            notExistActivity.tvBtnEmpty = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
