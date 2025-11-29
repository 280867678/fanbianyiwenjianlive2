package com.niming.weipa.update;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* loaded from: classes2.dex */
public class UpdateAppDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private UpdateAppDialogFragment f29021b;

    /* renamed from: c */
    private View f29022c;

    /* renamed from: d */
    private View f29023d;

    /* renamed from: e */
    private View f29024e;

    @UiThread
    public UpdateAppDialogFragment_ViewBinding(final UpdateAppDialogFragment updateAppDialogFragment, View view) {
        this.f29021b = updateAppDialogFragment;
        updateAppDialogFragment.tvDesText = (TextView) Utils.m30443b(view, R.id.tv_des_text, "field 'tvDesText'", TextView.class);
        View a = Utils.m30447a(view, (int) R.id.fl_update_btn, "field 'tvUpdateBtn' and method 'onViewClicked'");
        updateAppDialogFragment.tvUpdateBtn = (TextView) Utils.m30441c(a, R.id.fl_update_btn, "field 'tvUpdateBtn'", TextView.class);
        this.f29022c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UpdateAppDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                updateAppDialogFragment.onViewClicked(view2);
            }
        });
        View a2 = Utils.m30447a(view, (int) R.id.tv_update_btn_web, "field 'tvUpdateBtnWeb' and method 'onViewClicked'");
        updateAppDialogFragment.tvUpdateBtnWeb = (TextView) Utils.m30441c(a2, R.id.tv_update_btn_web, "field 'tvUpdateBtnWeb'", TextView.class);
        this.f29023d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UpdateAppDialogFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                updateAppDialogFragment.onViewClicked(view2);
            }
        });
        updateAppDialogFragment.rlTop = (CardView) Utils.m30443b(view, R.id.rl_top, "field 'rlTop'", CardView.class);
        View a3 = Utils.m30447a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        updateAppDialogFragment.ivNoticeClose = (ImageView) Utils.m30441c(a3, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f29024e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UpdateAppDialogFragment_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                updateAppDialogFragment.onViewClicked(view2);
            }
        });
        updateAppDialogFragment.llUpdateProgress = (LinearLayout) Utils.m30443b(view, R.id.ll_update_progress, "field 'llUpdateProgress'", LinearLayout.class);
        updateAppDialogFragment.progressBar = (ProgressBar) Utils.m30443b(view, R.id.progress, "field 'progressBar'", ProgressBar.class);
        updateAppDialogFragment.tvProgress = (TextView) Utils.m30443b(view, R.id.tv_progress, "field 'tvProgress'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        UpdateAppDialogFragment updateAppDialogFragment = this.f29021b;
        if (updateAppDialogFragment != null) {
            this.f29021b = null;
            updateAppDialogFragment.tvDesText = null;
            updateAppDialogFragment.tvUpdateBtn = null;
            updateAppDialogFragment.tvUpdateBtnWeb = null;
            updateAppDialogFragment.rlTop = null;
            updateAppDialogFragment.ivNoticeClose = null;
            updateAppDialogFragment.llUpdateProgress = null;
            updateAppDialogFragment.progressBar = null;
            updateAppDialogFragment.tvProgress = null;
            this.f29022c.setOnClickListener(null);
            this.f29022c = null;
            this.f29023d.setOnClickListener(null);
            this.f29023d = null;
            this.f29024e.setOnClickListener(null);
            this.f29024e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
