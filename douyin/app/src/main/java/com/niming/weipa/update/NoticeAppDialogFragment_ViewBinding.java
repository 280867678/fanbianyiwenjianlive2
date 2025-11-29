package com.niming.weipa.update;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.c;
import butterknife.internal.e;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class NoticeAppDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private NoticeAppDialogFragment f9253b;

    /* renamed from: c  reason: collision with root package name */
    private View f9254c;

    /* renamed from: d  reason: collision with root package name */
    private View f9255d;

    /* loaded from: classes2.dex */
    class a extends c {
        final /* synthetic */ NoticeAppDialogFragment o0;

        a(NoticeAppDialogFragment noticeAppDialogFragment) {
            this.o0 = noticeAppDialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    /* loaded from: classes2.dex */
    class b extends c {
        final /* synthetic */ NoticeAppDialogFragment o0;

        b(NoticeAppDialogFragment noticeAppDialogFragment) {
            this.o0 = noticeAppDialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    @UiThread
    public NoticeAppDialogFragment_ViewBinding(NoticeAppDialogFragment noticeAppDialogFragment, View view) {
        this.f9253b = noticeAppDialogFragment;
        noticeAppDialogFragment.tvDesText = (TextView) e.c(view, R.id.tv_des_text, "field 'tvDesText'", TextView.class);
        noticeAppDialogFragment.tvTitle = (TextView) e.c(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
        noticeAppDialogFragment.tvEnTitle = (TextView) e.c(view, R.id.tv_en_title, "field 'tvEnTitle'", TextView.class);
        View a2 = e.a(view, (int) R.id.fl_update_btn, "field 'tvUpdateBtn' and method 'onViewClicked'");
        noticeAppDialogFragment.tvUpdateBtn = (TextView) e.a(a2, R.id.fl_update_btn, "field 'tvUpdateBtn'", TextView.class);
        this.f9254c = a2;
        a2.setOnClickListener(new a(noticeAppDialogFragment));
        noticeAppDialogFragment.rlTop = (CardView) e.c(view, R.id.rl_top, "field 'rlTop'", CardView.class);
        View a3 = e.a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        noticeAppDialogFragment.ivNoticeClose = (ImageView) e.a(a3, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f9255d = a3;
        a3.setOnClickListener(new b(noticeAppDialogFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        NoticeAppDialogFragment noticeAppDialogFragment = this.f9253b;
        if (noticeAppDialogFragment != null) {
            this.f9253b = null;
            noticeAppDialogFragment.tvDesText = null;
            noticeAppDialogFragment.tvTitle = null;
            noticeAppDialogFragment.tvEnTitle = null;
            noticeAppDialogFragment.tvUpdateBtn = null;
            noticeAppDialogFragment.rlTop = null;
            noticeAppDialogFragment.ivNoticeClose = null;
            this.f9254c.setOnClickListener(null);
            this.f9254c = null;
            this.f9255d.setOnClickListener(null);
            this.f9255d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
