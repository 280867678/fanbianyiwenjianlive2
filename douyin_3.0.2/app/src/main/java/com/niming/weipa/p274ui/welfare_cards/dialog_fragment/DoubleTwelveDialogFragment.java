package com.niming.weipa.p274ui.welfare_cards.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.image.GlideApp;

/* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment */
/* loaded from: classes2.dex */
public class DoubleTwelveDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    AbstractC5459b f28942b;

    /* renamed from: c */
    private ImageView f28943c;

    /* renamed from: d */
    private boolean f28944d;

    /* renamed from: e */
    private boolean f28945e;

    /* renamed from: f */
    private float f28946f;

    /* renamed from: g */
    private String f28947g;

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5459b {
        /* renamed from: a */
        void mo6618a();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_double_twelve;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static DoubleTwelveDialogFragment m6629b(C5458a aVar) {
        Bundle bundle = new Bundle();
        bundle.putString("dialogBg", aVar.f28952c);
        bundle.putFloat("dimamount", aVar.f28953d);
        bundle.putBoolean("isCancelableOutside", aVar.f28951b);
        bundle.putBoolean("isCancelable", aVar.f28950a);
        DoubleTwelveDialogFragment doubleTwelveDialogFragment = new DoubleTwelveDialogFragment();
        doubleTwelveDialogFragment.setArguments(bundle);
        return doubleTwelveDialogFragment;
    }

    /* renamed from: c */
    public void m6628c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f28947g = bundle.getString("dialogBg");
            this.f28945e = bundle.getBoolean("isCancelableOutside", true);
            this.f28944d = bundle.getBoolean("isCancelable", true);
            this.f28946f = bundle.getFloat("dimamount", 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f28944d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f28945e;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f28946f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f28943c = (ImageView) view.findViewById(R.id.iv_notice_close);
        ImageView imageView = (ImageView) view.findViewById(R.id.ivBg);
        GlideApp.m9649a(imageView).mo9425b(this.f28947g).m25366a(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (DoubleTwelveDialogFragment.this.f28942b != null) {
                    DoubleTwelveDialogFragment.this.f28942b.mo6618a();
                }
                DoubleTwelveDialogFragment.this.dismissAllowingStateLoss();
            }
        });
        this.f28943c.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                DoubleTwelveDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: a */
    public DoubleTwelveDialogFragment m6632a(BaseDialogFragment.AbstractC4743a aVar) {
        this.f26509a = aVar;
        return this;
    }

    /* renamed from: a */
    public DoubleTwelveDialogFragment m6630a(AbstractC5459b bVar) {
        this.f28942b = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C5458a {

        /* renamed from: c */
        private String f28952c;

        /* renamed from: a */
        private boolean f28950a = true;

        /* renamed from: b */
        private boolean f28951b = true;

        /* renamed from: d */
        private float f28953d = 0.5f;

        /* renamed from: a */
        public C5458a m6624a(String str) {
            this.f28952c = str;
            return this;
        }

        /* renamed from: a */
        public C5458a m6623a(boolean z) {
            this.f28950a = z;
            return this;
        }

        /* renamed from: b */
        public C5458a m6621b(boolean z) {
            this.f28951b = z;
            return this;
        }

        /* renamed from: a */
        public C5458a m6626a(float f) {
            this.f28953d = f;
            return this;
        }

        /* renamed from: a */
        public DoubleTwelveDialogFragment m6627a() {
            return DoubleTwelveDialogFragment.m6629b(this);
        }
    }
}
