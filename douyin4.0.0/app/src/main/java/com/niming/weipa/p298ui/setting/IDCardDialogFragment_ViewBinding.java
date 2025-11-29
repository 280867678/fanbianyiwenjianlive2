package com.niming.weipa.p298ui.setting;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.setting.IDCardDialogFragment_ViewBinding */
/* loaded from: classes2.dex */
public class IDCardDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private IDCardDialogFragment f32135b;

    /* renamed from: c */
    private View f32136c;

    @UiThread
    public IDCardDialogFragment_ViewBinding(final IDCardDialogFragment iDCardDialogFragment, View view) {
        this.f32135b = iDCardDialogFragment;
        iDCardDialogFragment.ivAvatar = (ImageView) Utils.m34300b(view, R.id.ivAvatar, "field 'ivAvatar'", ImageView.class);
        iDCardDialogFragment.tvUserName = (TextView) Utils.m34300b(view, R.id.tvUserName, "field 'tvUserName'", TextView.class);
        iDCardDialogFragment.ivQRCode = (ImageView) Utils.m34300b(view, R.id.ivQRCode, "field 'ivQRCode'", ImageView.class);
        iDCardDialogFragment.rootContainer = (LinearLayout) Utils.m34300b(view, R.id.rootContainer, "field 'rootContainer'", LinearLayout.class);
        iDCardDialogFragment.tvWebsiteAddress = (TextView) Utils.m34300b(view, R.id.tvWebsiteAddress, "field 'tvWebsiteAddress'", TextView.class);
        iDCardDialogFragment.tvMyCode = (TextView) Utils.m34300b(view, R.id.tvMyCode, "field 'tvMyCode'", TextView.class);
        View a = Utils.m34304a(view, (int) R.id.tv_save_id_card, "method 'onViewClicked'");
        this.f32136c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.setting.IDCardDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                iDCardDialogFragment.onViewClicked();
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        IDCardDialogFragment iDCardDialogFragment = this.f32135b;
        if (iDCardDialogFragment != null) {
            this.f32135b = null;
            iDCardDialogFragment.ivAvatar = null;
            iDCardDialogFragment.tvUserName = null;
            iDCardDialogFragment.ivQRCode = null;
            iDCardDialogFragment.rootContainer = null;
            iDCardDialogFragment.tvWebsiteAddress = null;
            iDCardDialogFragment.tvMyCode = null;
            this.f32136c.setOnClickListener(null);
            this.f32136c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
