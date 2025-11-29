package com.pedaily.p308yc.ycdialoglib.bottomLayout;

import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.p019v4.app.FragmentManager;
import android.view.View;

/* renamed from: com.pedaily.yc.ycdialoglib.bottomLayout.BottomDialogFragment */
/* loaded from: classes4.dex */
public class BottomDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    private static final String f38494a = "bottom_layout_res";

    /* renamed from: b */
    private static final String f38495b = "bottom_height";

    /* renamed from: c */
    private static final String f38496c = "bottom_dim";

    /* renamed from: d */
    private static final String f38497d = "bottom_cancel_outside";

    /* renamed from: e */
    private FragmentManager f38498e;

    /* renamed from: f */
    private boolean f38499f = super.mo34102d();

    /* renamed from: g */
    private String f38500g = super.mo34101e();

    /* renamed from: h */
    private float f38501h = super.mo34104c();

    /* renamed from: i */
    private int f38502i = super.mo34107b();
    @AbstractC0203aa

    /* renamed from: j */
    private int f38503j;

    /* renamed from: k */
    private AbstractC11255a f38504k;

    /* renamed from: com.pedaily.yc.ycdialoglib.bottomLayout.BottomDialogFragment$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11255a {
        /* renamed from: a */
        void m34098a(View view);
    }

    /* renamed from: b */
    public static BottomDialogFragment m34105b(FragmentManager fragmentManager) {
        BottomDialogFragment bottomDialogFragment = new BottomDialogFragment();
        bottomDialogFragment.m34103c(fragmentManager);
        return bottomDialogFragment;
    }

    @Override // com.pedaily.p308yc.ycdialoglib.bottomLayout.BaseDialogFragment, android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f38503j = bundle.getInt(f38494a);
            this.f38502i = bundle.getInt(f38495b);
            this.f38501h = bundle.getFloat(f38496c);
            this.f38499f = bundle.getBoolean(f38497d);
        }
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(f38494a, this.f38503j);
        bundle.putInt(f38495b, this.f38502i);
        bundle.putFloat(f38496c, this.f38501h);
        bundle.putBoolean(f38497d, this.f38499f);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.pedaily.p308yc.ycdialoglib.bottomLayout.BaseDialogFragment
    /* renamed from: a */
    public void mo34111a(View view) {
        AbstractC11255a aVar = this.f38504k;
        if (aVar != null) {
            aVar.m34098a(view);
        }
    }

    @Override // com.pedaily.p308yc.ycdialoglib.bottomLayout.BaseDialogFragment
    /* renamed from: a */
    public int mo34114a() {
        return this.f38503j;
    }

    /* renamed from: c */
    public BottomDialogFragment m34103c(FragmentManager fragmentManager) {
        this.f38498e = fragmentManager;
        return this;
    }

    /* renamed from: a */
    public BottomDialogFragment m34110a(AbstractC11255a aVar) {
        this.f38504k = aVar;
        return this;
    }

    /* renamed from: a */
    public BottomDialogFragment m34112a(@AbstractC0203aa int i) {
        this.f38503j = i;
        return this;
    }

    /* renamed from: a */
    public BottomDialogFragment m34108a(boolean z) {
        this.f38499f = z;
        return this;
    }

    /* renamed from: a */
    public BottomDialogFragment m34109a(String str) {
        this.f38500g = str;
        return this;
    }

    /* renamed from: a */
    public BottomDialogFragment m34113a(float f) {
        this.f38501h = f;
        return this;
    }

    /* renamed from: b */
    public BottomDialogFragment m34106b(int i) {
        this.f38502i = i;
        return this;
    }

    @Override // com.pedaily.p308yc.ycdialoglib.bottomLayout.BaseDialogFragment
    /* renamed from: c */
    public float mo34104c() {
        return this.f38501h;
    }

    @Override // com.pedaily.p308yc.ycdialoglib.bottomLayout.BaseDialogFragment
    /* renamed from: b */
    public int mo34107b() {
        return this.f38502i;
    }

    @Override // com.pedaily.p308yc.ycdialoglib.bottomLayout.BaseDialogFragment
    /* renamed from: d */
    public boolean mo34102d() {
        return this.f38499f;
    }

    @Override // com.pedaily.p308yc.ycdialoglib.bottomLayout.BaseDialogFragment
    /* renamed from: e */
    public String mo34101e() {
        return this.f38500g;
    }

    /* renamed from: g */
    public BaseDialogFragment m34100g() {
        m34116a(this.f38498e);
        return this;
    }

    /* renamed from: h */
    public void m34099h() {
        m34115f();
    }
}
