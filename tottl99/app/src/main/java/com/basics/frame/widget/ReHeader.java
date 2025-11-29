package com.basics.frame.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.basics.frame.base.ApplicationC3307b;
import com.scwang.smart.refresh.layout.p352a.AbstractC6161d;
import com.scwang.smart.refresh.layout.p352a.AbstractC6162e;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p353b.C6166c;
import com.scwang.smart.refresh.layout.p353b.EnumC6165b;
import java.util.List;
import java.util.Random;
import p063c.p089d.p090a.C1420e;
import p063c.p089d.p090a.C1421f;
import p063c.p089d.p090a.p092k.C1431b;

/* loaded from: classes.dex */
public class ReHeader extends RelativeLayout implements AbstractC6161d {

    /* renamed from: a */
    private List<C1431b> f13605a = ApplicationC3307b.f13548a.mo12204g().mo6756b();

    /* renamed from: b */
    private TextView f13606b;

    /* renamed from: c */
    private ImageView f13607c;

    /* renamed from: d */
    private AnimationDrawable f13608d;

    /* renamed from: com.basics.frame.widget.ReHeader$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C3314a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13609a;

        static {
            int[] iArr = new int[EnumC6165b.values().length];
            f13609a = iArr;
            try {
                iArr[EnumC6165b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13609a[EnumC6165b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ReHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View inflate = LayoutInflater.from(getContext()).inflate(C1421f.f6645i, (ViewGroup) this, false);
        this.f13606b = (TextView) inflate.findViewById(C1420e.f6628g);
        ImageView imageView = (ImageView) inflate.findViewById(C1420e.f6627f);
        this.f13607c = imageView;
        this.f13608d = (AnimationDrawable) imageView.getDrawable();
        addView(inflate);
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: a */
    public void mo12531a(AbstractC6163f abstractC6163f, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: d */
    public void mo12532d(float f, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: e */
    public boolean mo12533e() {
        return false;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: g */
    public int mo12534g(AbstractC6163f abstractC6163f, boolean z) {
        return 500;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    public C6166c getSpinnerStyle() {
        return C6166c.f22906a;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    public View getView() {
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: i */
    public void mo12537i(boolean z, float f, int i, int i2, int i3) {
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: j */
    public void mo12538j(AbstractC6162e abstractC6162e, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6178i
    /* renamed from: n */
    public void mo12539n(AbstractC6163f abstractC6163f, EnumC6165b enumC6165b, EnumC6165b enumC6165b2) {
        List<C1431b> list;
        int i = C3314a.f13609a[enumC6165b2.ordinal()];
        if ((i != 1 && i != 2) || (list = this.f13605a) == null || list.size() == 0) {
            return;
        }
        this.f13606b.setText(this.f13605a.get(new Random().nextInt(this.f13605a.size())).mo6751a());
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: o */
    public void mo12540o(AbstractC6163f abstractC6163f, int i, int i2) {
        this.f13608d.start();
    }

    @Override // com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    public void setPrimaryColors(int... iArr) {
    }
}
