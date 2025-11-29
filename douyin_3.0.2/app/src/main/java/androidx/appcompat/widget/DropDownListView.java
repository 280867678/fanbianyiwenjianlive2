package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.appcompat.C0060R;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.widget.ListViewAutoScrollHelper;
import java.lang.reflect.Field;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.q */
/* loaded from: classes.dex */
public class DropDownListView extends ListView {

    /* renamed from: a */
    public static final int f1656a = -1;

    /* renamed from: b */
    public static final int f1657b = -1;

    /* renamed from: c */
    RunnableC0255b f1658c;

    /* renamed from: d */
    private final Rect f1659d = new Rect();

    /* renamed from: e */
    private int f1660e = 0;

    /* renamed from: f */
    private int f1661f = 0;

    /* renamed from: g */
    private int f1662g = 0;

    /* renamed from: h */
    private int f1663h = 0;

    /* renamed from: i */
    private int f1664i;

    /* renamed from: j */
    private Field f1665j;

    /* renamed from: k */
    private C0254a f1666k;

    /* renamed from: l */
    private boolean f1667l;

    /* renamed from: m */
    private boolean f1668m;

    /* renamed from: n */
    private boolean f1669n;

    /* renamed from: o */
    private ViewPropertyAnimatorCompat f1670o;

    /* renamed from: p */
    private ListViewAutoScrollHelper f1671p;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DropDownListView(Context context, boolean z) {
        super(context, null, C0060R.attr.dropDownListViewStyle);
        this.f1668m = z;
        setCacheColorHint(0);
        try {
            this.f1665j = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f1665j.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f1668m && this.f1667l) || super.isInTouchMode();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f1668m || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f1668m || super.isFocused();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f1668m || super.hasFocus();
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        this.f1666k = drawable != null ? new C0254a(drawable) : null;
        super.setSelector(this.f1666k);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f1660e = rect.left;
        this.f1661f = rect.top;
        this.f1662g = rect.right;
        this.f1663h = rect.bottom;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f1658c == null) {
            super.drawableStateChanged();
            setSelectorEnabled(true);
            m37509a();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m37504a(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f1664i = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0255b bVar = this.f1658c;
        if (bVar != null) {
            bVar.m37496a();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public int mo37505a(int i, boolean z) {
        int i2;
        ListAdapter adapter = getAdapter();
        if (adapter == null || isInTouchMode()) {
            return -1;
        }
        int count = adapter.getCount();
        if (!getAdapter().areAllItemsEnabled()) {
            if (z) {
                i2 = Math.max(0, i);
                while (i2 < count && !adapter.isEnabled(i2)) {
                    i2++;
                }
            } else {
                i2 = Math.min(i, count - 1);
                while (i2 >= 0 && !adapter.isEnabled(i2)) {
                    i2--;
                }
            }
            if (i2 < 0 || i2 >= count) {
                return -1;
            }
            return i2;
        } else if (i < 0 || i >= count) {
            return -1;
        } else {
            return i;
        }
    }

    /* renamed from: a */
    public int mo37508a(int i, int i2, int i3, int i4, int i5) {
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
                i6 = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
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
        C0254a aVar = this.f1666k;
        if (aVar != null) {
            aVar.m37497a(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DropDownListView.java */
    /* renamed from: androidx.appcompat.widget.q$a */
    /* loaded from: classes.dex */
    public static class C0254a extends DrawableWrapper {

        /* renamed from: a */
        private boolean f1672a = true;

        C0254a(Drawable drawable) {
            super(drawable);
        }

        /* renamed from: a */
        void m37497a(boolean z) {
            this.f1672a = z;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f1672a) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f1672a) {
                super.draw(canvas);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            if (this.f1672a) {
                super.setHotspot(f, f2);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            if (this.f1672a) {
                super.setHotspotBounds(i, i2, i3, i4);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            if (this.f1672a) {
                return super.setVisible(z, z2);
            }
            return false;
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f1658c == null) {
            this.f1658c = new RunnableC0255b();
            this.f1658c.m37495b();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                }
                m37509a();
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f1658c = null;
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo37503a(android.view.MotionEvent r8, int r9) {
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
            r7.m37501a(r3, r5, r4, r9)
            if (r0 != r2) goto L_0x0042
            r7.m37502a(r3, r5)
        L_0x0042:
            r9 = 0
            r3 = 1
        L_0x0044:
            if (r3 == 0) goto L_0x0048
            if (r9 == 0) goto L_0x004b
        L_0x0048:
            r7.m37500b()
        L_0x004b:
            if (r3 == 0) goto L_0x0063
            androidx.core.widget.g r9 = r7.f1671p
            if (r9 != 0) goto L_0x0058
            androidx.core.widget.g r9 = new androidx.core.widget.g
            r9.<init>(r7)
            r7.f1671p = r9
        L_0x0058:
            androidx.core.widget.g r9 = r7.f1671p
            r9.m34517a(r2)
            androidx.core.widget.g r9 = r7.f1671p
            r9.onTouch(r7, r8)
            goto L_0x006a
        L_0x0063:
            androidx.core.widget.g r8 = r7.f1671p
            if (r8 == 0) goto L_0x006a
            r8.m34517a(r1)
        L_0x006a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.DropDownListView.mo37503a(android.view.MotionEvent, int):boolean");
    }

    /* renamed from: a */
    private void m37502a(View view, int i) {
        performItemClick(view, i, getItemIdAtPosition(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setListSelectionHidden(boolean z) {
        this.f1667l = z;
    }

    /* renamed from: a */
    private void m37509a() {
        Drawable selector = getSelector();
        if (selector != null && m37498c() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    /* renamed from: a */
    private void m37504a(Canvas canvas) {
        Drawable selector;
        if (!this.f1659d.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(this.f1659d);
            selector.draw(canvas);
        }
    }

    /* renamed from: a */
    private void m37506a(int i, View view, float f, float f2) {
        m37507a(i, view);
        Drawable selector = getSelector();
        if (selector != null && i != -1) {
            DrawableCompat.m35691a(selector, f, f2);
        }
    }

    /* renamed from: a */
    private void m37507a(int i, View view) {
        Drawable selector = getSelector();
        boolean z = true;
        boolean z2 = (selector == null || i == -1) ? false : true;
        if (z2) {
            selector.setVisible(false, false);
        }
        m37499b(i, view);
        if (z2) {
            Rect rect = this.f1659d;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            if (getVisibility() != 0) {
                z = false;
            }
            selector.setVisible(z, false);
            DrawableCompat.m35691a(selector, exactCenterX, exactCenterY);
        }
    }

    /* renamed from: b */
    private void m37499b(int i, View view) {
        Rect rect = this.f1659d;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f1660e;
        rect.top -= this.f1661f;
        rect.right += this.f1662g;
        rect.bottom += this.f1663h;
        try {
            boolean z = this.f1665j.getBoolean(this);
            if (view.isEnabled() != z) {
                this.f1665j.set(this, Boolean.valueOf(!z));
                if (i != -1) {
                    refreshDrawableState();
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m37500b() {
        this.f1669n = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f1664i - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        ViewPropertyAnimatorCompat ahVar = this.f1670o;
        if (ahVar != null) {
            ahVar.m34817d();
            this.f1670o = null;
        }
    }

    /* renamed from: a */
    private void m37501a(View view, int i, float f, float f2) {
        View childAt;
        this.f1669n = true;
        if (Build.VERSION.SDK_INT >= 21) {
            drawableHotspotChanged(f, f2);
        }
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i2 = this.f1664i;
        if (!(i2 == -1 || (childAt = getChildAt(i2 - getFirstVisiblePosition())) == null || childAt == view || !childAt.isPressed())) {
            childAt.setPressed(false);
        }
        this.f1664i = i;
        float left = f - view.getLeft();
        float top2 = f2 - view.getTop();
        if (Build.VERSION.SDK_INT >= 21) {
            view.drawableHotspotChanged(left, top2);
        }
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m37506a(i, view, f, f2);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    /* renamed from: c */
    private boolean m37498c() {
        return this.f1669n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DropDownListView.java */
    /* renamed from: androidx.appcompat.widget.q$b */
    /* loaded from: classes.dex */
    public class RunnableC0255b implements Runnable {
        RunnableC0255b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView qVar = DropDownListView.this;
            qVar.f1658c = null;
            qVar.drawableStateChanged();
        }

        /* renamed from: a */
        public void m37496a() {
            DropDownListView qVar = DropDownListView.this;
            qVar.f1658c = null;
            qVar.removeCallbacks(this);
        }

        /* renamed from: b */
        public void m37495b() {
            DropDownListView.this.post(this);
        }
    }
}
