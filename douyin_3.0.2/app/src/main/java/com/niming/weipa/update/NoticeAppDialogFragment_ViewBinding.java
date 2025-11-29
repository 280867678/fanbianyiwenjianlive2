package com.niming.weipa.update;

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
public class NoticeAppDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private NoticeAppDialogFragment f28998b;

    /* renamed from: c */
    private View f28999c;

    /* renamed from: d */
    private View f29000d;

    @UiThread
    public NoticeAppDialogFragment_ViewBinding(final NoticeAppDialogFragment noticeAppDialogFragment, View view) {
        this.f28998b = noticeAppDialogFragment;
        noticeAppDialogFragment.tvDesText = (TextView) Utils.m30443b(view, R.id.tv_des_text, "field 'tvDesText'", TextView.class);
        noticeAppDialogFragment.tvTitle = (TextView) Utils.m30443b(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
        noticeAppDialogFragment.tvEnTitle = (TextView) Utils.m30443b(view, R.id.tv_en_title, "field 'tvEnTitle'", TextView.class);
        View a = Utils.m30447a(view, (int) R.id.fl_update_btn, "field 'tvUpdateBtn' and method 'onViewClicked'");
        noticeAppDialogFragment.tvUpdateBtn = (TextView) Utils.m30441c(a, R.id.fl_update_btn, "field 'tvUpdateBtn'", TextView.class);
        this.f28999c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.NoticeAppDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                noticeAppDialogFragment.onViewClicked(view2);
            }
        });
        noticeAppDialogFragment.rlTop = (CardView) Utils.m30443b(view, R.id.rl_top, "field 'rlTop'", CardView.class);
        View a2 = Utils.m30447a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        noticeAppDialogFragment.ivNoticeClose = (ImageView) Utils.m30441c(a2, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f29000d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.NoticeAppDialogFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                noticeAppDialogFragment.onViewClicked(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        NoticeAppDialogFragment noticeAppDialogFragment = this.f28998b;
        if (noticeAppDialogFragment != null) {
            this.f28998b = null;
            noticeAppDialogFragment.tvDesText = null;
            noticeAppDialogFragment.tvTitle = null;
            noticeAppDialogFragment.tvEnTitle = null;
            noticeAppDialogFragment.tvUpdateBtn = null;
            noticeAppDialogFragment.rlTop = null;
            noticeAppDialogFragment.ivNoticeClose = null;
            this.f28999c.setOnClickListener(null);
            this.f28999c = null;
            this.f29000d.setOnClickListener(null);
            this.f29000d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
