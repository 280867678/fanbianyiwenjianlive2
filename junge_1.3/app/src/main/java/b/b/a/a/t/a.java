package b.b.a.a.t;

import a.b.i.r;
import a.h.b.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import b.b.a.a.b;
import b.b.a.a.r.o;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class a extends r {

    /* renamed from: g  reason: collision with root package name */
    public static final int[][] f2304g = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: e  reason: collision with root package name */
    public ColorStateList f2305e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2306f;

    public a(Context context, AttributeSet attributeSet) {
        super(b.b.a.a.c0.a.a.a(context, attributeSet, R.attr.radioButtonStyle, 2131821216), attributeSet, R.attr.radioButtonStyle);
        Context context2 = getContext();
        TypedArray d2 = o.d(context2, attributeSet, b.p, R.attr.radioButtonStyle, 2131821216, new int[0]);
        if (d2.hasValue(0)) {
            g.M(this, b.b.a.a.a.w(context2, d2, 0));
        }
        this.f2306f = d2.getBoolean(1, false);
        d2.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f2305e == null) {
            int v = b.b.a.a.a.v(this, R.attr.colorControlActivated);
            int v2 = b.b.a.a.a.v(this, R.attr.colorOnSurface);
            int v3 = b.b.a.a.a.v(this, R.attr.colorSurface);
            int[][] iArr = f2304g;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = b.b.a.a.a.E(v3, v, 1.0f);
            iArr2[1] = b.b.a.a.a.E(v3, v2, 0.54f);
            iArr2[2] = b.b.a.a.a.E(v3, v2, 0.38f);
            iArr2[3] = b.b.a.a.a.E(v3, v2, 0.38f);
            this.f2305e = new ColorStateList(iArr, iArr2);
        }
        return this.f2305e;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2306f && g.u(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f2306f = z;
        g.M(this, z ? getMaterialThemeColorsTintList() : null);
    }
}
