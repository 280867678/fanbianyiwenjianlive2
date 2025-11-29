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
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class NoticeAppV2DialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private NoticeAppV2DialogFragment f29381b;

    /* renamed from: c */
    private View f29382c;

    /* renamed from: d */
    private View f29383d;

    @UiThread
    public NoticeAppV2DialogFragment_ViewBinding(final NoticeAppV2DialogFragment noticeAppV2DialogFragment, View view) {
        this.f29381b = noticeAppV2DialogFragment;
        noticeAppV2DialogFragment.tvTitle = (TextView) Utils.m34300b(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
        noticeAppV2DialogFragment.rlTop = (CardView) Utils.m34300b(view, R.id.rl_top, "field 'rlTop'", CardView.class);
        View a = Utils.m34304a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        noticeAppV2DialogFragment.ivNoticeClose = (ImageView) Utils.m34298c(a, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f29382c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.notice.NoticeAppV2DialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                noticeAppV2DialogFragment.onViewClicked(view2);
            }
        });
        noticeAppV2DialogFragment.tvNoticeContent = (TextView) Utils.m34300b(view, R.id.tvNoticeContent, "field 'tvNoticeContent'", TextView.class);
        View a2 = Utils.m34304a(view, (int) R.id.tv_update_btn, "method 'onViewClicked'");
        this.f29383d = a2;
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
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = this.f29381b;
        if (noticeAppV2DialogFragment != null) {
            this.f29381b = null;
            noticeAppV2DialogFragment.tvTitle = null;
            noticeAppV2DialogFragment.rlTop = null;
            noticeAppV2DialogFragment.ivNoticeClose = null;
            noticeAppV2DialogFragment.tvNoticeContent = null;
            this.f29382c.setOnClickListener(null);
            this.f29382c = null;
            this.f29383d.setOnClickListener(null);
            this.f29383d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
