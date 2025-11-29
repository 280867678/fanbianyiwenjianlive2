package com.niming.weipa.notice;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class PrivatePhotoDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private PrivatePhotoDialogFragment f29397b;

    /* renamed from: c */
    private View f29398c;

    /* renamed from: d */
    private View f29399d;

    @UiThread
    public PrivatePhotoDialogFragment_ViewBinding(final PrivatePhotoDialogFragment privatePhotoDialogFragment, View view) {
        this.f29397b = privatePhotoDialogFragment;
        privatePhotoDialogFragment.ivHuangguan = (ImageView) Utils.m34300b(view, R.id.ivHuangguan, "field 'ivHuangguan'", ImageView.class);
        privatePhotoDialogFragment.tvContent = (TextView) Utils.m34300b(view, R.id.tvContent, "field 'tvContent'", TextView.class);
        View a = Utils.m34304a(view, (int) R.id.tvMakeSure, "field 'tvMakeSure' and method 'onMyClick'");
        privatePhotoDialogFragment.tvMakeSure = (TextView) Utils.m34298c(a, R.id.tvMakeSure, "field 'tvMakeSure'", TextView.class);
        this.f29398c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.notice.PrivatePhotoDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                privatePhotoDialogFragment.onMyClick(view2);
            }
        });
        privatePhotoDialogFragment.rl_top = Utils.m34304a(view, (int) R.id.rl_top, "field 'rl_top'");
        View a2 = Utils.m34304a(view, (int) R.id.ivCancel, "method 'onMyClick'");
        this.f29399d = a2;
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
        PrivatePhotoDialogFragment privatePhotoDialogFragment = this.f29397b;
        if (privatePhotoDialogFragment != null) {
            this.f29397b = null;
            privatePhotoDialogFragment.ivHuangguan = null;
            privatePhotoDialogFragment.tvContent = null;
            privatePhotoDialogFragment.tvMakeSure = null;
            privatePhotoDialogFragment.rl_top = null;
            this.f29398c.setOnClickListener(null);
            this.f29398c = null;
            this.f29399d.setOnClickListener(null);
            this.f29399d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
