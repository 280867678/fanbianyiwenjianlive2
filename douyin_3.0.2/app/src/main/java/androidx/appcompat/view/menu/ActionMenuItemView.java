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
public class ActionMenuItemView extends AppCompatTextView implements View.OnClickListener, MenuView.AbstractC0160a, ActionMenuView.AbstractC0176a {

    /* renamed from: e */
    private static final String f638e = "ActionMenuItemView";

    /* renamed from: m */
    private static final int f639m = 32;

    /* renamed from: a */
    MenuItemImpl f640a;

    /* renamed from: b */
    MenuBuilder.AbstractC0151b f641b;

    /* renamed from: c */
    AbstractC0143b f642c;

    /* renamed from: f */
    private CharSequence f643f;

    /* renamed from: g */
    private Drawable f644g;

    /* renamed from: h */
    private ForwardingListener f645h;

    /* renamed from: i */
    private boolean f646i;

    /* renamed from: j */
    private boolean f647j;

    /* renamed from: k */
    private int f648k;

    /* renamed from: l */
    private int f649l;

    /* renamed from: n */
    private int f650n;

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0143b {
        /* renamed from: a */
        public abstract ShowableListMenu mo38129a();
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public void mo14767a(boolean z, char c) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public boolean mo14769a() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: c */
    public boolean mo14765c() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setCheckable(boolean z) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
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
        this.f646i = m38354f();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ActionMenuItemView, i, 0);
        this.f648k = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.ActionMenuItemView_android_minWidth, 0);
        obtainStyledAttributes.recycle();
        this.f650n = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f649l = -1;
        setSaveEnabled(false);
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f646i = m38354f();
        m38353g();
    }

    /* renamed from: f */
    private boolean m38354f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.f649l = i;
        super.setPadding(i, i2, i3, i4);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public MenuItemImpl getItemData() {
        return this.f640a;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public void mo14768a(MenuItemImpl iVar, int i) {
        this.f640a = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.m38250a((MenuView.AbstractC0160a) this));
        setId(iVar.getItemId());
        setVisibility(iVar.isVisible() ? 0 : 8);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.f645h == null) {
            this.f645h = new C0142a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener sVar;
        if (!this.f640a.hasSubMenu() || (sVar = this.f645h) == null || !sVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MenuBuilder.AbstractC0151b bVar = this.f641b;
        if (bVar != null) {
            bVar.mo38122a(this.f640a);
        }
    }

    public void setItemInvoker(MenuBuilder.AbstractC0151b bVar) {
        this.f641b = bVar;
    }

    public void setPopupCallback(AbstractC0143b bVar) {
        this.f642c = bVar;
    }

    public void setExpandedFormat(boolean z) {
        if (this.f647j != z) {
            this.f647j = z;
            MenuItemImpl iVar = this.f640a;
            if (iVar != null) {
                iVar.m38234k();
            }
        }
    }

    /* renamed from: g */
    private void m38353g() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f643f);
        if (this.f644g != null && (!this.f640a.m38230o() || (!this.f646i && !this.f647j))) {
            z = false;
        }
        boolean z3 = z2 & z;
        CharSequence charSequence = null;
        setText(z3 ? this.f643f : null);
        CharSequence contentDescription = this.f640a.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z3 ? null : this.f640a.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f640a.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            if (!z3) {
                charSequence = this.f640a.getTitle();
            }
            TooltipCompat.m37758a(this, charSequence);
            return;
        }
        TooltipCompat.m37758a(this, tooltipText);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setIcon(Drawable drawable) {
        this.f644g = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f650n;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            int i2 = this.f650n;
            if (intrinsicHeight > i2) {
                intrinsicWidth = (int) (intrinsicWidth * (i2 / intrinsicHeight));
                intrinsicHeight = i2;
            }
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        }
        setCompoundDrawables(drawable, null, null, null);
        m38353g();
    }

    /* renamed from: b */
    public boolean m38355b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setTitle(CharSequence charSequence) {
        this.f643f = charSequence;
        m38353g();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0176a
    /* renamed from: d */
    public boolean mo38111d() {
        return m38355b() && this.f640a.getIcon() == null;
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0176a
    /* renamed from: e */
    public boolean mo38110e() {
        return m38355b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        boolean b = m38355b();
        if (b && (i3 = this.f649l) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int min = mode == Integer.MIN_VALUE ? Math.min(size, this.f648k) : this.f648k;
        if (mode != 1073741824 && this.f648k > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i2);
        }
        if (!b && this.f644g != null) {
            super.setPadding((getMeasuredWidth() - this.f644g.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    /* loaded from: classes.dex */
    private class C0142a extends ForwardingListener {
        public C0142a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: a */
        public ShowableListMenu mo37473a() {
            if (ActionMenuItemView.this.f642c != null) {
                return ActionMenuItemView.this.f642c.mo38129a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: b */
        protected boolean mo37472b() {
            ShowableListMenu a;
            return ActionMenuItemView.this.f641b != null && ActionMenuItemView.this.f641b.mo38122a(ActionMenuItemView.this.f640a) && (a = mo37473a()) != null && a.mo38008e();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }
}
