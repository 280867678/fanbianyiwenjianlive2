package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.ms.banner.view.BannerViewPager;
import com.seven.movie.commonres.widget.UploadView;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.R;

/* loaded from: classes14.dex */
public class WorksListNewActivity_ViewBinding implements Unbinder {
    private WorksListNewActivity target;
    private View view7f0b046b;

    @UiThread
    public WorksListNewActivity_ViewBinding(WorksListNewActivity worksListNewActivity) {
        this(worksListNewActivity, worksListNewActivity.getWindow().getDecorView());
    }

    @UiThread
    public WorksListNewActivity_ViewBinding(final WorksListNewActivity worksListNewActivity, View view) {
        this.target = worksListNewActivity;
        worksListNewActivity.ivBack = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_back, "field 'ivBack'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_edit, "field 'tvEdit' and method 'onClick'");
        worksListNewActivity.tvEdit = (TextView) Utils.castView(findRequiredView, R.id.tv_edit, "field 'tvEdit'", TextView.class);
        this.view7f0b046b = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.WorksListNewActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                worksListNewActivity.onClick(view2);
            }
        });
        worksListNewActivity.viewpager = (BannerViewPager) Utils.findRequiredViewAsType(view, R.id.viewpager, "field 'viewpager'", BannerViewPager.class);
        worksListNewActivity.vStatus = Utils.findRequiredView(view, R.id.v_status, "field 'vStatus'");
        worksListNewActivity.upView = (UploadView) Utils.findRequiredViewAsType(view, R.id.up_view, "field 'upView'", UploadView.class);
        worksListNewActivity.smLayout = (SmartTabLayout) Utils.findRequiredViewAsType(view, R.id.sm_layout, "field 'smLayout'", SmartTabLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        WorksListNewActivity worksListNewActivity = this.target;
        if (worksListNewActivity != null) {
            this.target = null;
            worksListNewActivity.ivBack = null;
            worksListNewActivity.tvEdit = null;
            worksListNewActivity.viewpager = null;
            worksListNewActivity.vStatus = null;
            worksListNewActivity.upView = null;
            worksListNewActivity.smLayout = null;
            this.view7f0b046b.setOnClickListener(null);
            this.view7f0b046b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
