package com.niming.weipa.update;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* loaded from: classes2.dex */
public class UploadProofDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private UploadProofDialogFragment f29050b;

    /* renamed from: c */
    private View f29051c;

    /* renamed from: d */
    private View f29052d;

    /* renamed from: e */
    private View f29053e;

    /* renamed from: f */
    private View f29054f;

    /* renamed from: g */
    private View f29055g;

    /* renamed from: h */
    private View f29056h;

    /* renamed from: i */
    private View f29057i;

    /* renamed from: j */
    private View f29058j;

    @UiThread
    public UploadProofDialogFragment_ViewBinding(final UploadProofDialogFragment uploadProofDialogFragment, View view) {
        this.f29050b = uploadProofDialogFragment;
        View a = Utils.m30447a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        uploadProofDialogFragment.ivNoticeClose = (ImageView) Utils.m30441c(a, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f29051c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        uploadProofDialogFragment.flProofContainerOne = (FrameLayout) Utils.m30443b(view, R.id.flProofContainerOne, "field 'flProofContainerOne'", FrameLayout.class);
        uploadProofDialogFragment.flProofContainerTwo = (FrameLayout) Utils.m30443b(view, R.id.flProofContainerTwo, "field 'flProofContainerTwo'", FrameLayout.class);
        View a2 = Utils.m30447a(view, (int) R.id.ivProofOne, "field 'ivProofOne' and method 'onViewClicked'");
        uploadProofDialogFragment.ivProofOne = (ImageView) Utils.m30441c(a2, R.id.ivProofOne, "field 'ivProofOne'", ImageView.class);
        this.f29052d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a3 = Utils.m30447a(view, (int) R.id.ivProofTwo, "field 'ivProofTwo' and method 'onViewClicked'");
        uploadProofDialogFragment.ivProofTwo = (ImageView) Utils.m30441c(a3, R.id.ivProofTwo, "field 'ivProofTwo'", ImageView.class);
        this.f29053e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a4 = Utils.m30447a(view, (int) R.id.ivDeleteProofOne, "field 'ivDeleteProofOne' and method 'onViewClicked'");
        uploadProofDialogFragment.ivDeleteProofOne = (ImageView) Utils.m30441c(a4, R.id.ivDeleteProofOne, "field 'ivDeleteProofOne'", ImageView.class);
        this.f29054f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a5 = Utils.m30447a(view, (int) R.id.ivDeleteProofTwo, "field 'ivDeleteProofTwo' and method 'onViewClicked'");
        uploadProofDialogFragment.ivDeleteProofTwo = (ImageView) Utils.m30441c(a5, R.id.ivDeleteProofTwo, "field 'ivDeleteProofTwo'", ImageView.class);
        this.f29055g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a6 = Utils.m30447a(view, (int) R.id.flProofContainerAdd, "field 'flProofContainerAdd' and method 'onViewClicked'");
        uploadProofDialogFragment.flProofContainerAdd = (FrameLayout) Utils.m30441c(a6, R.id.flProofContainerAdd, "field 'flProofContainerAdd'", FrameLayout.class);
        this.f29056h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.6
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a7 = Utils.m30447a(view, (int) R.id.tvUploadProof, "field 'tvUploadProof' and method 'onViewClicked'");
        uploadProofDialogFragment.tvUploadProof = (TextView) Utils.m30441c(a7, R.id.tvUploadProof, "field 'tvUploadProof'", TextView.class);
        this.f29057i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.7
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a8 = Utils.m30447a(view, (int) R.id.ivDemo, "method 'onViewClicked'");
        this.f29058j = a8;
        a8.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.8
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        UploadProofDialogFragment uploadProofDialogFragment = this.f29050b;
        if (uploadProofDialogFragment != null) {
            this.f29050b = null;
            uploadProofDialogFragment.ivNoticeClose = null;
            uploadProofDialogFragment.flProofContainerOne = null;
            uploadProofDialogFragment.flProofContainerTwo = null;
            uploadProofDialogFragment.ivProofOne = null;
            uploadProofDialogFragment.ivProofTwo = null;
            uploadProofDialogFragment.ivDeleteProofOne = null;
            uploadProofDialogFragment.ivDeleteProofTwo = null;
            uploadProofDialogFragment.flProofContainerAdd = null;
            uploadProofDialogFragment.tvUploadProof = null;
            this.f29051c.setOnClickListener(null);
            this.f29051c = null;
            this.f29052d.setOnClickListener(null);
            this.f29052d = null;
            this.f29053e.setOnClickListener(null);
            this.f29053e = null;
            this.f29054f.setOnClickListener(null);
            this.f29054f = null;
            this.f29055g.setOnClickListener(null);
            this.f29055g = null;
            this.f29056h.setOnClickListener(null);
            this.f29056h = null;
            this.f29057i.setOnClickListener(null);
            this.f29057i = null;
            this.f29058j.setOnClickListener(null);
            this.f29058j = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
