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
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class UploadProofDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private UploadProofDialogFragment f32537b;

    /* renamed from: c */
    private View f32538c;

    /* renamed from: d */
    private View f32539d;

    /* renamed from: e */
    private View f32540e;

    /* renamed from: f */
    private View f32541f;

    /* renamed from: g */
    private View f32542g;

    /* renamed from: h */
    private View f32543h;

    /* renamed from: i */
    private View f32544i;

    /* renamed from: j */
    private View f32545j;

    @UiThread
    public UploadProofDialogFragment_ViewBinding(final UploadProofDialogFragment uploadProofDialogFragment, View view) {
        this.f32537b = uploadProofDialogFragment;
        View a = Utils.m34304a(view, (int) R.id.iv_notice_close, "field 'ivNoticeClose' and method 'onViewClicked'");
        uploadProofDialogFragment.ivNoticeClose = (ImageView) Utils.m34298c(a, R.id.iv_notice_close, "field 'ivNoticeClose'", ImageView.class);
        this.f32538c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        uploadProofDialogFragment.flProofContainerOne = (FrameLayout) Utils.m34300b(view, R.id.flProofContainerOne, "field 'flProofContainerOne'", FrameLayout.class);
        uploadProofDialogFragment.flProofContainerTwo = (FrameLayout) Utils.m34300b(view, R.id.flProofContainerTwo, "field 'flProofContainerTwo'", FrameLayout.class);
        View a2 = Utils.m34304a(view, (int) R.id.ivProofOne, "field 'ivProofOne' and method 'onViewClicked'");
        uploadProofDialogFragment.ivProofOne = (ImageView) Utils.m34298c(a2, R.id.ivProofOne, "field 'ivProofOne'", ImageView.class);
        this.f32539d = a2;
        a2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a3 = Utils.m34304a(view, (int) R.id.ivProofTwo, "field 'ivProofTwo' and method 'onViewClicked'");
        uploadProofDialogFragment.ivProofTwo = (ImageView) Utils.m34298c(a3, R.id.ivProofTwo, "field 'ivProofTwo'", ImageView.class);
        this.f32540e = a3;
        a3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a4 = Utils.m34304a(view, (int) R.id.ivDeleteProofOne, "field 'ivDeleteProofOne' and method 'onViewClicked'");
        uploadProofDialogFragment.ivDeleteProofOne = (ImageView) Utils.m34298c(a4, R.id.ivDeleteProofOne, "field 'ivDeleteProofOne'", ImageView.class);
        this.f32541f = a4;
        a4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a5 = Utils.m34304a(view, (int) R.id.ivDeleteProofTwo, "field 'ivDeleteProofTwo' and method 'onViewClicked'");
        uploadProofDialogFragment.ivDeleteProofTwo = (ImageView) Utils.m34298c(a5, R.id.ivDeleteProofTwo, "field 'ivDeleteProofTwo'", ImageView.class);
        this.f32542g = a5;
        a5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a6 = Utils.m34304a(view, (int) R.id.flProofContainerAdd, "field 'flProofContainerAdd' and method 'onViewClicked'");
        uploadProofDialogFragment.flProofContainerAdd = (FrameLayout) Utils.m34298c(a6, R.id.flProofContainerAdd, "field 'flProofContainerAdd'", FrameLayout.class);
        this.f32543h = a6;
        a6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.6
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a7 = Utils.m34304a(view, (int) R.id.tvUploadProof, "field 'tvUploadProof' and method 'onViewClicked'");
        uploadProofDialogFragment.tvUploadProof = (TextView) Utils.m34298c(a7, R.id.tvUploadProof, "field 'tvUploadProof'", TextView.class);
        this.f32544i = a7;
        a7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment_ViewBinding.7
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                uploadProofDialogFragment.onViewClicked(view2);
            }
        });
        View a8 = Utils.m34304a(view, (int) R.id.ivDemo, "method 'onViewClicked'");
        this.f32545j = a8;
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
        UploadProofDialogFragment uploadProofDialogFragment = this.f32537b;
        if (uploadProofDialogFragment != null) {
            this.f32537b = null;
            uploadProofDialogFragment.ivNoticeClose = null;
            uploadProofDialogFragment.flProofContainerOne = null;
            uploadProofDialogFragment.flProofContainerTwo = null;
            uploadProofDialogFragment.ivProofOne = null;
            uploadProofDialogFragment.ivProofTwo = null;
            uploadProofDialogFragment.ivDeleteProofOne = null;
            uploadProofDialogFragment.ivDeleteProofTwo = null;
            uploadProofDialogFragment.flProofContainerAdd = null;
            uploadProofDialogFragment.tvUploadProof = null;
            this.f32538c.setOnClickListener(null);
            this.f32538c = null;
            this.f32539d.setOnClickListener(null);
            this.f32539d = null;
            this.f32540e.setOnClickListener(null);
            this.f32540e = null;
            this.f32541f.setOnClickListener(null);
            this.f32541f = null;
            this.f32542g.setOnClickListener(null);
            this.f32542g = null;
            this.f32543h.setOnClickListener(null);
            this.f32543h = null;
            this.f32544i.setOnClickListener(null);
            this.f32544i = null;
            this.f32545j.setOnClickListener(null);
            this.f32545j = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
