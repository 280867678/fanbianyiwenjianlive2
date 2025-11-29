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
import androidx.core.graphics.drawable.C0485a;
import androidx.core.widget.C0504f;
import java.lang.reflect.Field;
import p006b.p007a.C0863a;
import p006b.p007a.p010l.p011a.C0887c;
import p006b.p028g.p038l.C1085a0;

/* renamed from: androidx.appcompat.widget.s */
/* loaded from: classes.dex */
public class C0269s extends ListView {

    /* renamed from: a */
    private final Rect f1253a = new Rect();

    /* renamed from: b */
    private int f1254b = 0;

    /* renamed from: c */
    private int f1255c = 0;

    /* renamed from: d */
    private int f1256d = 0;

    /* renamed from: e */
    private int f1257e = 0;

    /* renamed from: f */
    private int f1258f;

    /* renamed from: g */
    private Field f1259g;

    /* renamed from: h */
    private C0270a f1260h;

    /* renamed from: i */
    private boolean f1261i;

    /* renamed from: j */
    private boolean f1262j;

    /* renamed from: k */
    private boolean f1263k;

    /* renamed from: l */
    private C1085a0 f1264l;

    /* renamed from: m */
    private C0504f f1265m;

    /* renamed from: n */
    RunnableC0271b f1266n;

    /* renamed from: androidx.appcompat.widget.s$a */
    /* loaded from: classes.dex */
    public static class C0270a extends C0887c {

        /* renamed from: b */
        private boolean f1267b = true;

        C0270a(Drawable drawable) {
            super(drawable);
        }

        /* renamed from: c */
        void m25529c(boolean z) {
            this.f1267b = z;
        }

        @Override // p006b.p007a.p010l.p011a.C0887c, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f1267b) {
                super.draw(canvas);
            }
        }

        @Override // p006b.p007a.p010l.p011a.C0887c, android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            if (this.f1267b) {
                super.setHotspot(f, f2);
            }
        }

        @Override // p006b.p007a.p010l.p011a.C0887c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            if (this.f1267b) {
                super.setHotspotBounds(i, i2, i3, i4);
            }
        }

        @Override // p006b.p007a.p010l.p011a.C0887c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f1267b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p006b.p007a.p010l.p011a.C0887c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            if (this.f1267b) {
                return super.setVisible(z, z2);
            }
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.s$b */
    /* loaded from: classes.dex */
    public class RunnableC0271b implements Runnable {
        RunnableC0271b() {
            C0269s.this = r1;
        }

        /* renamed from: a */
        public void m25528a() {
            C0269s.this.post(this);
        }

        public void cancel() {
            C0269s c0269s = C0269s.this;
            c0269s.f1266n = null;
            c0269s.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            C0269s c0269s = C0269s.this;
            c0269s.f1266n = null;
            c0269s.drawableStateChanged();
        }
    }

    public C0269s(Context context, boolean z) {
        super(context, null, C0863a.f4216B);
        this.f1262j = z;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f1259g = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m25540a() {
        this.f1263k = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f1258f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C1085a0 c1085a0 = this.f1264l;
        if (c1085a0 != null) {
            c1085a0.m21834b();
            this.f1264l = null;
        }
    }

    /* renamed from: b */
    private void m25539b(View view, int i) {
        performItemClick(view, i, getItemIdAtPosition(i));
    }

    /* renamed from: c */
    private void m25538c(Canvas canvas) {
        Drawable selector;
        if (this.f1253a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f1253a);
        selector.draw(canvas);
    }

    /* renamed from: f */
    private void m25535f(int i, View view) {
        Rect rect = this.f1253a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f1254b;
        rect.top -= this.f1255c;
        rect.right += this.f1256d;
        rect.bottom += this.f1257e;
        try {
            boolean z = this.f1259g.getBoolean(this);
            if (view.isEnabled() == z) {
                return;
            }
            this.f1259g.set(this, Boolean.valueOf(!z));
            if (i == -1) {
                return;
            }
            refreshDrawableState();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: g */
    private void m25534g(int i, View view) {
        Drawable selector = getSelector();
        boolean z = true;
        boolean z2 = (selector == null || i == -1) ? false : true;
        if (z2) {
            selector.setVisible(false, false);
        }
        m25535f(i, view);
        if (z2) {
            Rect rect = this.f1253a;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            if (getVisibility() != 0) {
                z = false;
            }
            selector.setVisible(z, false);
            C0485a.m24544k(selector, exactCenterX, exactCenterY);
        }
    }

    /* renamed from: h */
    private void m25533h(int i, View view, float f, float f2) {
        m25534g(i, view);
        Drawable selector = getSelector();
        if (selector == null || i == -1) {
            return;
        }
        C0485a.m24544k(selector, f, f2);
    }

    /* renamed from: i */
    private void m25532i(View view, int i, float f, float f2) {
        View childAt;
        this.f1263k = true;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            drawableHotspotChanged(f, f2);
        }
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i3 = this.f1258f;
        if (i3 != -1 && (childAt = getChildAt(i3 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f1258f = i;
        float left = f - view.getLeft();
        float top = f2 - view.getTop();
        if (i2 >= 21) {
            view.drawableHotspotChanged(left, top);
        }
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m25533h(i, view, f, f2);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    /* renamed from: j */
    private boolean m25531j() {
        return this.f1263k;
    }

    /* renamed from: k */
    private void m25530k() {
        Drawable selector = getSelector();
        if (selector == null || !m25531j() || !isPressed()) {
            return;
        }
        selector.setState(getDrawableState());
    }

    private void setSelectorEnabled(boolean z) {
        C0270a c0270a = this.f1260h;
        if (c0270a != null) {
            c0270a.m25529c(z);
        }
    }

    /* renamed from: d */
    public int mo25537d(int i, int i2, int i3, int i4, int i5) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int i6 = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return i6;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < count) {
            int itemViewType = adapter.getItemViewType(i7);
            if (itemViewType != i8) {
                view = null;
                i8 = itemViewType;
            }
            view = adapter.getView(i7, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i10 = layoutParams.height;
            view.measure(i, i10 > 0 ? View.MeasureSpec.makeMeasureSpec(i10, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i7 > 0) {
                i6 += dividerHeight;
            }
            i6 += view.getMeasuredHeight();
            if (i6 >= i4) {
                return (i5 < 0 || i7 <= i5 || i9 <= 0 || i6 == i4) ? i4 : i9;
            }
            if (i5 >= 0 && i7 >= i5) {
                i9 = i6;
            }
            i7++;
        }
        return i6;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m25538c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f1266n != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m25530k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
        if (r0 != 3) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048 A[ADDED_TO_REGION] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo25536e(MotionEvent motionEvent, int i) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z = false;
        } else if (actionMasked == 2) {
            z = true;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i);
        if (findPointerIndex >= 0) {
            int x = (int) motionEvent.getX(findPointerIndex);
            int y = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x, y);
            if (pointToPosition != -1) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                m25532i(childAt, pointToPosition, x, y);
                if (actionMasked == 1) {
                    m25539b(childAt, pointToPosition);
                }
                z2 = false;
                z = true;
                if (z) {
                }
                m25540a();
                if (z) {
                }
                return z;
            }
            z2 = true;
            if (z || z2) {
                m25540a();
            }
            if (z) {
                if (this.f1265m == null) {
                    this.f1265m = new C0504f(this);
                }
                this.f1265m.m24478m(true);
                this.f1265m.onTouch(this, motionEvent);
            } else {
                C0504f c0504f = this.f1265m;
                if (c0504f != null) {
                    c0504f.m24478m(false);
                }
            }
            return z;
        }
        z2 = false;
        z = false;
        if (z) {
        }
        m25540a();
        if (z) {
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f1262j || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f1262j || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f1262j || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f1262j && this.f1261i) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f1266n = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f1266n == null) {
            RunnableC0271b runnableC0271b = new RunnableC0271b();
            this.f1266n = runnableC0271b;
            runnableC0271b.m25528a();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                }
                m25530k();
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f1258f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0271b runnableC0271b = this.f1266n;
        if (runnableC0271b != null) {
            runnableC0271b.cancel();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.f1261i = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C0270a c0270a = drawable != null ? new C0270a(drawable) : null;
        this.f1260h = c0270a;
        super.setSelector(c0270a);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f1254b = rect.left;
        this.f1255c = rect.top;
        this.f1256d = rect.right;
        this.f1257e = rect.bottom;
    }
}
