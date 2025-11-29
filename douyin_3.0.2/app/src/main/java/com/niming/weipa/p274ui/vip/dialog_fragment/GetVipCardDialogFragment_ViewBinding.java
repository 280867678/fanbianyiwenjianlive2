package com.niming.weipa.p274ui.vip.dialog_fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.vip.dialog_fragment.GetVipCardDialogFragment_ViewBinding */
/* loaded from: classes2.dex */
public class GetVipCardDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private GetVipCardDialogFragment f28838b;

    /* renamed from: c */
    private View f28839c;

    /* renamed from: d */
    private View f28840d;

    @UiThread
    public GetVipCardDialogFragment_ViewBinding(final GetVipCardDialogFragment getVipCardDialogFragment, View view) {
        this.f28838b = getVipCardDialogFragment;
        getVipCardDialogFragment.ivGetCardBg = (ImageView) Utils.m30443b(view, R.id.iv_get_card_bg, "field 'ivGetCardBg'", ImageView.class);
        getVipCardDialogFragment.ivGetCardTip = (ImageView) Utils.m30443b(view, R.id.iv_get_card_tip, "field 'ivGetCardTip'", ImageView.class);
        getVipCardDialogFragment.ivGetCardIcon = (ImageView) Utils.m30443b(view, R.id.iv_get_card_icon, "field 'ivGetCardIcon'", ImageView.class);
        getVipCardDialogFragment.tvDesc = (TextView) Utils.m30443b(view, R.id.tv_desc, "field 'tvDesc'", TextView.class);
        View a = Utils.m30447a(view, (int) R.id.iv_sure, "field 'ivSure' and method 'onViewClicked'");
        getVipCardDialogFragment.ivSure = (ImageView) Utils.m30441c(a, R.id.iv_sure, "field 'ivSure'", ImageView.class);
        this.f28839c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.vip.dialog_fragment.GetVipCardDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                getVipCardDialogFragment.onViewClicked(view2);
            }
        });
        View a2 = Utils.m30447a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        getVipCardDialogFragment.ivNoticeClose = (ImageView) Utils.m30441c(a2, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f28840d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.vip.dialog_fragment.GetVipCardDialogFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                getVipCardDialogFragment.onViewClicked(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        GetVipCardDialogFragment getVipCardDialogFragment = this.f28838b;
        if (getVipCardDialogFragment != null) {
            this.f28838b = null;
            getVipCardDialogFragment.ivGetCardBg = null;
            getVipCardDialogFragment.ivGetCardTip = null;
            getVipCardDialogFragment.ivGetCardIcon = null;
            getVipCardDialogFragment.tvDesc = null;
            getVipCardDialogFragment.ivSure = null;
            getVipCardDialogFragment.ivNoticeClose = null;
            this.f28839c.setOnClickListener(null);
            this.f28839c = null;
            this.f28840d.setOnClickListener(null);
            this.f28840d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
