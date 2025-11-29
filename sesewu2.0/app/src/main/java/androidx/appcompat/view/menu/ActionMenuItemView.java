package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import tencent.p271i.C2348b;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuView;
import tencent.p457o.ShowableListMenu;
import tencent.p488p.ActionMenuPresenter;
import tencent.p488p.ForwardingListener;

/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements MenuView.AbstractC3582a, View.OnClickListener, ActionMenuView.AbstractC0032a {

    /* renamed from: f */
    public MenuItemImpl f121f;

    /* renamed from: g */
    public CharSequence f122g;

    /* renamed from: h */
    public Drawable f123h;

    /* renamed from: i */
    public MenuBuilder.AbstractC3573b f124i;

    /* renamed from: j */
    public ForwardingListener f125j;

    /* renamed from: k */
    public AbstractC0025b f126k;

    /* renamed from: l */
    public boolean f127l;

    /* renamed from: m */
    public boolean f128m;

    /* renamed from: n */
    public int f129n;

    /* renamed from: o */
    public int f130o;

    /* renamed from: p */
    public int f131p;

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    /* loaded from: classes.dex */
    public class C0024a extends ForwardingListener {
        public C0024a() {
            super(ActionMenuItemView.this);
        }

        @Override // tencent.p488p.ForwardingListener
        /* renamed from: b */
        public ShowableListMenu mo5075b() {
            ActionMenuPresenter.C4228a aVar;
            AbstractC0025b bVar = ActionMenuItemView.this.f126k;
            if (bVar == null || (aVar = ActionMenuPresenter.this.f16655v) == null) {
                return null;
            }
            return aVar.m6632a();
        }

        @Override // tencent.p488p.ForwardingListener
        /* renamed from: c */
        public boolean mo5074c() {
            ShowableListMenu b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            MenuBuilder.AbstractC3573b bVar = actionMenuItemView.f124i;
            return bVar != null && bVar.mo6652a(actionMenuItemView.f121f) && (b = mo5075b()) != null && b.isShowing();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0025b {
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0032a
    /* renamed from: a */
    public boolean mo5219a() {
        return m12542e();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0032a
    /* renamed from: b */
    public boolean mo5218b() {
        return m12542e() && this.f121f.getIcon() == null;
    }

    @Override // tencent.p457o.MenuView.AbstractC3582a
    /* renamed from: d */
    public void mo6624d(MenuItemImpl iVar, int i) {
        this.f121f = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.getTitleCondensed());
        setId(iVar.f15157a);
        setVisibility(iVar.isVisible() ? 0 : 8);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.f125j == null) {
            this.f125j = new C0024a();
        }
    }

    /* renamed from: e */
    public boolean m12542e() {
        return !TextUtils.isEmpty(getText());
    }

    /* renamed from: f */
    public final boolean m12541f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    /* renamed from: g */
    public final void m12540g() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f122g);
        if (this.f123h != null) {
            if (!((this.f121f.f15181y & 4) == 4) || (!this.f127l && !this.f128m)) {
                z = false;
            }
        }
        boolean z3 = z2 & z;
        CharSequence charSequence = null;
        setText(z3 ? this.f122g : null);
        CharSequence charSequence2 = this.f121f.f15173q;
        if (TextUtils.isEmpty(charSequence2)) {
            setContentDescription(z3 ? null : this.f121f.f15161e);
        } else {
            setContentDescription(charSequence2);
        }
        CharSequence charSequence3 = this.f121f.f15174r;
        if (TextUtils.isEmpty(charSequence3)) {
            if (!z3) {
                charSequence = this.f121f.f15161e;
            }
            setTooltipText(charSequence);
            return;
        }
        setTooltipText(charSequence3);
    }

    @Override // tencent.p457o.MenuView.AbstractC3582a
    public MenuItemImpl getItemData() {
        return this.f121f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MenuBuilder.AbstractC3573b bVar = this.f124i;
        if (bVar != null) {
            bVar.mo6652a(this.f121f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f127l = m12541f();
        m12540g();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean e = m12542e();
        if (e && (i4 = this.f130o) >= 0) {
            super.setPadding(i4, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        if (mode == Integer.MIN_VALUE) {
            i3 = Math.min(size, this.f129n);
        } else {
            i3 = this.f129n;
        }
        if (mode != 1073741824 && this.f129n > 0 && measuredWidth < i3) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
        }
        if (!e && this.f123h != null) {
            super.setPadding((getMeasuredWidth() - this.f123h.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener wVar;
        if (!this.f121f.hasSubMenu() || (wVar = this.f125j) == null || !wVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.f128m != z) {
            this.f128m = z;
            MenuItemImpl iVar = this.f121f;
            if (iVar != null) {
                iVar.f15170n.m6665p();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f123h = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f131p;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        m12540g();
    }

    public void setItemInvoker(MenuBuilder.AbstractC3573b bVar) {
        this.f124i = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.f130o = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC0025b bVar) {
        this.f126k = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f122g = charSequence;
        m12540g();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.f127l = m12541f();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2348b.f10442c, i, 0);
        this.f129n = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f131p = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f130o = -1;
        setSaveEnabled(false);
    }
}
