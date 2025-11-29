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
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ForwardingListener;
import androidx.appcompat.widget.TooltipCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements View.OnClickListener, MenuView.AbstractC0164a, ActionMenuView.AbstractC0180a {

    /* renamed from: e */
    private static final String f636e = "ActionMenuItemView";

    /* renamed from: m */
    private static final int f637m = 32;

    /* renamed from: a */
    MenuItemImpl f638a;

    /* renamed from: b */
    MenuBuilder.AbstractC0155b f639b;

    /* renamed from: c */
    AbstractC0147b f640c;

    /* renamed from: f */
    private CharSequence f641f;

    /* renamed from: g */
    private Drawable f642g;

    /* renamed from: h */
    private ForwardingListener f643h;

    /* renamed from: i */
    private boolean f644i;

    /* renamed from: j */
    private boolean f645j;

    /* renamed from: k */
    private int f646k;

    /* renamed from: l */
    private int f647l;

    /* renamed from: n */
    private int f648n;

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0147b {
        /* renamed from: a */
        public abstract ShowableListMenu mo43052a();
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public void mo17352a(boolean z, char c) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public boolean mo17354a() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: c */
    public boolean mo17350c() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setCheckable(boolean z) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setChecked(boolean z) {
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.f644i = m43278f();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ActionMenuItemView, i, 0);
        this.f646k = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.ActionMenuItemView_android_minWidth, 0);
        obtainStyledAttributes.recycle();
        this.f648n = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f647l = -1;
        setSaveEnabled(false);
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f644i = m43278f();
        m43277g();
    }

    /* renamed from: f */
    private boolean m43278f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.f647l = i;
        super.setPadding(i, i2, i3, i4);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public MenuItemImpl getItemData() {
        return this.f638a;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public void mo17353a(MenuItemImpl iVar, int i) {
        this.f638a = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.m43174a((MenuView.AbstractC0164a) this));
        setId(iVar.getItemId());
        setVisibility(iVar.isVisible() ? 0 : 8);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.f643h == null) {
            this.f643h = new C0146a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener sVar;
        if (!this.f638a.hasSubMenu() || (sVar = this.f643h) == null || !sVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MenuBuilder.AbstractC0155b bVar = this.f639b;
        if (bVar != null) {
            bVar.mo43045a(this.f638a);
        }
    }

    public void setItemInvoker(MenuBuilder.AbstractC0155b bVar) {
        this.f639b = bVar;
    }

    public void setPopupCallback(AbstractC0147b bVar) {
        this.f640c = bVar;
    }

    public void setExpandedFormat(boolean z) {
        if (this.f645j != z) {
            this.f645j = z;
            MenuItemImpl iVar = this.f638a;
            if (iVar != null) {
                iVar.m43158k();
            }
        }
    }

    /* renamed from: g */
    private void m43277g() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f641f);
        if (this.f642g != null && (!this.f638a.m43154o() || (!this.f644i && !this.f645j))) {
            z = false;
        }
        boolean z3 = z2 & z;
        CharSequence charSequence = null;
        setText(z3 ? this.f641f : null);
        CharSequence contentDescription = this.f638a.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z3 ? null : this.f638a.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f638a.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            if (!z3) {
                charSequence = this.f638a.getTitle();
            }
            TooltipCompat.m42678a(this, charSequence);
            return;
        }
        TooltipCompat.m42678a(this, tooltipText);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setIcon(Drawable drawable) {
        this.f642g = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f648n;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            int i2 = this.f648n;
            if (intrinsicHeight > i2) {
                intrinsicWidth = (int) (intrinsicWidth * (i2 / intrinsicHeight));
                intrinsicHeight = i2;
            }
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        }
        setCompoundDrawables(drawable, null, null, null);
        m43277g();
    }

    /* renamed from: b */
    public boolean m43279b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setTitle(CharSequence charSequence) {
        this.f641f = charSequence;
        m43277g();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0180a
    /* renamed from: d */
    public boolean mo43034d() {
        return m43279b() && this.f638a.getIcon() == null;
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0180a
    /* renamed from: e */
    public boolean mo43033e() {
        return m43279b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean b = m43279b();
        if (b && (i4 = this.f647l) >= 0) {
            super.setPadding(i4, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        if (mode == Integer.MIN_VALUE) {
            i3 = Math.min(size, this.f646k);
        } else {
            i3 = this.f646k;
        }
        if (mode != 1073741824 && this.f646k > 0 && measuredWidth < i3) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
        }
        if (!b && this.f642g != null) {
            super.setPadding((getMeasuredWidth() - this.f642g.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    /* loaded from: classes.dex */
    private class C0146a extends ForwardingListener {
        public C0146a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: a */
        public ShowableListMenu mo42393a() {
            if (ActionMenuItemView.this.f640c != null) {
                return ActionMenuItemView.this.f640c.mo43052a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: b */
        protected boolean mo42392b() {
            ShowableListMenu a;
            return ActionMenuItemView.this.f639b != null && ActionMenuItemView.this.f639b.mo43045a(ActionMenuItemView.this.f638a) && (a = mo42393a()) != null && a.mo42931e();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }
}
