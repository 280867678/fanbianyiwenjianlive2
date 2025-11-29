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
import com.basics.frame.base.ApplicationC3387b;
import com.scwang.smart.refresh.layout.p356a.AbstractC6530d;
import com.scwang.smart.refresh.layout.p356a.AbstractC6531e;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p357b.C6535c;
import com.scwang.smart.refresh.layout.p357b.EnumC6534b;
import java.util.List;
import java.util.Random;
import p063c.p089d.p090a.C1447e;
import p063c.p089d.p090a.C1448f;
import p063c.p089d.p090a.p092k.C1462b;

/* loaded from: classes.dex */
public class ReHeader extends RelativeLayout implements AbstractC6530d {

    /* renamed from: a */
    private List<C1462b> f13773a = ApplicationC3387b.f13696a.m15539g().m21731b();

    /* renamed from: b */
    private TextView f13774b;

    /* renamed from: c */
    private ImageView f13775c;

    /* renamed from: d */
    private AnimationDrawable f13776d;

    /* renamed from: com.basics.frame.widget.ReHeader$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C3400a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13777a;

        static {
            int[] iArr = new int[EnumC6534b.values().length];
            f13777a = iArr;
            try {
                iArr[EnumC6534b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13777a[EnumC6534b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ReHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View inflate = LayoutInflater.from(getContext()).inflate(C1448f.f6643j, (ViewGroup) this, false);
        this.f13774b = (TextView) inflate.findViewById(C1447e.f6625j);
        ImageView imageView = (ImageView) inflate.findViewById(C1447e.f6624i);
        this.f13775c = imageView;
        this.f13776d = (AnimationDrawable) imageView.getDrawable();
        addView(inflate);
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: a */
    public void mo5202a(AbstractC6532f abstractC6532f, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: c */
    public void mo5200c(float f, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: d */
    public boolean mo5199d() {
        return false;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: e */
    public int mo5198e(AbstractC6532f abstractC6532f, boolean z) {
        return 500;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: f */
    public void mo5197f(boolean z, float f, int i, int i2, int i3) {
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    public C6535c getSpinnerStyle() {
        return C6535c.f25816a;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    public View getView() {
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: h */
    public void mo5196h(AbstractC6531e abstractC6531e, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6547i
    /* renamed from: i */
    public void mo5195i(AbstractC6532f abstractC6532f, EnumC6534b enumC6534b, EnumC6534b enumC6534b2) {
        List<C1462b> list;
        int i = C3400a.f13777a[enumC6534b2.ordinal()];
        if ((i != 1 && i != 2) || (list = this.f13773a) == null || list.size() == 0) {
            return;
        }
        this.f13774b.setText(this.f13773a.get(new Random().nextInt(this.f13773a.size())).m21733a());
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: j */
    public void mo5194j(AbstractC6532f abstractC6532f, int i, int i2) {
        this.f13776d.start();
    }

    @Override // com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    public void setPrimaryColors(int... iArr) {
    }
}
