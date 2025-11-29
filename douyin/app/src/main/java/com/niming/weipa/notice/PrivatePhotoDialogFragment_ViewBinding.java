package com.niming.weipa.notice;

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
public class PrivatePhotoDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private PrivatePhotoDialogFragment f8442b;

    /* renamed from: c  reason: collision with root package name */
    private View f8443c;

    /* renamed from: d  reason: collision with root package name */
    private View f8444d;

    /* loaded from: classes2.dex */
    class a extends c {
        final /* synthetic */ PrivatePhotoDialogFragment o0;

        a(PrivatePhotoDialogFragment privatePhotoDialogFragment) {
            this.o0 = privatePhotoDialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onMyClick(view);
        }
    }

    /* loaded from: classes2.dex */
    class b extends c {
        final /* synthetic */ PrivatePhotoDialogFragment o0;

        b(PrivatePhotoDialogFragment privatePhotoDialogFragment) {
            this.o0 = privatePhotoDialogFragment;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onMyClick(view);
        }
    }

    @UiThread
    public PrivatePhotoDialogFragment_ViewBinding(PrivatePhotoDialogFragment privatePhotoDialogFragment, View view) {
        this.f8442b = privatePhotoDialogFragment;
        privatePhotoDialogFragment.ivHuangguan = (ImageView) e.c(view, R.id.ivHuangguan, "field 'ivHuangguan'", ImageView.class);
        privatePhotoDialogFragment.tvContent = (TextView) e.c(view, R.id.tvContent, "field 'tvContent'", TextView.class);
        View a2 = e.a(view, (int) R.id.tvMakeSure, "field 'tvMakeSure' and method 'onMyClick'");
        privatePhotoDialogFragment.tvMakeSure = (TextView) e.a(a2, R.id.tvMakeSure, "field 'tvMakeSure'", TextView.class);
        this.f8443c = a2;
        a2.setOnClickListener(new a(privatePhotoDialogFragment));
        privatePhotoDialogFragment.rl_top = e.a(view, (int) R.id.rl_top, "field 'rl_top'");
        View a3 = e.a(view, (int) R.id.ivCancel, "method 'onMyClick'");
        this.f8444d = a3;
        a3.setOnClickListener(new b(privatePhotoDialogFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PrivatePhotoDialogFragment privatePhotoDialogFragment = this.f8442b;
        if (privatePhotoDialogFragment != null) {
            this.f8442b = null;
            privatePhotoDialogFragment.ivHuangguan = null;
            privatePhotoDialogFragment.tvContent = null;
            privatePhotoDialogFragment.tvMakeSure = null;
            privatePhotoDialogFragment.rl_top = null;
            this.f8443c.setOnClickListener(null);
            this.f8443c = null;
            this.f8444d.setOnClickListener(null);
            this.f8444d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
