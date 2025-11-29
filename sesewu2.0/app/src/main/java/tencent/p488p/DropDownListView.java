package tencent.p488p;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.qq.ssw6.R;
import java.lang.reflect.Field;
import tencent.p364l.DrawableWrapper;
import tencent.p551r0.ListViewAutoScrollHelper;

/* renamed from: tencent.p.u */
/* loaded from: classes.dex */
public class DropDownListView extends ListView {

    /* renamed from: a */
    public final Rect f16800a = new Rect();

    /* renamed from: b */
    public int f16801b = 0;

    /* renamed from: c */
    public int f16802c = 0;

    /* renamed from: d */
    public int f16803d = 0;

    /* renamed from: e */
    public int f16804e = 0;

    /* renamed from: f */
    public int f16805f;

    /* renamed from: g */
    public Field f16806g;

    /* renamed from: h */
    public C4247a f16807h;

    /* renamed from: i */
    public boolean f16808i;

    /* renamed from: j */
    public boolean f16809j;

    /* renamed from: k */
    public boolean f16810k;

    /* renamed from: l */
    public ListViewAutoScrollHelper f16811l;

    /* renamed from: m */
    public RunnableC4248b f16812m;

    /* compiled from: DropDownListView.java */
    /* renamed from: tencent.p.u$a */
    /* loaded from: classes.dex */
    public static class C4247a extends DrawableWrapper {

        /* renamed from: b */
        public boolean f16813b = true;

        public C4247a(Drawable drawable) {
            super(drawable);
        }

        @Override // tencent.p364l.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f16813b) {
                this.f12986a.draw(canvas);
            }
        }

        @Override // tencent.p364l.DrawableWrapper, android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            if (this.f16813b) {
                this.f12986a.setHotspot(f, f2);
            }
        }

        @Override // tencent.p364l.DrawableWrapper, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            if (this.f16813b) {
                this.f12986a.setHotspotBounds(i, i2, i3, i4);
            }
        }

        @Override // tencent.p364l.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f16813b) {
                return this.f12986a.setState(iArr);
            }
            return false;
        }

        @Override // tencent.p364l.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            if (this.f16813b) {
                return super.setVisible(z, z2);
            }
            return false;
        }
    }

    /* compiled from: DropDownListView.java */
    /* renamed from: tencent.p.u$b */
    /* loaded from: classes.dex */
    public class RunnableC4248b implements Runnable {
        public RunnableC4248b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView uVar = DropDownListView.this;
            uVar.f16812m = null;
            uVar.drawableStateChanged();
        }
    }

    public DropDownListView(Context context, boolean z) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f16809j = z;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f16806g = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    private void setSelectorEnabled(boolean z) {
        C4247a aVar = this.f16807h;
        if (aVar != null) {
            aVar.f16813b = z;
        }
    }

    /* renamed from: a */
    public int m5080a(int i, int i2, int i3) {
        int i4;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i5 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        View view = null;
        while (i6 < count) {
            int itemViewType = adapter.getItemViewType(i6);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            view = adapter.getView(i6, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i9 = layoutParams.height;
            if (i9 > 0) {
                i4 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
            } else {
                i4 = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i, i4);
            view.forceLayout();
            if (i6 > 0) {
                i5 += dividerHeight;
            }
            i5 += view.getMeasuredHeight();
            if (i5 >= i2) {
                return (i3 < 0 || i6 <= i3 || i8 <= 0 || i5 == i2) ? i2 : i8;
            }
            if (i3 >= 0 && i6 >= i3) {
                i8 = i5;
            }
            i6++;
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m5079b(android.view.MotionEvent r17, int r18) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p488p.DropDownListView.m5079b(android.view.MotionEvent, int):boolean");
    }

    /* renamed from: c */
    public final void m5078c() {
        Drawable selector = getSelector();
        if (selector != null && this.f16810k && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Drawable selector;
        if (!this.f16800a.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(this.f16800a);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f16812m == null) {
            super.drawableStateChanged();
            setSelectorEnabled(true);
            m5078c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f16809j || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f16809j || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f16809j || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f16809j && this.f16808i) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f16812m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f16812m == null) {
            RunnableC4248b bVar = new RunnableC4248b();
            this.f16812m = bVar;
            post(bVar);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                }
                m5078c();
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f16805f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC4248b bVar = this.f16812m;
        if (bVar != null) {
            DropDownListView uVar = DropDownListView.this;
            uVar.f16812m = null;
            uVar.removeCallbacks(bVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.f16808i = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C4247a aVar = drawable != null ? new C4247a(drawable) : null;
        this.f16807h = aVar;
        super.setSelector(aVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f16801b = rect.left;
        this.f16802c = rect.top;
        this.f16803d = rect.right;
        this.f16804e = rect.bottom;
    }
}
