package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.view.TintableBackgroundView;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* renamed from: android.support.v7.widget.y */
/* loaded from: classes.dex */
public class AppCompatSpinner extends Spinner implements TintableBackgroundView {

    /* renamed from: d */
    private static final int[] f4318d = {16843505};

    /* renamed from: a */
    C0798b f4319a;

    /* renamed from: b */
    int f4320b;

    /* renamed from: c */
    final Rect f4321c;

    /* renamed from: e */
    private final AppCompatBackgroundHelper f4322e;

    /* renamed from: f */
    private final Context f4323f;

    /* renamed from: g */
    private ForwardingListener f4324g;

    /* renamed from: h */
    private SpinnerAdapter f4325h;

    /* renamed from: i */
    private final boolean f4326i;

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.spinnerStyle);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        if (r12 != null) goto L_0x0058;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
        r12.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
        if (r12 == null) goto L_0x0074;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(android.content.Context r8, android.util.AttributeSet r9, int r10, int r11, android.content.res.Resources.Theme r12) {
        /*
            r7 = this;
            r7.<init>(r8, r9, r10)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r7.f4321c = r0
            int[] r0 = android.support.p036v7.p037a.C0512a.C0522j.Spinner
            r1 = 0
            android.support.v7.widget.bq r0 = android.support.p036v7.widget.TintTypedArray.m22005a(r8, r9, r0, r10, r1)
            android.support.v7.widget.g r2 = new android.support.v7.widget.g
            r2.<init>(r7)
            r7.f4322e = r2
            r2 = 0
            if (r12 == 0) goto L_0x0023
            android.support.v7.view.d r3 = new android.support.v7.view.d
            r3.<init>(r8, r12)
            r7.f4323f = r3
            goto L_0x003e
        L_0x0023:
            int r12 = android.support.p036v7.p037a.C0512a.C0522j.Spinner_popupTheme
            int r12 = r0.m21993g(r12, r1)
            if (r12 == 0) goto L_0x0033
            android.support.v7.view.d r3 = new android.support.v7.view.d
            r3.<init>(r8, r12)
            r7.f4323f = r3
            goto L_0x003e
        L_0x0033:
            int r12 = android.os.Build.VERSION.SDK_INT
            r3 = 23
            if (r12 >= r3) goto L_0x003b
            r12 = r8
            goto L_0x003c
        L_0x003b:
            r12 = r2
        L_0x003c:
            r7.f4323f = r12
        L_0x003e:
            android.content.Context r12 = r7.f4323f
            r3 = 1
            if (r12 == 0) goto L_0x00ac
            r12 = -1
            if (r11 != r12) goto L_0x0074
            int[] r12 = android.support.p036v7.widget.AppCompatSpinner.f4318d     // Catch: all -> 0x005e, Exception -> 0x0061
            android.content.res.TypedArray r12 = r8.obtainStyledAttributes(r9, r12, r10, r1)     // Catch: all -> 0x005e, Exception -> 0x0061
            boolean r4 = r12.hasValue(r1)     // Catch: Exception -> 0x005c, all -> 0x006d
            if (r4 == 0) goto L_0x0056
            int r11 = r12.getInt(r1, r1)     // Catch: Exception -> 0x005c, all -> 0x006d
        L_0x0056:
            if (r12 == 0) goto L_0x0074
        L_0x0058:
            r12.recycle()
            goto L_0x0074
        L_0x005c:
            r4 = move-exception
            goto L_0x0063
        L_0x005e:
            r8 = move-exception
            r12 = r2
            goto L_0x006e
        L_0x0061:
            r4 = move-exception
            r12 = r2
        L_0x0063:
            java.lang.String r5 = "AppCompatSpinner"
            java.lang.String r6 = "Could not read android:spinnerMode"
            android.util.Log.i(r5, r6, r4)     // Catch: all -> 0x006d
            if (r12 == 0) goto L_0x0074
            goto L_0x0058
        L_0x006d:
            r8 = move-exception
        L_0x006e:
            if (r12 == 0) goto L_0x0073
            r12.recycle()
        L_0x0073:
            throw r8
        L_0x0074:
            if (r11 != r3) goto L_0x00ac
            android.support.v7.widget.y$b r11 = new android.support.v7.widget.y$b
            android.content.Context r12 = r7.f4323f
            r11.<init>(r12, r9, r10)
            android.content.Context r12 = r7.f4323f
            int[] r4 = android.support.p036v7.p037a.C0512a.C0522j.Spinner
            android.support.v7.widget.bq r12 = android.support.p036v7.widget.TintTypedArray.m22005a(r12, r9, r4, r10, r1)
            int r1 = android.support.p036v7.p037a.C0512a.C0522j.Spinner_android_dropDownWidth
            r4 = -2
            int r1 = r12.m21995f(r1, r4)
            r7.f4320b = r1
            int r1 = android.support.p036v7.p037a.C0512a.C0522j.Spinner_android_popupBackground
            android.graphics.drawable.Drawable r1 = r12.m22012a(r1)
            r11.m22201a(r1)
            int r1 = android.support.p036v7.p037a.C0512a.C0522j.Spinner_android_prompt
            java.lang.String r1 = r0.m22000d(r1)
            r11.m21716a(r1)
            r12.m22013a()
            r7.f4319a = r11
            android.support.v7.widget.y$1 r12 = new android.support.v7.widget.y$1
            r12.<init>(r7)
            r7.f4324g = r12
        L_0x00ac:
            int r11 = android.support.p036v7.p037a.C0512a.C0522j.Spinner_android_entries
            java.lang.CharSequence[] r11 = r0.m21996f(r11)
            if (r11 == 0) goto L_0x00c4
            android.widget.ArrayAdapter r12 = new android.widget.ArrayAdapter
            r1 = 17367048(0x1090008, float:2.5162948E-38)
            r12.<init>(r8, r1, r11)
            int r8 = android.support.p036v7.p037a.C0512a.C0519g.support_simple_spinner_dropdown_item
            r12.setDropDownViewResource(r8)
            r7.setAdapter(r12)
        L_0x00c4:
            r0.m22013a()
            r7.f4326i = r3
            android.widget.SpinnerAdapter r8 = r7.f4325h
            if (r8 == 0) goto L_0x00d2
            r7.setAdapter(r8)
            r7.f4325h = r2
        L_0x00d2:
            android.support.v7.widget.g r8 = r7.f4322e
            r8.m21794a(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        if (this.f4319a != null) {
            return this.f4323f;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return super.getPopupContext();
        }
        return null;
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        C0798b bVar = this.f4319a;
        if (bVar != null) {
            bVar.m22201a(drawable);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(AppCompatResources.m23187b(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        C0798b bVar = this.f4319a;
        if (bVar != null) {
            return bVar.m22180h();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getPopupBackground();
        }
        return null;
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        C0798b bVar = this.f4319a;
        if (bVar != null) {
            bVar.m22187d(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        C0798b bVar = this.f4319a;
        if (bVar != null) {
            return bVar.m22174k();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownVerticalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        C0798b bVar = this.f4319a;
        if (bVar != null) {
            bVar.m22191c(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownHorizontalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        C0798b bVar = this.f4319a;
        if (bVar != null) {
            return bVar.m22176j();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownHorizontalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f4319a != null) {
            this.f4320b = i;
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f4319a != null) {
            return this.f4320b;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownWidth();
        }
        return 0;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f4326i) {
            this.f4325h = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f4319a != null) {
            Context context = this.f4323f;
            if (context == null) {
                context = getContext();
            }
            this.f4319a.mo21717a(new C0797a(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0798b bVar = this.f4319a;
        if (bVar != null && bVar.mo22188d()) {
            this.f4319a.mo22192c();
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener apVar = this.f4324g;
        if (apVar == null || !apVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f4319a != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m21723a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        C0798b bVar = this.f4319a;
        if (bVar == null) {
            return super.performClick();
        }
        if (bVar.mo22188d()) {
            return true;
        }
        this.f4319a.mo21720a();
        return true;
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        C0798b bVar = this.f4319a;
        if (bVar != null) {
            bVar.m21716a(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        C0798b bVar = this.f4319a;
        return bVar != null ? bVar.m21715b() : super.getPrompt();
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper gVar = this.f4322e;
        if (gVar != null) {
            gVar.m21798a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper gVar = this.f4322e;
        if (gVar != null) {
            gVar.m21795a(drawable);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper gVar = this.f4322e;
        if (gVar != null) {
            gVar.m21797a(colorStateList);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper gVar = this.f4322e;
        if (gVar != null) {
            return gVar.m21799a();
        }
        return null;
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper gVar = this.f4322e;
        if (gVar != null) {
            gVar.m21796a(mode);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper gVar = this.f4322e;
        if (gVar != null) {
            return gVar.m21793b();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper gVar = this.f4322e;
        if (gVar != null) {
            gVar.m21790c();
        }
    }

    /* renamed from: a */
    int m21723a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i2 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i2 = Math.max(i2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i2;
        }
        drawable.getPadding(this.f4321c);
        return i2 + this.f4321c.left + this.f4321c.right;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatSpinner.java */
    /* renamed from: android.support.v7.widget.y$a */
    /* loaded from: classes.dex */
    public static class C0797a implements ListAdapter, SpinnerAdapter {

        /* renamed from: a */
        private SpinnerAdapter f4329a;

        /* renamed from: b */
        private ListAdapter f4330b;

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        public C0797a(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f4329a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f4330b = (ListAdapter) spinnerAdapter;
            }
            if (theme == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                }
            } else if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                ThemedSpinnerAdapter bmVar = (ThemedSpinnerAdapter) spinnerAdapter;
                if (bmVar.m22018a() == null) {
                    bmVar.m22017a(theme);
                }
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f4329a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f4329a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f4329a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f4329a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f4329a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f4329a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f4329a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f4330b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f4330b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatSpinner.java */
    /* renamed from: android.support.v7.widget.y$b */
    /* loaded from: classes.dex */
    public class C0798b extends ListPopupWindow {

        /* renamed from: a */
        ListAdapter f4331a;

        /* renamed from: h */
        private CharSequence f4333h;

        /* renamed from: i */
        private final Rect f4334i = new Rect();

        public C0798b(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            m22194b(AppCompatSpinner.this);
            m22197a(true);
            m22203a(0);
            m22199a(new AdapterView.OnItemClickListener() { // from class: android.support.v7.widget.y.b.1
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                    AppCompatSpinner.this.setSelection(i2);
                    if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                        AppCompatSpinner.this.performItemClick(view, i2, C0798b.this.f4331a.getItemId(i2));
                    }
                    C0798b.this.mo22192c();
                }
            });
        }

        @Override // android.support.p036v7.widget.ListPopupWindow
        /* renamed from: a */
        public void mo21717a(ListAdapter listAdapter) {
            super.mo21717a(listAdapter);
            this.f4331a = listAdapter;
        }

        /* renamed from: b */
        public CharSequence m21715b() {
            return this.f4333h;
        }

        /* renamed from: a */
        public void m21716a(CharSequence charSequence) {
            this.f4333h = charSequence;
        }

        /* renamed from: f */
        void m21714f() {
            Drawable h = m22180h();
            int i = 0;
            if (h != null) {
                h.getPadding(AppCompatSpinner.this.f4321c);
                i = C0776by.m21893a(AppCompatSpinner.this) ? AppCompatSpinner.this.f4321c.right : -AppCompatSpinner.this.f4321c.left;
            } else {
                Rect rect = AppCompatSpinner.this.f4321c;
                AppCompatSpinner.this.f4321c.right = 0;
                rect.left = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            if (AppCompatSpinner.this.f4320b == -2) {
                int a = AppCompatSpinner.this.m21723a((SpinnerAdapter) this.f4331a, m22180h());
                int i2 = (AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels - AppCompatSpinner.this.f4321c.left) - AppCompatSpinner.this.f4321c.right;
                if (a > i2) {
                    a = i2;
                }
                m22181g(Math.max(a, (width - paddingLeft) - paddingRight));
            } else if (AppCompatSpinner.this.f4320b == -1) {
                m22181g((width - paddingLeft) - paddingRight);
            } else {
                m22181g(AppCompatSpinner.this.f4320b);
            }
            m22191c(C0776by.m21893a(AppCompatSpinner.this) ? i + ((width - paddingRight) - m22173l()) : i + paddingLeft);
        }

        @Override // android.support.p036v7.widget.ListPopupWindow, android.support.p036v7.view.menu.ShowableListMenu
        /* renamed from: a */
        public void mo21720a() {
            ViewTreeObserver viewTreeObserver;
            boolean d = mo22188d();
            m21714f();
            m22177i(2);
            super.mo21720a();
            mo22186e().setChoiceMode(1);
            m22175j(AppCompatSpinner.this.getSelectedItemPosition());
            if (!d && (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) != null) {
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: android.support.v7.widget.y.b.2
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        C0798b bVar = C0798b.this;
                        if (!bVar.m21718a(AppCompatSpinner.this)) {
                            C0798b.this.mo22192c();
                            return;
                        }
                        C0798b.this.m21714f();
                        C0798b.super.mo21720a();
                    }
                };
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
                m22198a(new PopupWindow.OnDismissListener() { // from class: android.support.v7.widget.y.b.3
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public void onDismiss() {
                        ViewTreeObserver viewTreeObserver2 = AppCompatSpinner.this.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            viewTreeObserver2.removeGlobalOnLayoutListener(onGlobalLayoutListener);
                        }
                    }
                });
            }
        }

        /* renamed from: a */
        boolean m21718a(View view) {
            return ViewCompat.m23648z(view) && view.getGlobalVisibleRect(this.f4334i);
        }
    }
}
