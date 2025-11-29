package com.niming.weipa.notice;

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
public class NoticeAppV2DialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private NoticeAppV2DialogFragment f8439b;

    /* renamed from: c  reason: collision with root package name */
    private View f8440c;

    /* renamed from: d  reason: collision with root package name */
    private View f8441d;

    /* loaded from: classes2.dex */
    class a extends c {
        final /* synthetic */ NoticeAppV2DialogFragment o0;

        a(NoticeAppV2DialogFragment noticeAppV2DialogFragment) {
            this.o0 = noticeAppV2DialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    /* loaded from: classes2.dex */
    class b extends c {
        final /* synthetic */ NoticeAppV2DialogFragment o0;

        b(NoticeAppV2DialogFragment noticeAppV2DialogFragment) {
            this.o0 = noticeAppV2DialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    @UiThread
    public NoticeAppV2DialogFragment_ViewBinding(NoticeAppV2DialogFragment noticeAppV2DialogFragment, View view) {
        this.f8439b = noticeAppV2DialogFragment;
        noticeAppV2DialogFragment.tvTitle = (TextView) e.c(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
        noticeAppV2DialogFragment.rlTop = (CardView) e.c(view, R.id.rl_top, "field 'rlTop'", CardView.class);
        View a2 = e.a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        noticeAppV2DialogFragment.ivNoticeClose = (ImageView) e.a(a2, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f8440c = a2;
        a2.setOnClickListener(new a(noticeAppV2DialogFragment));
        noticeAppV2DialogFragment.tvNoticeContent = (TextView) e.c(view, R.id.tvNoticeContent, "field 'tvNoticeContent'", TextView.class);
        View a3 = e.a(view, (int) R.id.tv_update_btn, "method 'onViewClicked'");
        this.f8441d = a3;
        a3.setOnClickListener(new b(noticeAppV2DialogFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = this.f8439b;
        if (noticeAppV2DialogFragment != null) {
            this.f8439b = null;
            noticeAppV2DialogFragment.tvTitle = null;
            noticeAppV2DialogFragment.rlTop = null;
            noticeAppV2DialogFragment.ivNoticeClose = null;
            noticeAppV2DialogFragment.tvNoticeContent = null;
            this.f8440c.setOnClickListener(null);
            this.f8440c = null;
            this.f8441d.setOnClickListener(null);
            this.f8441d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
