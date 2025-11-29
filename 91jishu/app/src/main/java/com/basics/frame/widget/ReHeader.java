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
import com.basics.frame.base.ApplicationC3325b;
import com.scwang.smart.refresh.layout.p351a.AbstractC6188d;
import com.scwang.smart.refresh.layout.p351a.AbstractC6189e;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p352b.C6193c;
import com.scwang.smart.refresh.layout.p352b.EnumC6192b;
import java.util.List;
import java.util.Random;
import p063c.p089d.p090a.C1438e;
import p063c.p089d.p090a.C1439f;
import p063c.p089d.p090a.p092k.C1449b;

/* loaded from: classes.dex */
public class ReHeader extends RelativeLayout implements AbstractC6188d {

    /* renamed from: a */
    private List<C1449b> f13611a = ApplicationC3325b.f13554a.m14602g().m20691b();

    /* renamed from: b */
    private TextView f13612b;

    /* renamed from: c */
    private ImageView f13613c;

    /* renamed from: d */
    private AnimationDrawable f13614d;

    /* renamed from: com.basics.frame.widget.ReHeader$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C3332a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13615a;

        static {
            int[] iArr = new int[EnumC6192b.values().length];
            f13615a = iArr;
            try {
                iArr[EnumC6192b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13615a[EnumC6192b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ReHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View inflate = LayoutInflater.from(getContext()).inflate(C1439f.f6651i, (ViewGroup) this, false);
        this.f13612b = (TextView) inflate.findViewById(C1438e.f6634g);
        ImageView imageView = (ImageView) inflate.findViewById(C1438e.f6633f);
        this.f13613c = imageView;
        this.f13614d = (AnimationDrawable) imageView.getDrawable();
        addView(inflate);
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: a */
    public void mo5075a(AbstractC6190f abstractC6190f, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: d */
    public void mo5073d(float f, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: e */
    public boolean mo5072e() {
        return false;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: g */
    public int mo5071g(AbstractC6190f abstractC6190f, boolean z) {
        return 500;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    public C6193c getSpinnerStyle() {
        return C6193c.f25058a;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    public View getView() {
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: i */
    public void mo5070i(boolean z, float f, int i, int i2, int i3) {
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: j */
    public void mo5069j(AbstractC6189e abstractC6189e, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6205i
    /* renamed from: n */
    public void mo5068n(AbstractC6190f abstractC6190f, EnumC6192b enumC6192b, EnumC6192b enumC6192b2) {
        List<C1449b> list;
        int i = C3332a.f13615a[enumC6192b2.ordinal()];
        if ((i != 1 && i != 2) || (list = this.f13611a) == null || list.size() == 0) {
            return;
        }
        this.f13612b.setText(this.f13611a.get(new Random().nextInt(this.f13611a.size())).m20693a());
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: o */
    public void mo5067o(AbstractC6190f abstractC6190f, int i, int i2) {
        this.f13614d.start();
    }

    @Override // com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    public void setPrimaryColors(int... iArr) {
    }
}
