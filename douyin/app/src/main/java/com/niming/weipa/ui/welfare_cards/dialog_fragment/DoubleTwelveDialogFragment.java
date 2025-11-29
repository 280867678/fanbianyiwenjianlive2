package com.niming.weipa.ui.welfare_cards.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class DoubleTwelveDialogFragment extends BaseDialogFragment {
    private ImageView q0;
    private boolean r0;
    private boolean s0;
    private float t0;
    private String u0;
    e v0;

    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DoubleTwelveDialogFragment.this.q0.setVisibility(0);
        }
    }

    /* loaded from: classes2.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e eVar = DoubleTwelveDialogFragment.this.v0;
            if (eVar != null) {
                eVar.a();
            }
            DoubleTwelveDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* loaded from: classes2.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DoubleTwelveDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: c  reason: collision with root package name */
        private String f9247c;

        /* renamed from: a  reason: collision with root package name */
        private boolean f9245a = true;

        /* renamed from: b  reason: collision with root package name */
        private boolean f9246b = true;

        /* renamed from: d  reason: collision with root package name */
        private float f9248d = 0.5f;

        public d a(String str) {
            this.f9247c = str;
            return this;
        }

        public d b(boolean z) {
            this.f9246b = z;
            return this;
        }

        public d a(boolean z) {
            this.f9245a = z;
            return this;
        }

        public d a(float f) {
            this.f9248d = f;
            return this;
        }

        public DoubleTwelveDialogFragment a() {
            return DoubleTwelveDialogFragment.b(this);
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DoubleTwelveDialogFragment b(d dVar) {
        Bundle bundle = new Bundle();
        bundle.putString("dialogBg", dVar.f9247c);
        bundle.putFloat("dimamount", dVar.f9248d);
        bundle.putBoolean("isCancelableOutside", dVar.f9246b);
        bundle.putBoolean("isCancelable", dVar.f9245a);
        DoubleTwelveDialogFragment doubleTwelveDialogFragment = new DoubleTwelveDialogFragment();
        doubleTwelveDialogFragment.setArguments(bundle);
        return doubleTwelveDialogFragment;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), DoubleTwelveDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_double_twelve;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.t0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.r0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.s0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.u0 = bundle.getString("dialogBg");
            this.s0 = bundle.getBoolean("isCancelableOutside", true);
            this.r0 = bundle.getBoolean("isCancelable", true);
            this.t0 = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = (ImageView) view.findViewById(R.id.iv_notice_close);
        ImageView imageView = (ImageView) view.findViewById(R.id.ivBg);
        com.niming.framework.image.a.a(imageView).a(this.u0).a(imageView);
        imageView.postDelayed(new a(), 300L);
        imageView.setOnClickListener(new b());
        this.q0.setOnClickListener(new c());
    }

    public DoubleTwelveDialogFragment a(BaseDialogFragment.a aVar) {
        this.o0 = aVar;
        return this;
    }

    public DoubleTwelveDialogFragment a(e eVar) {
        this.v0 = eVar;
        return this;
    }
}
