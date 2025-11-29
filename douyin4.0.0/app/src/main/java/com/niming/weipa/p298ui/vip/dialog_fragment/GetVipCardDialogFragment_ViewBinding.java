package com.niming.weipa.p298ui.vip.dialog_fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.vip.dialog_fragment.GetVipCardDialogFragment_ViewBinding */
/* loaded from: classes2.dex */
public class GetVipCardDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private GetVipCardDialogFragment f32312b;

    /* renamed from: c */
    private View f32313c;

    /* renamed from: d */
    private View f32314d;

    @UiThread
    public GetVipCardDialogFragment_ViewBinding(final GetVipCardDialogFragment getVipCardDialogFragment, View view) {
        this.f32312b = getVipCardDialogFragment;
        getVipCardDialogFragment.ivGetCardBg = (ImageView) Utils.m34300b(view, R.id.iv_get_card_bg, "field 'ivGetCardBg'", ImageView.class);
        getVipCardDialogFragment.ivGetCardTip = (ImageView) Utils.m34300b(view, R.id.iv_get_card_tip, "field 'ivGetCardTip'", ImageView.class);
        getVipCardDialogFragment.ivGetCardIcon = (ImageView) Utils.m34300b(view, R.id.iv_get_card_icon, "field 'ivGetCardIcon'", ImageView.class);
        getVipCardDialogFragment.tvDesc = (TextView) Utils.m34300b(view, R.id.tv_desc, "field 'tvDesc'", TextView.class);
        View a = Utils.m34304a(view, (int) R.id.iv_sure, "field 'ivSure' and method 'onViewClicked'");
        getVipCardDialogFragment.ivSure = (ImageView) Utils.m34298c(a, R.id.iv_sure, "field 'ivSure'", ImageView.class);
        this.f32313c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.vip.dialog_fragment.GetVipCardDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                getVipCardDialogFragment.onViewClicked(view2);
            }
        });
        View a2 = Utils.m34304a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        getVipCardDialogFragment.ivNoticeClose = (ImageView) Utils.m34298c(a2, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f32314d = a2;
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
        GetVipCardDialogFragment getVipCardDialogFragment = this.f32312b;
        if (getVipCardDialogFragment != null) {
            this.f32312b = null;
            getVipCardDialogFragment.ivGetCardBg = null;
            getVipCardDialogFragment.ivGetCardTip = null;
            getVipCardDialogFragment.ivGetCardIcon = null;
            getVipCardDialogFragment.tvDesc = null;
            getVipCardDialogFragment.ivSure = null;
            getVipCardDialogFragment.ivNoticeClose = null;
            this.f32313c.setOnClickListener(null);
            this.f32313c = null;
            this.f32314d.setOnClickListener(null);
            this.f32314d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
