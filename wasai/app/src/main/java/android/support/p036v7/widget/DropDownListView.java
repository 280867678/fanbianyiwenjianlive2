package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.ViewPropertyAnimatorCompat;
import android.support.p025v4.widget.ListViewAutoScrollHelper;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p041d.p042a.DrawableWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.am */
/* loaded from: classes.dex */
public class DropDownListView extends ListView {

    /* renamed from: a */
    RunnableC0734b f3854a;

    /* renamed from: b */
    private final Rect f3855b = new Rect();

    /* renamed from: c */
    private int f3856c = 0;

    /* renamed from: d */
    private int f3857d = 0;

    /* renamed from: e */
    private int f3858e = 0;

    /* renamed from: f */
    private int f3859f = 0;

    /* renamed from: g */
    private int f3860g;

    /* renamed from: h */
    private Field f3861h;

    /* renamed from: i */
    private C0733a f3862i;

    /* renamed from: j */
    private boolean f3863j;

    /* renamed from: k */
    private boolean f3864k;

    /* renamed from: l */
    private boolean f3865l;

    /* renamed from: m */
    private ViewPropertyAnimatorCompat f3866m;

    /* renamed from: n */
    private ListViewAutoScrollHelper f3867n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DropDownListView(Context context, boolean z) {
        super(context, null, C0512a.C0513a.dropDownListViewStyle);
        this.f3864k = z;
        setCacheColorHint(0);
        try {
            this.f3861h = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f3861h.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f3864k && this.f3863j) || super.isInTouchMode();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f3864k || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f3864k || super.isFocused();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f3864k || super.hasFocus();
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        this.f3862i = drawable != null ? new C0733a(drawable) : null;
        super.setSelector(this.f3862i);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f3856c = rect.left;
        this.f3857d = rect.top;
        this.f3858e = rect.right;
        this.f3859f = rect.bottom;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f3854a == null) {
            super.drawableStateChanged();
            setSelectorEnabled(true);
            m22300a();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m22297a(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f3860g = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0734b bVar = this.f3854a;
        if (bVar != null) {
            bVar.m22290a();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public int mo22162a(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        getListPaddingLeft();
        getListPaddingRight();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i7 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < count) {
            int itemViewType = adapter.getItemViewType(i8);
            if (itemViewType != i9) {
                view = null;
                i9 = itemViewType;
            }
            view = adapter.getView(i8, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            if (layoutParams.height > 0) {
                i6 = View.MeasureSpec.makeMeasureSpec(layoutParams.height, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
            } else {
                i6 = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i, i6);
            view.forceLayout();
            if (i8 > 0) {
                i7 += dividerHeight;
            }
            i7 += view.getMeasuredHeight();
            if (i7 >= i4) {
                return (i5 < 0 || i8 <= i5 || i10 <= 0 || i7 == i4) ? i4 : i10;
            }
            if (i5 >= 0 && i8 >= i5) {
                i10 = i7;
            }
            i8++;
        }
        return i7;
    }

    private void setSelectorEnabled(boolean z) {
        C0733a aVar = this.f3862i;
        if (aVar != null) {
            aVar.m22291a(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DropDownListView.java */
    /* renamed from: android.support.v7.widget.am$a */
    /* loaded from: classes.dex */
    public static class C0733a extends DrawableWrapper {

        /* renamed from: a */
        private boolean f3868a = true;

        C0733a(Drawable drawable) {
            super(drawable);
        }

        /* renamed from: a */
        void m22291a(boolean z) {
            this.f3868a = z;
        }

        @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f3868a) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f3868a) {
                super.draw(canvas);
            }
        }

        @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            if (this.f3868a) {
                super.setHotspot(f, f2);
            }
        }

        @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            if (this.f3868a) {
                super.setHotspotBounds(i, i2, i3, i4);
            }
        }

        @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            if (this.f3868a) {
                return super.setVisible(z, z2);
            }
            return false;
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f3854a == null) {
            this.f3854a = new RunnableC0734b();
            this.f3854a.m22289b();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                }
                m22300a();
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f3854a = null;
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo22161a(android.view.MotionEvent r8, int r9) {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 0
            r2 = 1
            switch(r0) {
                case 1: goto L_0x0011;
                case 2: goto L_0x000f;
                case 3: goto L_0x000c;
                default: goto L_0x0009;
            }
        L_0x0009:
            r9 = 0
            r3 = 1
            goto L_0x0044
        L_0x000c:
            r9 = 0
            r3 = 0
            goto L_0x0044
        L_0x000f:
            r3 = 1
            goto L_0x0012
        L_0x0011:
            r3 = 0
        L_0x0012:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L_0x001b
            r9 = 0
            r3 = 0
            goto L_0x0044
        L_0x001b:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L_0x002e
            r9 = 1
            goto L_0x0044
        L_0x002e:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.m22295a(r3, r5, r4, r9)
            if (r0 != r2) goto L_0x0042
            r7.m22296a(r3, r5)
        L_0x0042:
            r9 = 0
            r3 = 1
        L_0x0044:
            if (r3 == 0) goto L_0x0048
            if (r9 == 0) goto L_0x004b
        L_0x0048:
            r7.m22294b()
        L_0x004b:
            if (r3 == 0) goto L_0x0063
            android.support.v4.widget.j r9 = r7.f3867n
            if (r9 != 0) goto L_0x0058
            android.support.v4.widget.j r9 = new android.support.v4.widget.j
            r9.<init>(r7)
            r7.f3867n = r9
        L_0x0058:
            android.support.v4.widget.j r9 = r7.f3867n
            r9.m23569a(r2)
            android.support.v4.widget.j r9 = r7.f3867n
            r9.onTouch(r7, r8)
            goto L_0x006a
        L_0x0063:
            android.support.v4.widget.j r8 = r7.f3867n
            if (r8 == 0) goto L_0x006a
            r8.m23569a(r1)
        L_0x006a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.DropDownListView.mo22161a(android.view.MotionEvent, int):boolean");
    }

    /* renamed from: a */
    private void m22296a(View view, int i) {
        performItemClick(view, i, getItemIdAtPosition(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setListSelectionHidden(boolean z) {
        this.f3863j = z;
    }

    /* renamed from: a */
    private void m22300a() {
        Drawable selector = getSelector();
        if (selector != null && m22292c() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    /* renamed from: a */
    private void m22297a(Canvas canvas) {
        Drawable selector;
        if (!this.f3855b.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(this.f3855b);
            selector.draw(canvas);
        }
    }

    /* renamed from: a */
    private void m22298a(int i, View view, float f, float f2) {
        m22299a(i, view);
        Drawable selector = getSelector();
        if (selector != null && i != -1) {
            DrawableCompat.m24202a(selector, f, f2);
        }
    }

    /* renamed from: a */
    private void m22299a(int i, View view) {
        Drawable selector = getSelector();
        boolean z = true;
        boolean z2 = (selector == null || i == -1) ? false : true;
        if (z2) {
            selector.setVisible(false, false);
        }
        m22293b(i, view);
        if (z2) {
            Rect rect = this.f3855b;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            if (getVisibility() != 0) {
                z = false;
            }
            selector.setVisible(z, false);
            DrawableCompat.m24202a(selector, exactCenterX, exactCenterY);
        }
    }

    /* renamed from: b */
    private void m22293b(int i, View view) {
        Rect rect = this.f3855b;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f3856c;
        rect.top -= this.f3857d;
        rect.right += this.f3858e;
        rect.bottom += this.f3859f;
        try {
            boolean z = this.f3861h.getBoolean(this);
            if (view.isEnabled() != z) {
                this.f3861h.set(this, Boolean.valueOf(!z));
                if (i != -1) {
                    refreshDrawableState();
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m22294b() {
        this.f3865l = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f3860g - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        ViewPropertyAnimatorCompat zVar = this.f3866m;
        if (zVar != null) {
            zVar.m23619b();
            this.f3866m = null;
        }
    }

    /* renamed from: a */
    private void m22295a(View view, int i, float f, float f2) {
        View childAt;
        this.f3865l = true;
        if (Build.VERSION.SDK_INT >= 21) {
            drawableHotspotChanged(f, f2);
        }
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i2 = this.f3860g;
        if (!(i2 == -1 || (childAt = getChildAt(i2 - getFirstVisiblePosition())) == null || childAt == view || !childAt.isPressed())) {
            childAt.setPressed(false);
        }
        this.f3860g = i;
        float left = f - view.getLeft();
        float top = f2 - view.getTop();
        if (Build.VERSION.SDK_INT >= 21) {
            view.drawableHotspotChanged(left, top);
        }
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m22298a(i, view, f, f2);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    /* renamed from: c */
    private boolean m22292c() {
        return this.f3865l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DropDownListView.java */
    /* renamed from: android.support.v7.widget.am$b */
    /* loaded from: classes.dex */
    public class RunnableC0734b implements Runnable {
        RunnableC0734b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView amVar = DropDownListView.this;
            amVar.f3854a = null;
            amVar.drawableStateChanged();
        }

        /* renamed from: a */
        public void m22290a() {
            DropDownListView amVar = DropDownListView.this;
            amVar.f3854a = null;
            amVar.removeCallbacks(this);
        }

        /* renamed from: b */
        public void m22289b() {
            DropDownListView.this.post(this);
        }
    }
}
