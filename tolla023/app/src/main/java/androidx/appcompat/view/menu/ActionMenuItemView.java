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
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0248i0;
import p006b.p007a.C0880j;

/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements AbstractC0143n.AbstractC0144a, View.OnClickListener, ActionMenuView.AbstractC0158a {

    /* renamed from: e */
    C0130i f417e;

    /* renamed from: f */
    private CharSequence f418f;

    /* renamed from: g */
    private Drawable f419g;

    /* renamed from: h */
    C0126g.AbstractC0128b f420h;

    /* renamed from: i */
    private AbstractView$OnTouchListenerC0274u f421i;

    /* renamed from: j */
    AbstractC0113b f422j;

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
    private class C0112a extends AbstractView$OnTouchListenerC0274u {
        public C0112a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
        /* renamed from: b */
        public AbstractC0146p mo26560b() {
            AbstractC0113b abstractC0113b = ActionMenuItemView.this.f422j;
            if (abstractC0113b != null) {
                return abstractC0113b.mo26802a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
        /* renamed from: c */
        protected boolean mo26559c() {
            AbstractC0146p mo26560b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C0126g.AbstractC0128b abstractC0128b = actionMenuItemView.f420h;
            return abstractC0128b != null && abstractC0128b.mo27068a(actionMenuItemView.f417e) && (mo26560b = mo26560b()) != null && mo26560b.mo26535a();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0113b {
        /* renamed from: a */
        public abstract AbstractC0146p mo26802a();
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
        this.f423k = m27267g();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0880j.f4634v, i, 0);
        this.f425m = obtainStyledAttributes.getDimensionPixelSize(C0880j.f4639w, 0);
        obtainStyledAttributes.recycle();
        this.f427o = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f426n = -1;
        setSaveEnabled(false);
    }

    /* renamed from: g */
    private boolean m27267g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    /* renamed from: h */
    private void m27266h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f418f);
        if (this.f419g != null && (!this.f417e.m27176B() || (!this.f423k && !this.f424l))) {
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
            C0248i0.m26709a(this, tooltipText);
            return;
        }
        if (!z3) {
            charSequence = this.f417e.getTitle();
        }
        C0248i0.m26709a(this, charSequence);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0158a
    /* renamed from: a */
    public boolean mo26801a() {
        return m27268f();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0158a
    /* renamed from: b */
    public boolean mo26800b() {
        return m27268f() && this.f417e.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: d */
    public boolean mo10381d() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    /* renamed from: e */
    public void mo10380e(C0130i c0130i, int i) {
        this.f417e = c0130i;
        setIcon(c0130i.getIcon());
        setTitle(c0130i.m27169i(this));
        setId(c0130i.getItemId());
        setVisibility(c0130i.isVisible() ? 0 : 8);
        setEnabled(c0130i.isEnabled());
        if (!c0130i.hasSubMenu() || this.f421i != null) {
            return;
        }
        this.f421i = new C0112a();
    }

    /* renamed from: f */
    public boolean m27268f() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n.AbstractC0144a
    public C0130i getItemData() {
        return this.f417e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0126g.AbstractC0128b abstractC0128b = this.f420h;
        if (abstractC0128b != null) {
            abstractC0128b.mo27068a(this.f417e);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f423k = m27267g();
        m27266h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        boolean m27268f = m27268f();
        if (m27268f && (i3 = this.f426n) >= 0) {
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
        if (m27268f || this.f419g == null) {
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
        AbstractView$OnTouchListenerC0274u abstractView$OnTouchListenerC0274u;
        if (!this.f417e.hasSubMenu() || (abstractView$OnTouchListenerC0274u = this.f421i) == null || !abstractView$OnTouchListenerC0274u.onTouch(this, motionEvent)) {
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
            C0130i c0130i = this.f417e;
            if (c0130i == null) {
                return;
            }
            c0130i.m27175c();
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
        m27266h();
    }

    public void setItemInvoker(C0126g.AbstractC0128b abstractC0128b) {
        this.f420h = abstractC0128b;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.f426n = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC0113b abstractC0113b) {
        this.f422j = abstractC0113b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f418f = charSequence;
        m27266h();
    }
}
