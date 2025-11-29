package androidx.appcompat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.C0060R;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class AppCompatSpinner extends Spinner implements TintableBackgroundView {

    /* renamed from: c */
    private static final int[] f1081c = {16843505};

    /* renamed from: d */
    private static final int f1082d = 15;

    /* renamed from: e */
    private static final String f1083e = "AppCompatSpinner";

    /* renamed from: f */
    private static final int f1084f = 0;

    /* renamed from: g */
    private static final int f1085g = 1;

    /* renamed from: h */
    private static final int f1086h = -1;

    /* renamed from: a */
    int f1087a;

    /* renamed from: b */
    final Rect f1088b;

    /* renamed from: i */
    private final AppCompatBackgroundHelper f1089i;

    /* renamed from: j */
    private final Context f1090j;

    /* renamed from: k */
    private ForwardingListener f1091k;

    /* renamed from: l */
    private SpinnerAdapter f1092l;

    /* renamed from: m */
    private final boolean f1093m;

    /* renamed from: n */
    private AbstractC0196d f1094n;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d */
    /* loaded from: classes.dex */
    public interface AbstractC0196d {
        /* renamed from: a */
        CharSequence mo38078a();

        /* renamed from: a */
        void mo38077a(int i);

        /* renamed from: a */
        void mo38076a(int i, int i2);

        /* renamed from: a */
        void mo38075a(Drawable drawable);

        /* renamed from: a */
        void mo38028a(ListAdapter listAdapter);

        /* renamed from: a */
        void mo38074a(CharSequence charSequence);

        /* renamed from: b */
        Drawable mo38073b();

        /* renamed from: b */
        void mo38072b(int i);

        /* renamed from: c */
        int mo38071c();

        /* renamed from: c */
        void mo38070c(int i);

        /* renamed from: d */
        void mo38069d();

        /* renamed from: e */
        boolean mo38068e();

        /* renamed from: f */
        int mo38067f();

        /* renamed from: g */
        int mo38066g();
    }

    public AppCompatSpinner(Context context) {
        this(context, (AttributeSet) null);
    }

    public AppCompatSpinner(Context context, int i) {
        this(context, null, C0060R.attr.spinnerStyle, i);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.spinnerStyle);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
        if (r11 != null) goto L_0x004a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        r11.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
        if (r11 == null) goto L_0x0066;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) {
        /*
            r6 = this;
            r6.<init>(r7, r8, r9)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.f1088b = r0
            int[] r0 = androidx.appcompat.C0060R.styleable.Spinner
            r1 = 0
            androidx.appcompat.widget.af r0 = androidx.appcompat.widget.TintTypedArray.m37787a(r7, r8, r0, r9, r1)
            androidx.appcompat.widget.d r2 = new androidx.appcompat.widget.d
            r2.<init>(r6)
            r6.f1089i = r2
            if (r11 == 0) goto L_0x0022
            androidx.appcompat.view.d r2 = new androidx.appcompat.view.d
            r2.<init>(r7, r11)
            r6.f1090j = r2
            goto L_0x0034
        L_0x0022:
            int r11 = androidx.appcompat.C0060R.styleable.Spinner_popupTheme
            int r11 = r0.m37769g(r11, r1)
            if (r11 == 0) goto L_0x0032
            androidx.appcompat.view.d r2 = new androidx.appcompat.view.d
            r2.<init>(r7, r11)
            r6.f1090j = r2
            goto L_0x0034
        L_0x0032:
            r6.f1090j = r7
        L_0x0034:
            r11 = -1
            r2 = 0
            if (r10 != r11) goto L_0x0066
            int[] r11 = androidx.appcompat.widget.AppCompatSpinner.f1081c     // Catch: all -> 0x0050, Exception -> 0x0053
            android.content.res.TypedArray r11 = r7.obtainStyledAttributes(r8, r11, r9, r1)     // Catch: all -> 0x0050, Exception -> 0x0053
            boolean r3 = r11.hasValue(r1)     // Catch: Exception -> 0x004e, all -> 0x005f
            if (r3 == 0) goto L_0x0048
            int r10 = r11.getInt(r1, r1)     // Catch: Exception -> 0x004e, all -> 0x005f
        L_0x0048:
            if (r11 == 0) goto L_0x0066
        L_0x004a:
            r11.recycle()
            goto L_0x0066
        L_0x004e:
            r3 = move-exception
            goto L_0x0055
        L_0x0050:
            r7 = move-exception
            r11 = r2
            goto L_0x0060
        L_0x0053:
            r3 = move-exception
            r11 = r2
        L_0x0055:
            java.lang.String r4 = "AppCompatSpinner"
            java.lang.String r5 = "Could not read android:spinnerMode"
            android.util.Log.i(r4, r5, r3)     // Catch: all -> 0x005f
            if (r11 == 0) goto L_0x0066
            goto L_0x004a
        L_0x005f:
            r7 = move-exception
        L_0x0060:
            if (r11 == 0) goto L_0x0065
            r11.recycle()
        L_0x0065:
            throw r7
        L_0x0066:
            switch(r10) {
                case 0: goto L_0x00a1;
                case 1: goto L_0x006a;
                default: goto L_0x0069;
            }
        L_0x0069:
            goto L_0x00b3
        L_0x006a:
            androidx.appcompat.widget.AppCompatSpinner$c r10 = new androidx.appcompat.widget.AppCompatSpinner$c
            android.content.Context r11 = r6.f1090j
            r10.<init>(r11, r8, r9)
            android.content.Context r11 = r6.f1090j
            int[] r3 = androidx.appcompat.C0060R.styleable.Spinner
            androidx.appcompat.widget.af r11 = androidx.appcompat.widget.TintTypedArray.m37787a(r11, r8, r3, r9, r1)
            int r1 = androidx.appcompat.C0060R.styleable.Spinner_android_dropDownWidth
            r3 = -2
            int r1 = r11.m37771f(r1, r3)
            r6.f1087a = r1
            int r1 = androidx.appcompat.C0060R.styleable.Spinner_android_popupBackground
            android.graphics.drawable.Drawable r1 = r11.m37797a(r1)
            r10.m38032a(r1)
            int r1 = androidx.appcompat.C0060R.styleable.Spinner_android_prompt
            java.lang.String r1 = r0.m37775e(r1)
            r10.mo38074a(r1)
            r11.m37776e()
            r6.f1094n = r10
            androidx.appcompat.widget.AppCompatSpinner$1 r11 = new androidx.appcompat.widget.AppCompatSpinner$1
            r11.<init>(r6)
            r6.f1091k = r11
            goto L_0x00b3
        L_0x00a1:
            androidx.appcompat.widget.AppCompatSpinner$a r10 = new androidx.appcompat.widget.AppCompatSpinner$a
            r10.<init>()
            r6.f1094n = r10
            androidx.appcompat.widget.AppCompatSpinner$d r10 = r6.f1094n
            int r11 = androidx.appcompat.C0060R.styleable.Spinner_android_prompt
            java.lang.String r11 = r0.m37775e(r11)
            r10.mo38074a(r11)
        L_0x00b3:
            int r10 = androidx.appcompat.C0060R.styleable.Spinner_android_entries
            java.lang.CharSequence[] r10 = r0.m37768h(r10)
            if (r10 == 0) goto L_0x00cb
            android.widget.ArrayAdapter r11 = new android.widget.ArrayAdapter
            r1 = 17367048(0x1090008, float:2.5162948E-38)
            r11.<init>(r7, r1, r10)
            int r7 = androidx.appcompat.C0060R.C0063layout.support_simple_spinner_dropdown_item
            r11.setDropDownViewResource(r7)
            r6.setAdapter(r11)
        L_0x00cb:
            r0.m37776e()
            r7 = 1
            r6.f1093m = r7
            android.widget.SpinnerAdapter r7 = r6.f1092l
            if (r7 == 0) goto L_0x00da
            r6.setAdapter(r7)
            r6.f1092l = r2
        L_0x00da:
            androidx.appcompat.widget.d r7 = r6.f1089i
            r7.m37706a(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1090j;
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        AbstractC0196d dVar = this.f1094n;
        if (dVar != null) {
            dVar.mo38075a(drawable);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(@DrawableRes int i) {
        setPopupBackgroundDrawable(AppCompatResources.m38901b(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        AbstractC0196d dVar = this.f1094n;
        if (dVar != null) {
            return dVar.mo38073b();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getPopupBackground();
        }
        return null;
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        AbstractC0196d dVar = this.f1094n;
        if (dVar != null) {
            dVar.mo38077a(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        AbstractC0196d dVar = this.f1094n;
        if (dVar != null) {
            return dVar.mo38071c();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownVerticalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        AbstractC0196d dVar = this.f1094n;
        if (dVar != null) {
            dVar.mo38070c(i);
            this.f1094n.mo38072b(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownHorizontalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        AbstractC0196d dVar = this.f1094n;
        if (dVar != null) {
            return dVar.mo38067f();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownHorizontalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f1094n != null) {
            this.f1087a = i;
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f1094n != null) {
            return this.f1087a;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownWidth();
        }
        return 0;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1093m) {
            this.f1092l = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1094n != null) {
            Context context = this.f1090j;
            if (context == null) {
                context = getContext();
            }
            this.f1094n.mo38028a(new C0191b(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC0196d dVar = this.f1094n;
        if (dVar != null && dVar.mo38068e()) {
            this.f1094n.mo38069d();
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener sVar = this.f1091k;
        if (sVar == null || !sVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f1094n != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m38084a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        AbstractC0196d dVar = this.f1094n;
        if (dVar == null) {
            return super.performClick();
        }
        if (dVar.mo38068e()) {
            return true;
        }
        m38085a();
        return true;
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        AbstractC0196d dVar = this.f1094n;
        if (dVar != null) {
            dVar.mo38074a(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        AbstractC0196d dVar = this.f1094n;
        return dVar != null ? dVar.mo38078a() : super.getPrompt();
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper dVar = this.f1089i;
        if (dVar != null) {
            dVar.m37710a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper dVar = this.f1089i;
        if (dVar != null) {
            dVar.m37707a(drawable);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper dVar = this.f1089i;
        if (dVar != null) {
            dVar.m37709a(colorStateList);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper dVar = this.f1089i;
        if (dVar != null) {
            return dVar.m37711a();
        }
        return null;
    }

    @Override // androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper dVar = this.f1089i;
        if (dVar != null) {
            dVar.m37708a(mode);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper dVar = this.f1089i;
        if (dVar != null) {
            return dVar.m37705b();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper dVar = this.f1089i;
        if (dVar != null) {
            dVar.m37702c();
        }
    }

    /* renamed from: a */
    int m38084a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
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
        drawable.getPadding(this.f1088b);
        return i2 + this.f1088b.left + this.f1088b.right;
    }

    @VisibleForTesting
    final AbstractC0196d getInternalPopup() {
        return this.f1094n;
    }

    /* renamed from: a */
    void m38085a() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f1094n.mo38076a(getTextDirection(), getTextAlignment());
        } else {
            this.f1094n.mo38076a(-1, -1);
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        AbstractC0196d dVar = this.f1094n;
        savedState.f1098a = dVar != null && dVar.mo38068e();
        return savedState;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.f1098a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (!AppCompatSpinner.this.getInternalPopup().mo38068e()) {
                        AppCompatSpinner.this.m38085a();
                    }
                    ViewTreeObserver viewTreeObserver2 = AppCompatSpinner.this.getViewTreeObserver();
                    if (viewTreeObserver2 == null) {
                        return;
                    }
                    if (Build.VERSION.SDK_INT >= 16) {
                        viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    } else {
                        viewTreeObserver2.removeGlobalOnLayoutListener(this);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.appcompat.widget.AppCompatSpinner.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        boolean f1098a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f1098a = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.f1098a ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$b */
    /* loaded from: classes.dex */
    public static class C0191b implements ListAdapter, SpinnerAdapter {

        /* renamed from: a */
        private SpinnerAdapter f1103a;

        /* renamed from: b */
        private ListAdapter f1104b;

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        public C0191b(@Nullable SpinnerAdapter spinnerAdapter, @Nullable Resources.Theme theme) {
            this.f1103a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1104b = (ListAdapter) spinnerAdapter;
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
                ThemedSpinnerAdapter abVar = (ThemedSpinnerAdapter) spinnerAdapter;
                if (abVar.m37806a() == null) {
                    abVar.m37805a(theme);
                }
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1103a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f1103a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f1103a;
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
            SpinnerAdapter spinnerAdapter = this.f1103a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1103a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1103a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1103a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1104b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f1104b;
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

    @VisibleForTesting
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$a */
    /* loaded from: classes.dex */
    class DialogInterface$OnClickListenerC0190a implements DialogInterface.OnClickListener, AbstractC0196d {
        @VisibleForTesting

        /* renamed from: a */
        AlertDialog f1099a;

        /* renamed from: c */
        private ListAdapter f1101c;

        /* renamed from: d */
        private CharSequence f1102d;

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: b */
        public Drawable mo38073b() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: c */
        public int mo38071c() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: f */
        public int mo38067f() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: g */
        public int mo38066g() {
            return 0;
        }

        DialogInterface$OnClickListenerC0190a() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: d */
        public void mo38069d() {
            AlertDialog cVar = this.f1099a;
            if (cVar != null) {
                cVar.dismiss();
                this.f1099a = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: e */
        public boolean mo38068e() {
            AlertDialog cVar = this.f1099a;
            if (cVar != null) {
                return cVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public void mo38028a(ListAdapter listAdapter) {
            this.f1101c = listAdapter;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public void mo38074a(CharSequence charSequence) {
            this.f1102d = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public CharSequence mo38078a() {
            return this.f1102d;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public void mo38076a(int i, int i2) {
            if (this.f1101c != null) {
                AlertDialog.C0109a aVar = new AlertDialog.C0109a(AppCompatSpinner.this.getPopupContext());
                CharSequence charSequence = this.f1102d;
                if (charSequence != null) {
                    aVar.m38684a(charSequence);
                }
                this.f1099a = aVar.m38686a(this.f1101c, AppCompatSpinner.this.getSelectedItemPosition(), this).m38678b();
                ListView a = this.f1099a.m38715a();
                if (Build.VERSION.SDK_INT >= 17) {
                    a.setTextDirection(i);
                    a.setTextAlignment(i2);
                }
                this.f1099a.show();
            }
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AppCompatSpinner.this.setSelection(i);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i, this.f1101c.getItemId(i));
            }
            mo38069d();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public void mo38075a(Drawable drawable) {
            Log.e(AppCompatSpinner.f1083e, "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public void mo38077a(int i) {
            Log.e(AppCompatSpinner.f1083e, "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: b */
        public void mo38072b(int i) {
            Log.e(AppCompatSpinner.f1083e, "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: c */
        public void mo38070c(int i) {
            Log.e(AppCompatSpinner.f1083e, "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }
    }

    @VisibleForTesting
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$c */
    /* loaded from: classes.dex */
    class C0192c extends ListPopupWindow implements AbstractC0196d {

        /* renamed from: a */
        ListAdapter f1105a;

        /* renamed from: p */
        private CharSequence f1107p;

        /* renamed from: q */
        private final Rect f1108q = new Rect();

        /* renamed from: r */
        private int f1109r;

        public C0192c(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            m38020b(AppCompatSpinner.this);
            m38026a(true);
            m38011d(0);
            m38030a(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.c.1
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                    AppCompatSpinner.this.setSelection(i2);
                    if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                        AppCompatSpinner.this.performItemClick(view, i2, C0192c.this.f1105a.getItemId(i2));
                    }
                    C0192c.this.mo38012d();
                }
            });
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public void mo38028a(ListAdapter listAdapter) {
            super.mo38028a(listAdapter);
            this.f1105a = listAdapter;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public CharSequence mo38078a() {
            return this.f1107p;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public void mo38074a(CharSequence charSequence) {
            this.f1107p = charSequence;
        }

        /* renamed from: h */
        void m38079h() {
            int i;
            Drawable b = m38024b();
            int i2 = 0;
            if (b != null) {
                b.getPadding(AppCompatSpinner.this.f1088b);
                i2 = ViewUtils.m37740a(AppCompatSpinner.this) ? AppCompatSpinner.this.f1088b.right : -AppCompatSpinner.this.f1088b.left;
            } else {
                Rect rect = AppCompatSpinner.this.f1088b;
                AppCompatSpinner.this.f1088b.right = 0;
                rect.left = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            if (AppCompatSpinner.this.f1087a == -2) {
                int a = AppCompatSpinner.this.m38084a((SpinnerAdapter) this.f1105a, m38024b());
                int i3 = (AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels - AppCompatSpinner.this.f1088b.left) - AppCompatSpinner.this.f1088b.right;
                if (a > i3) {
                    a = i3;
                }
                m37999i(Math.max(a, (width - paddingLeft) - paddingRight));
            } else if (AppCompatSpinner.this.f1087a == -1) {
                m37999i((width - paddingLeft) - paddingRight);
            } else {
                m37999i(AppCompatSpinner.this.f1087a);
            }
            if (ViewUtils.m37740a(AppCompatSpinner.this)) {
                i = i2 + (((width - paddingRight) - m37986p()) - mo38066g());
            } else {
                i = i2 + paddingLeft + mo38066g();
            }
            m38023b(i);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: a */
        public void mo38076a(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean e = mo38008e();
            m38079h();
            m37993l(2);
            super.mo38025a_();
            ListView b_ = mo38018b_();
            b_.setChoiceMode(1);
            if (Build.VERSION.SDK_INT >= 17) {
                b_.setTextDirection(i);
                b_.setTextAlignment(i2);
            }
            m37991m(AppCompatSpinner.this.getSelectedItemPosition());
            if (!e && (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) != null) {
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.c.2
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        C0192c cVar = C0192c.this;
                        if (!cVar.m38081a(AppCompatSpinner.this)) {
                            C0192c.this.mo38012d();
                            return;
                        }
                        C0192c.this.m38079h();
                        C0192c.super.mo38025a_();
                    }
                };
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
                m38027a(new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.c.3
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
        boolean m38081a(View view) {
            return ViewCompat.m35270ai(view) && view.getGlobalVisibleRect(this.f1108q);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: c */
        public void mo38070c(int i) {
            this.f1109r = i;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0196d
        /* renamed from: g */
        public int mo38066g() {
            return this.f1109r;
        }
    }
}
