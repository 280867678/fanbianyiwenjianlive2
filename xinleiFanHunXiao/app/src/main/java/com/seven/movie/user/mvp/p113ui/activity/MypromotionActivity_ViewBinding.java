package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.user.C5749R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.MypromotionActivity_ViewBinding */
/* loaded from: classes6.dex */
public class MypromotionActivity_ViewBinding implements Unbinder {
    private MypromotionActivity target;
    private View view7f0b0159;

    @UiThread
    public MypromotionActivity_ViewBinding(MypromotionActivity mypromotionActivity) {
        this(mypromotionActivity, mypromotionActivity.getWindow().getDecorView());
    }

    @UiThread
    public MypromotionActivity_ViewBinding(final MypromotionActivity mypromotionActivity, View view) {
        this.target = mypromotionActivity;
        mypromotionActivity.tvUserTitleName = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_title_name, "field 'tvUserTitleName'", TextView.class);
        mypromotionActivity.tvUserTitleMobile = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_title_mobile, "field 'tvUserTitleMobile'", TextView.class);
        mypromotionActivity.tvUserTitleTime = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_user_title_time, "field 'tvUserTitleTime'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C5749R.C5754id.fl_search, "method 'onClick'");
        this.view7f0b0159 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MypromotionActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                mypromotionActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MypromotionActivity mypromotionActivity = this.target;
        if (mypromotionActivity != null) {
            this.target = null;
            mypromotionActivity.tvUserTitleName = null;
            mypromotionActivity.tvUserTitleMobile = null;
            mypromotionActivity.tvUserTitleTime = null;
            this.view7f0b0159.setOnClickListener(null);
            this.view7f0b0159 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
