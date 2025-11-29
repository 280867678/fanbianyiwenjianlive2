package com.niming.weipa.update;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class UpdateAppDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private UpdateAppDialogFragment f9261b;

    /* renamed from: c  reason: collision with root package name */
    private View f9262c;

    /* renamed from: d  reason: collision with root package name */
    private View f9263d;
    private View e;

    /* loaded from: classes2.dex */
    class a extends butterknife.internal.c {
        final /* synthetic */ UpdateAppDialogFragment o0;

        a(UpdateAppDialogFragment updateAppDialogFragment) {
            this.o0 = updateAppDialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    /* loaded from: classes2.dex */
    class b extends butterknife.internal.c {
        final /* synthetic */ UpdateAppDialogFragment o0;

        b(UpdateAppDialogFragment updateAppDialogFragment) {
            this.o0 = updateAppDialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    /* loaded from: classes2.dex */
    class c extends butterknife.internal.c {
        final /* synthetic */ UpdateAppDialogFragment o0;

        c(UpdateAppDialogFragment updateAppDialogFragment) {
            this.o0 = updateAppDialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    @UiThread
    public UpdateAppDialogFragment_ViewBinding(UpdateAppDialogFragment updateAppDialogFragment, View view) {
        this.f9261b = updateAppDialogFragment;
        updateAppDialogFragment.tvDesText = (TextView) e.c(view, R.id.tv_des_text, "field 'tvDesText'", TextView.class);
        View a2 = e.a(view, (int) R.id.fl_update_btn, "field 'tvUpdateBtn' and method 'onViewClicked'");
        updateAppDialogFragment.tvUpdateBtn = (TextView) e.a(a2, R.id.fl_update_btn, "field 'tvUpdateBtn'", TextView.class);
        this.f9262c = a2;
        a2.setOnClickListener(new a(updateAppDialogFragment));
        View a3 = e.a(view, (int) R.id.tv_next_time, "field 'tvNextTime' and method 'onViewClicked'");
        updateAppDialogFragment.tvNextTime = (TextView) e.a(a3, R.id.tv_next_time, "field 'tvNextTime'", TextView.class);
        this.f9263d = a3;
        a3.setOnClickListener(new b(updateAppDialogFragment));
        updateAppDialogFragment.rlTop = (CardView) e.c(view, R.id.rl_top, "field 'rlTop'", CardView.class);
        updateAppDialogFragment.llUpdateProgress = (LinearLayout) e.c(view, R.id.ll_update_progress, "field 'llUpdateProgress'", LinearLayout.class);
        updateAppDialogFragment.progressBar = (ProgressBar) e.c(view, R.id.progress, "field 'progressBar'", ProgressBar.class);
        updateAppDialogFragment.tvProgress = (TextView) e.c(view, R.id.tv_progress, "field 'tvProgress'", TextView.class);
        updateAppDialogFragment.tvVersion = (TextView) e.c(view, R.id.tvVersion, "field 'tvVersion'", TextView.class);
        View a4 = e.a(view, (int) R.id.iv_notice_close, "method 'onViewClicked'");
        this.e = a4;
        a4.setOnClickListener(new c(updateAppDialogFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        UpdateAppDialogFragment updateAppDialogFragment = this.f9261b;
        if (updateAppDialogFragment != null) {
            this.f9261b = null;
            updateAppDialogFragment.tvDesText = null;
            updateAppDialogFragment.tvUpdateBtn = null;
            updateAppDialogFragment.tvNextTime = null;
            updateAppDialogFragment.rlTop = null;
            updateAppDialogFragment.llUpdateProgress = null;
            updateAppDialogFragment.progressBar = null;
            updateAppDialogFragment.tvProgress = null;
            updateAppDialogFragment.tvVersion = null;
            this.f9262c.setOnClickListener(null);
            this.f9262c = null;
            this.f9263d.setOnClickListener(null);
            this.f9263d = null;
            this.e.setOnClickListener(null);
            this.e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
