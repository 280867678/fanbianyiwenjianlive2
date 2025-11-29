package com.niming.weipa.update;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class UpdateAppDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private UpdateAppDialogFragment f32508b;

    /* renamed from: c */
    private View f32509c;

    /* renamed from: d */
    private View f32510d;

    /* renamed from: e */
    private View f32511e;

    @UiThread
    public UpdateAppDialogFragment_ViewBinding(final UpdateAppDialogFragment updateAppDialogFragment, View view) {
        this.f32508b = updateAppDialogFragment;
        updateAppDialogFragment.tvDesText = (TextView) Utils.m34300b(view, R.id.tv_des_text, "field 'tvDesText'", TextView.class);
        View a = Utils.m34304a(view, (int) R.id.fl_update_btn, "field 'tvUpdateBtn' and method 'onViewClicked'");
        updateAppDialogFragment.tvUpdateBtn = (TextView) Utils.m34298c(a, R.id.fl_update_btn, "field 'tvUpdateBtn'", TextView.class);
        this.f32509c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UpdateAppDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                updateAppDialogFragment.onViewClicked(view2);
            }
        });
        View a2 = Utils.m34304a(view, (int) R.id.tv_next_time, "field 'tvNextTime' and method 'onViewClicked'");
        updateAppDialogFragment.tvNextTime = (TextView) Utils.m34298c(a2, R.id.tv_next_time, "field 'tvNextTime'", TextView.class);
        this.f32510d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UpdateAppDialogFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                updateAppDialogFragment.onViewClicked(view2);
            }
        });
        updateAppDialogFragment.rlTop = (CardView) Utils.m34300b(view, R.id.rl_top, "field 'rlTop'", CardView.class);
        updateAppDialogFragment.llUpdateProgress = (LinearLayout) Utils.m34300b(view, R.id.ll_update_progress, "field 'llUpdateProgress'", LinearLayout.class);
        updateAppDialogFragment.progressBar = (ProgressBar) Utils.m34300b(view, R.id.progress, "field 'progressBar'", ProgressBar.class);
        updateAppDialogFragment.tvProgress = (TextView) Utils.m34300b(view, R.id.tv_progress, "field 'tvProgress'", TextView.class);
        updateAppDialogFragment.tvVersion = (TextView) Utils.m34300b(view, R.id.tvVersion, "field 'tvVersion'", TextView.class);
        View a3 = Utils.m34304a(view, (int) R.id.iv_notice_close, "method 'onViewClicked'");
        this.f32511e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UpdateAppDialogFragment_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                updateAppDialogFragment.onViewClicked(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        UpdateAppDialogFragment updateAppDialogFragment = this.f32508b;
        if (updateAppDialogFragment != null) {
            this.f32508b = null;
            updateAppDialogFragment.tvDesText = null;
            updateAppDialogFragment.tvUpdateBtn = null;
            updateAppDialogFragment.tvNextTime = null;
            updateAppDialogFragment.rlTop = null;
            updateAppDialogFragment.llUpdateProgress = null;
            updateAppDialogFragment.progressBar = null;
            updateAppDialogFragment.tvProgress = null;
            updateAppDialogFragment.tvVersion = null;
            this.f32509c.setOnClickListener(null);
            this.f32509c = null;
            this.f32510d.setOnClickListener(null);
            this.f32510d = null;
            this.f32511e.setOnClickListener(null);
            this.f32511e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
