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
import androidx.appcompat.view.menu.AbstractC0133n;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0237i0;
import p006b.p007a.C0854j;

/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements AbstractC0133n.AbstractC0134a, View.OnClickListener, ActionMenuView.AbstractC0148a {

    /* renamed from: e */
    C0120i f417e;

    /* renamed from: f */
    private CharSequence f418f;

    /* renamed from: g */
    private Drawable f419g;

    /* renamed from: h */
    C0116g.AbstractC0118b f420h;

    /* renamed from: i */
    private AbstractView$OnTouchListenerC0263u f421i;

    /* renamed from: j */
    AbstractC0103b f422j;

    /* renamed from: k */
    private boolean f423k;

    /* renamed from: l */
    private boolean f424l;

    /* renamed from: m */
    private int f425m;

    /* renamed from: n */
    private int f426n;

    /* renamed from: o */
    private int f427o;

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    /* loaded from: classes.dex */
    private class C0102a extends AbstractView$OnTouchListenerC0263u {
        public C0102a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
        /* renamed from: b */
        public AbstractC0136p mo459b() {
            AbstractC0103b abstractC0103b = ActionMenuItemView.this.f422j;
            if (abstractC0103b != null) {
                return abstractC0103b.mo461a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
        /* renamed from: c */
        protected boolean mo460c() {
            AbstractC0136p mo459b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C0116g.AbstractC0118b abstractC0118b = actionMenuItemView.f420h;
            return abstractC0118b != null && abstractC0118b.mo462a(actionMenuItemView.f417e) && (mo459b = mo459b()) != null && mo459b.mo558a();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0103b {
        /* renamed from: a */
        public abstract AbstractC0136p mo461a();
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
        this.f423k = m479g();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0854j.f4643v, i, 0);
        this.f425m = obtainStyledAttributes.getDimensionPixelSize(C0854j.f4648w, 0);
        obtainStyledAttributes.recycle();
        this.f427o = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f426n = -1;
        setSaveEnabled(false);
    }

    /* renamed from: g */
    private boolean m479g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    /* renamed from: h */
    private void m480h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f418f);
        if (this.f419g != null && (!this.f417e.mo686B() || (!this.f423k && !this.f424l))) {
            z = false;
        }
        boolean z3 = z2 & z;
        CharSequence charSequence = null;
        setText(z3 ? this.f418f : null);
        CharSequence contentDescription = this.f417e.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            contentDescription = z3 ? null : this.f417e.getTitle();
        }
        setContentDescription(contentDescription);
        CharSequence tooltipText = this.f417e.getTooltipText();
        if (!TextUtils.isEmpty(tooltipText)) {
            C0237i0.m1265a(this, tooltipText);
            return;
        }
        if (!z3) {
            charSequence = this.f417e.getTitle();
        }
        C0237i0.m1265a(this, charSequence);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0148a
    /* renamed from: a */
    public boolean mo440a() {
        return mo444f();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0148a
    /* renamed from: b */
    public boolean mo441b() {
        return mo444f() && this.f417e.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    /* renamed from: d */
    public boolean mo442d() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    /* renamed from: e */
    public void mo443e(C0120i c0120i, int i) {
        this.f417e = c0120i;
        setIcon(c0120i.getIcon());
        setTitle(c0120i.mo704i(this));
        setId(c0120i.getItemId());
        setVisibility(c0120i.isVisible() ? 0 : 8);
        setEnabled(c0120i.isEnabled());
        if (!c0120i.hasSubMenu() || this.f421i != null) {
            return;
        }
        this.f421i = new C0102a();
    }

    /* renamed from: f */
    public boolean mo444f() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n.AbstractC0134a
    public C0120i getItemData() {
        return this.f417e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0116g.AbstractC0118b abstractC0118b = this.f420h;
        if (abstractC0118b != null) {
            abstractC0118b.mo462a(this.f417e);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f423k = m479g();
        m480h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        boolean mo444f = mo444f();
        if (mo444f && (i3 = this.f426n) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int min = mode == Integer.MIN_VALUE ? Math.min(size, this.f425m) : this.f425m;
        if (mode != 1073741824 && this.f425m > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i2);
        }
        if (mo444f || this.f419g == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f419g.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractView$OnTouchListenerC0263u abstractView$OnTouchListenerC0263u;
        if (!this.f417e.hasSubMenu() || (abstractView$OnTouchListenerC0263u = this.f421i) == null || !abstractView$OnTouchListenerC0263u.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.f424l != z) {
            this.f424l = z;
            C0120i c0120i = this.f417e;
            if (c0120i == null) {
                return;
            }
            c0120i.mo687c();
        }
    }

    public void setIcon(Drawable drawable) {
        this.f419g = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f427o;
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
        m480h();
    }

    public void setItemInvoker(C0116g.AbstractC0118b abstractC0118b) {
        this.f420h = abstractC0118b;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.f426n = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC0103b abstractC0103b) {
        this.f422j = abstractC0103b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f418f = charSequence;
        m480h();
    }
}
