package com.niming.weipa.p298ui.welfare_cards.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.image.GlideApp;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment */
/* loaded from: classes2.dex */
public class DoubleTwelveDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    AbstractC6496b f32428a;

    /* renamed from: b */
    private ImageView f32429b;

    /* renamed from: d */
    private boolean f32430d;

    /* renamed from: e */
    private boolean f32431e;

    /* renamed from: f */
    private float f32432f;

    /* renamed from: g */
    private String f32433g;

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6496b {
        /* renamed from: a */
        void mo6793a();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_double_twelve;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static DoubleTwelveDialogFragment m6803b(C6495a aVar) {
        Bundle bundle = new Bundle();
        bundle.putString("dialogBg", aVar.f32439c);
        bundle.putFloat("dimamount", aVar.f32440d);
        bundle.putBoolean("isCancelableOutside", aVar.f32438b);
        bundle.putBoolean("isCancelable", aVar.f32437a);
        DoubleTwelveDialogFragment doubleTwelveDialogFragment = new DoubleTwelveDialogFragment();
        doubleTwelveDialogFragment.setArguments(bundle);
        return doubleTwelveDialogFragment;
    }

    /* renamed from: a */
    public void m6808a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f32433g = bundle.getString("dialogBg");
            this.f32431e = bundle.getBoolean("isCancelableOutside", true);
            this.f32430d = bundle.getBoolean("isCancelable", true);
            this.f32432f = bundle.getFloat("dimamount", 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f32430d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f32431e;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f32432f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f32429b = (ImageView) view.findViewById(R.id.iv_notice_close);
        ImageView imageView = (ImageView) view.findViewById(R.id.ivBg);
        GlideApp.m12029a(imageView).mo11805b(this.f32433g).m28499a(imageView);
        imageView.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment.1
            @Override // java.lang.Runnable
            public void run() {
                DoubleTwelveDialogFragment.this.f32429b.setVisibility(0);
            }
        }, 300L);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (DoubleTwelveDialogFragment.this.f32428a != null) {
                    DoubleTwelveDialogFragment.this.f32428a.mo6793a();
                }
                DoubleTwelveDialogFragment.this.dismissAllowingStateLoss();
            }
        });
        this.f32429b.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                DoubleTwelveDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: a */
    public DoubleTwelveDialogFragment m6807a(BaseDialogFragment.AbstractC5141a aVar) {
        this.f28716c = aVar;
        return this;
    }

    /* renamed from: a */
    public DoubleTwelveDialogFragment m6805a(AbstractC6496b bVar) {
        this.f32428a = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C6495a {

        /* renamed from: c */
        private String f32439c;

        /* renamed from: a */
        private boolean f32437a = true;

        /* renamed from: b */
        private boolean f32438b = true;

        /* renamed from: d */
        private float f32440d = 0.5f;

        /* renamed from: a */
        public C6495a m6799a(String str) {
            this.f32439c = str;
            return this;
        }

        /* renamed from: a */
        public C6495a m6798a(boolean z) {
            this.f32437a = z;
            return this;
        }

        /* renamed from: b */
        public C6495a m6796b(boolean z) {
            this.f32438b = z;
            return this;
        }

        /* renamed from: a */
        public C6495a m6801a(float f) {
            this.f32440d = f;
            return this;
        }

        /* renamed from: a */
        public DoubleTwelveDialogFragment m6802a() {
            return DoubleTwelveDialogFragment.m6803b(this);
        }
    }
}
