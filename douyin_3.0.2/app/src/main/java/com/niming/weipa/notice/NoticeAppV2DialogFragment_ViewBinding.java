package com.niming.weipa.notice;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* loaded from: classes2.dex */
public class NoticeAppV2DialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private NoticeAppV2DialogFragment f27089b;

    /* renamed from: c */
    private View f27090c;

    /* renamed from: d */
    private View f27091d;

    @UiThread
    public NoticeAppV2DialogFragment_ViewBinding(final NoticeAppV2DialogFragment noticeAppV2DialogFragment, View view) {
        this.f27089b = noticeAppV2DialogFragment;
        noticeAppV2DialogFragment.tvTitle = (TextView) Utils.m30443b(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
        noticeAppV2DialogFragment.tvOfficialSite = (TextView) Utils.m30443b(view, R.id.tvOfficialSite, "field 'tvOfficialSite'", TextView.class);
        noticeAppV2DialogFragment.rlTop = (CardView) Utils.m30443b(view, R.id.rl_top, "field 'rlTop'", CardView.class);
        View a = Utils.m30447a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        noticeAppV2DialogFragment.ivNoticeClose = (ImageView) Utils.m30441c(a, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f27090c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.notice.NoticeAppV2DialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                noticeAppV2DialogFragment.onViewClicked(view2);
            }
        });
        noticeAppV2DialogFragment.tvNoticeContent = (TextView) Utils.m30443b(view, R.id.tvNoticeContent, "field 'tvNoticeContent'", TextView.class);
        View a2 = Utils.m30447a(view, (int) R.id.tv_update_btn, "method 'onViewClicked'");
        this.f27091d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.notice.NoticeAppV2DialogFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                noticeAppV2DialogFragment.onViewClicked(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = this.f27089b;
        if (noticeAppV2DialogFragment != null) {
            this.f27089b = null;
            noticeAppV2DialogFragment.tvTitle = null;
            noticeAppV2DialogFragment.tvOfficialSite = null;
            noticeAppV2DialogFragment.rlTop = null;
            noticeAppV2DialogFragment.ivNoticeClose = null;
            noticeAppV2DialogFragment.tvNoticeContent = null;
            this.f27090c.setOnClickListener(null);
            this.f27090c = null;
            this.f27091d.setOnClickListener(null);
            this.f27091d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
