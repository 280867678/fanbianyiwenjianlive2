package com.niming.weipa.ui.vip.dialog_fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.c;
import butterknife.internal.e;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class GetVipCardDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private GetVipCardDialogFragment f9221b;

    /* renamed from: c  reason: collision with root package name */
    private View f9222c;

    /* renamed from: d  reason: collision with root package name */
    private View f9223d;

    /* loaded from: classes2.dex */
    class a extends c {
        final /* synthetic */ GetVipCardDialogFragment o0;

        a(GetVipCardDialogFragment getVipCardDialogFragment) {
            this.o0 = getVipCardDialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    /* loaded from: classes2.dex */
    class b extends c {
        final /* synthetic */ GetVipCardDialogFragment o0;

        b(GetVipCardDialogFragment getVipCardDialogFragment) {
            this.o0 = getVipCardDialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onViewClicked(view);
        }
    }

    @UiThread
    public GetVipCardDialogFragment_ViewBinding(GetVipCardDialogFragment getVipCardDialogFragment, View view) {
        this.f9221b = getVipCardDialogFragment;
        getVipCardDialogFragment.ivGetCardBg = (ImageView) e.c(view, R.id.iv_get_card_bg, "field 'ivGetCardBg'", ImageView.class);
        getVipCardDialogFragment.ivGetCardTip = (ImageView) e.c(view, R.id.iv_get_card_tip, "field 'ivGetCardTip'", ImageView.class);
        getVipCardDialogFragment.ivGetCardIcon = (ImageView) e.c(view, R.id.iv_get_card_icon, "field 'ivGetCardIcon'", ImageView.class);
        getVipCardDialogFragment.tvDesc = (TextView) e.c(view, R.id.tv_desc, "field 'tvDesc'", TextView.class);
        View a2 = e.a(view, (int) R.id.iv_sure, "field 'ivSure' and method 'onViewClicked'");
        getVipCardDialogFragment.ivSure = (ImageView) e.a(a2, R.id.iv_sure, "field 'ivSure'", ImageView.class);
        this.f9222c = a2;
        a2.setOnClickListener(new a(getVipCardDialogFragment));
        View a3 = e.a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        getVipCardDialogFragment.ivNoticeClose = (ImageView) e.a(a3, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f9223d = a3;
        a3.setOnClickListener(new b(getVipCardDialogFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        GetVipCardDialogFragment getVipCardDialogFragment = this.f9221b;
        if (getVipCardDialogFragment != null) {
            this.f9221b = null;
            getVipCardDialogFragment.ivGetCardBg = null;
            getVipCardDialogFragment.ivGetCardTip = null;
            getVipCardDialogFragment.ivGetCardIcon = null;
            getVipCardDialogFragment.tvDesc = null;
            getVipCardDialogFragment.ivSure = null;
            getVipCardDialogFragment.ivNoticeClose = null;
            this.f9222c.setOnClickListener(null);
            this.f9222c = null;
            this.f9223d.setOnClickListener(null);
            this.f9223d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
