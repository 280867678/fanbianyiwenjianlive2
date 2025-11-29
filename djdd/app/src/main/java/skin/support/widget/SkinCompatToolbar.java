package skin.support.widget;

import a.b.a.h0;
import a.b.a.p;
import android.content.Context;
import android.content.res.TypedArray;
import android.support.v7.widget.Toolbar;
import android.util.AttributeSet;
import j.a.b;
import j.a.e.a.d;

/* loaded from: classes.dex */
public class SkinCompatToolbar extends Toolbar implements g {
    private int Q;
    private int R;
    private int S;
    private a T;

    public SkinCompatToolbar(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void p() {
        this.S = c.a(this.S);
        if (this.S != 0) {
            setNavigationIcon(d.d(getContext(), this.S));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void q() {
        this.R = c.a(this.R);
        if (this.R != 0) {
            setSubtitleTextColor(d.a(getContext(), this.R));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r() {
        this.Q = c.a(this.Q);
        if (this.Q != 0) {
            setTitleTextColor(d.a(getContext(), this.Q));
        }
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.T;
        if (aVar != null) {
            aVar.a();
        }
        r();
        q();
        p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundResource(@p int i2) {
        SkinCompatToolbar.super.setBackgroundResource(i2);
        a aVar = this.T;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public void setNavigationIcon(@p int i2) {
        SkinCompatToolbar.super.setNavigationIcon(i2);
        this.S = i2;
        p();
    }

    public SkinCompatToolbar(Context context, @h0 AttributeSet attributeSet) {
        this(context, attributeSet, b.C0344b.toolbarStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatToolbar(Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = new a(this);
        this.T.a(attributeSet, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.l.Toolbar, i2, 0);
        this.S = obtainStyledAttributes.getResourceId(b.l.Toolbar_navigationIcon, 0);
        int resourceId = obtainStyledAttributes.getResourceId(b.l.Toolbar_titleTextAppearance, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(b.l.Toolbar_subtitleTextAppearance, 0);
        obtainStyledAttributes.recycle();
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, b.l.SkinTextAppearance);
            this.Q = obtainStyledAttributes2.getResourceId(b.l.SkinTextAppearance_android_textColor, 0);
            obtainStyledAttributes2.recycle();
        }
        if (resourceId2 != 0) {
            TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(resourceId2, b.l.SkinTextAppearance);
            this.R = obtainStyledAttributes3.getResourceId(b.l.SkinTextAppearance_android_textColor, 0);
            obtainStyledAttributes3.recycle();
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, b.l.Toolbar, i2, 0);
        if (obtainStyledAttributes4.hasValue(b.l.Toolbar_titleTextColor)) {
            this.Q = obtainStyledAttributes4.getResourceId(b.l.Toolbar_titleTextColor, 0);
        }
        if (obtainStyledAttributes4.hasValue(b.l.Toolbar_subtitleTextColor)) {
            this.R = obtainStyledAttributes4.getResourceId(b.l.Toolbar_subtitleTextColor, 0);
        }
        obtainStyledAttributes4.recycle();
        r();
        q();
        p();
    }
}
