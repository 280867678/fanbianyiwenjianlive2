package com.niming.weipa.notice;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* loaded from: classes2.dex */
public class PrivatePhotoDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private PrivatePhotoDialogFragment f27105b;

    /* renamed from: c */
    private View f27106c;

    /* renamed from: d */
    private View f27107d;

    @UiThread
    public PrivatePhotoDialogFragment_ViewBinding(final PrivatePhotoDialogFragment privatePhotoDialogFragment, View view) {
        this.f27105b = privatePhotoDialogFragment;
        privatePhotoDialogFragment.ivHuangguan = (ImageView) Utils.m30443b(view, R.id.ivHuangguan, "field 'ivHuangguan'", ImageView.class);
        privatePhotoDialogFragment.tvContent = (TextView) Utils.m30443b(view, R.id.tvContent, "field 'tvContent'", TextView.class);
        View a = Utils.m30447a(view, (int) R.id.tvMakeSure, "field 'tvMakeSure' and method 'onMyClick'");
        privatePhotoDialogFragment.tvMakeSure = (TextView) Utils.m30441c(a, R.id.tvMakeSure, "field 'tvMakeSure'", TextView.class);
        this.f27106c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.notice.PrivatePhotoDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                privatePhotoDialogFragment.onMyClick(view2);
            }
        });
        privatePhotoDialogFragment.rl_top = Utils.m30447a(view, (int) R.id.rl_top, "field 'rl_top'");
        View a2 = Utils.m30447a(view, (int) R.id.ivCancel, "method 'onMyClick'");
        this.f27107d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.notice.PrivatePhotoDialogFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                privatePhotoDialogFragment.onMyClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PrivatePhotoDialogFragment privatePhotoDialogFragment = this.f27105b;
        if (privatePhotoDialogFragment != null) {
            this.f27105b = null;
            privatePhotoDialogFragment.ivHuangguan = null;
            privatePhotoDialogFragment.tvContent = null;
            privatePhotoDialogFragment.tvMakeSure = null;
            privatePhotoDialogFragment.rl_top = null;
            this.f27106c.setOnClickListener(null);
            this.f27106c = null;
            this.f27107d.setOnClickListener(null);
            this.f27107d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
