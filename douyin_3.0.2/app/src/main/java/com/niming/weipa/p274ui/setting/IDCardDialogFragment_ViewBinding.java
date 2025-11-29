package com.niming.weipa.p274ui.setting;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.setting.IDCardDialogFragment_ViewBinding */
/* loaded from: classes2.dex */
public class IDCardDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private IDCardDialogFragment f28714b;

    /* renamed from: c */
    private View f28715c;

    @UiThread
    public IDCardDialogFragment_ViewBinding(final IDCardDialogFragment iDCardDialogFragment, View view) {
        this.f28714b = iDCardDialogFragment;
        iDCardDialogFragment.ivAvatar = (ImageView) Utils.m30443b(view, R.id.ivAvatar, "field 'ivAvatar'", ImageView.class);
        iDCardDialogFragment.tvUserName = (TextView) Utils.m30443b(view, R.id.tvUserName, "field 'tvUserName'", TextView.class);
        iDCardDialogFragment.ivQRCode = (ImageView) Utils.m30443b(view, R.id.ivQRCode, "field 'ivQRCode'", ImageView.class);
        iDCardDialogFragment.rootContainer = (LinearLayout) Utils.m30443b(view, R.id.rootContainer, "field 'rootContainer'", LinearLayout.class);
        iDCardDialogFragment.tvWebsiteAddress = (TextView) Utils.m30443b(view, R.id.tvWebsiteAddress, "field 'tvWebsiteAddress'", TextView.class);
        View a = Utils.m30447a(view, (int) R.id.tv_save_id_card, "method 'onViewClicked'");
        this.f28715c = a;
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
        IDCardDialogFragment iDCardDialogFragment = this.f28714b;
        if (iDCardDialogFragment != null) {
            this.f28714b = null;
            iDCardDialogFragment.ivAvatar = null;
            iDCardDialogFragment.tvUserName = null;
            iDCardDialogFragment.ivQRCode = null;
            iDCardDialogFragment.rootContainer = null;
            iDCardDialogFragment.tvWebsiteAddress = null;
            this.f28715c.setOnClickListener(null);
            this.f28715c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
