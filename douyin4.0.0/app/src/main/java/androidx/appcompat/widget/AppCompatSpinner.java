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
import androidx.annotation.NonNull;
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
    private static final int[] f1075c = {16843505};

    /* renamed from: d */
    private static final int f1076d = 15;

    /* renamed from: e */
    private static final String f1077e = "AppCompatSpinner";

    /* renamed from: f */
    private static final int f1078f = 0;

    /* renamed from: g */
    private static final int f1079g = 1;

    /* renamed from: h */
    private static final int f1080h = -1;

    /* renamed from: a */
    int f1081a;

    /* renamed from: b */
    final Rect f1082b;

    /* renamed from: i */
    private final AppCompatBackgroundHelper f1083i;

    /* renamed from: j */
    private final Context f1084j;

    /* renamed from: k */
    private ForwardingListener f1085k;

    /* renamed from: l */
    private SpinnerAdapter f1086l;

    /* renamed from: m */
    private final boolean f1087m;

    /* renamed from: n */
    private AbstractC0200d f1088n;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d */
    /* loaded from: classes.dex */
    public interface AbstractC0200d {
        /* renamed from: a */
        CharSequence mo43001a();

        /* renamed from: a */
        void mo43000a(int i);

        /* renamed from: a */
        void mo42999a(int i, int i2);

        /* renamed from: a */
        void mo42998a(Drawable drawable);

        /* renamed from: a */
        void mo42951a(ListAdapter listAdapter);

        /* renamed from: a */
        void mo42997a(CharSequence charSequence);

        /* renamed from: b */
        Drawable mo42996b();

        /* renamed from: b */
        void mo42995b(int i);

        /* renamed from: c */
        int mo42994c();

        /* renamed from: c */
        void mo42993c(int i);

        /* renamed from: d */
        void mo42992d();

        /* renamed from: e */
        boolean mo42991e();

        /* renamed from: f */
        int mo42990f();

        /* renamed from: g */
        int mo42989g();
    }

    public AppCompatSpinner(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public AppCompatSpinner(@NonNull Context context, int i) {
        this(context, null, C0060R.attr.spinnerStyle, i);
    }

    public AppCompatSpinner(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.spinnerStyle);
    }

    public AppCompatSpinner(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, -1);
    }

    public AppCompatSpinner(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
        if (r11 != null) goto L_0x0051;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        r11.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
        if (r11 == null) goto L_0x006d;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(@androidx.annotation.NonNull android.content.Context r7, @androidx.annotation.Nullable android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1084j;
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        AbstractC0200d dVar = this.f1088n;
        if (dVar != null) {
            dVar.mo42998a(drawable);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(@DrawableRes int i) {
        setPopupBackgroundDrawable(AppCompatResources.m43834b(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        AbstractC0200d dVar = this.f1088n;
        if (dVar != null) {
            return dVar.mo42996b();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getPopupBackground();
        }
        return null;
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        AbstractC0200d dVar = this.f1088n;
        if (dVar != null) {
            dVar.mo43000a(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        AbstractC0200d dVar = this.f1088n;
        if (dVar != null) {
            return dVar.mo42994c();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownVerticalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        AbstractC0200d dVar = this.f1088n;
        if (dVar != null) {
            dVar.mo42993c(i);
            this.f1088n.mo42995b(i);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownHorizontalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        AbstractC0200d dVar = this.f1088n;
        if (dVar != null) {
            return dVar.mo42990f();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownHorizontalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f1088n != null) {
            this.f1081a = i;
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f1088n != null) {
            return this.f1081a;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownWidth();
        }
        return 0;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1087m) {
            this.f1086l = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1088n != null) {
            Context context = this.f1084j;
            if (context == null) {
                context = getContext();
            }
            this.f1088n.mo42951a(new C0195b(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC0200d dVar = this.f1088n;
        if (dVar != null && dVar.mo42991e()) {
            this.f1088n.mo42992d();
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener sVar = this.f1085k;
        if (sVar == null || !sVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f1088n != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m43007a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        AbstractC0200d dVar = this.f1088n;
        if (dVar == null) {
            return super.performClick();
        }
        if (dVar.mo42991e()) {
            return true;
        }
        m43008a();
        return true;
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        AbstractC0200d dVar = this.f1088n;
        if (dVar != null) {
            dVar.mo42997a(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        AbstractC0200d dVar = this.f1088n;
        return dVar != null ? dVar.mo43001a() : super.getPrompt();
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper dVar = this.f1083i;
        if (dVar != null) {
            dVar.m42630a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper dVar = this.f1083i;
        if (dVar != null) {
            dVar.m42627a(drawable);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper dVar = this.f1083i;
        if (dVar != null) {
            dVar.m42629a(colorStateList);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper dVar = this.f1083i;
        if (dVar != null) {
            return dVar.m42631a();
        }
        return null;
    }

    @Override // androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper dVar = this.f1083i;
        if (dVar != null) {
            dVar.m42628a(mode);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper dVar = this.f1083i;
        if (dVar != null) {
            return dVar.m42625b();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper dVar = this.f1083i;
        if (dVar != null) {
            dVar.m42622c();
        }
    }

    /* renamed from: a */
    int m43007a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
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
        drawable.getPadding(this.f1082b);
        return i2 + this.f1082b.left + this.f1082b.right;
    }

    @VisibleForTesting
    final AbstractC0200d getInternalPopup() {
        return this.f1088n;
    }

    /* renamed from: a */
    void m43008a() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f1088n.mo42999a(getTextDirection(), getTextAlignment());
        } else {
            this.f1088n.mo42999a(-1, -1);
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        AbstractC0200d dVar = this.f1088n;
        savedState.f1092a = dVar != null && dVar.mo42991e();
        return savedState;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.f1092a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (!AppCompatSpinner.this.getInternalPopup().mo42991e()) {
                        AppCompatSpinner.this.m43008a();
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
        boolean f1092a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f1092a = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.f1092a ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$b */
    /* loaded from: classes.dex */
    public static class C0195b implements ListAdapter, SpinnerAdapter {

        /* renamed from: a */
        private SpinnerAdapter f1097a;

        /* renamed from: b */
        private ListAdapter f1098b;

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        public C0195b(@Nullable SpinnerAdapter spinnerAdapter, @Nullable Resources.Theme theme) {
            this.f1097a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1098b = (ListAdapter) spinnerAdapter;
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
                if (abVar.m42727a() == null) {
                    abVar.m42726a(theme);
                }
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1097a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f1097a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f1097a;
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
            SpinnerAdapter spinnerAdapter = this.f1097a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1097a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1097a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1097a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1098b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f1098b;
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
    class DialogInterface$OnClickListenerC0194a implements DialogInterface.OnClickListener, AbstractC0200d {
        @VisibleForTesting

        /* renamed from: a */
        AlertDialog f1093a;

        /* renamed from: c */
        private ListAdapter f1095c;

        /* renamed from: d */
        private CharSequence f1096d;

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: b */
        public Drawable mo42996b() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: c */
        public int mo42994c() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: f */
        public int mo42990f() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: g */
        public int mo42989g() {
            return 0;
        }

        DialogInterface$OnClickListenerC0194a() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: d */
        public void mo42992d() {
            AlertDialog cVar = this.f1093a;
            if (cVar != null) {
                cVar.dismiss();
                this.f1093a = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: e */
        public boolean mo42991e() {
            AlertDialog cVar = this.f1093a;
            if (cVar != null) {
                return cVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public void mo42951a(ListAdapter listAdapter) {
            this.f1095c = listAdapter;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public void mo42997a(CharSequence charSequence) {
            this.f1096d = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public CharSequence mo43001a() {
            return this.f1096d;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public void mo42999a(int i, int i2) {
            if (this.f1095c != null) {
                AlertDialog.C0112a aVar = new AlertDialog.C0112a(AppCompatSpinner.this.getPopupContext());
                CharSequence charSequence = this.f1096d;
                if (charSequence != null) {
                    aVar.m43609a(charSequence);
                }
                this.f1093a = aVar.m43611a(this.f1095c, AppCompatSpinner.this.getSelectedItemPosition(), this).m43603b();
                ListView a = this.f1093a.m43640a();
                if (Build.VERSION.SDK_INT >= 17) {
                    a.setTextDirection(i);
                    a.setTextAlignment(i2);
                }
                this.f1093a.show();
            }
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AppCompatSpinner.this.setSelection(i);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i, this.f1095c.getItemId(i));
            }
            mo42992d();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public void mo42998a(Drawable drawable) {
            Log.e(AppCompatSpinner.f1077e, "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public void mo43000a(int i) {
            Log.e(AppCompatSpinner.f1077e, "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: b */
        public void mo42995b(int i) {
            Log.e(AppCompatSpinner.f1077e, "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: c */
        public void mo42993c(int i) {
            Log.e(AppCompatSpinner.f1077e, "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }
    }

    @VisibleForTesting
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$c */
    /* loaded from: classes.dex */
    class C0196c extends ListPopupWindow implements AbstractC0200d {

        /* renamed from: a */
        ListAdapter f1099a;

        /* renamed from: p */
        private CharSequence f1101p;

        /* renamed from: q */
        private final Rect f1102q = new Rect();

        /* renamed from: r */
        private int f1103r;

        public C0196c(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            m42943b(AppCompatSpinner.this);
            m42949a(true);
            m42934d(0);
            m42953a(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.c.1
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                    AppCompatSpinner.this.setSelection(i2);
                    if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                        AppCompatSpinner.this.performItemClick(view, i2, C0196c.this.f1099a.getItemId(i2));
                    }
                    C0196c.this.mo42935d();
                }
            });
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public void mo42951a(ListAdapter listAdapter) {
            super.mo42951a(listAdapter);
            this.f1099a = listAdapter;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public CharSequence mo43001a() {
            return this.f1101p;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public void mo42997a(CharSequence charSequence) {
            this.f1101p = charSequence;
        }

        /* renamed from: h */
        void m43002h() {
            int i;
            Drawable b = m42947b();
            int i2 = 0;
            if (b != null) {
                b.getPadding(AppCompatSpinner.this.f1082b);
                i2 = ViewUtils.m42660a(AppCompatSpinner.this) ? AppCompatSpinner.this.f1082b.right : -AppCompatSpinner.this.f1082b.left;
            } else {
                Rect rect = AppCompatSpinner.this.f1082b;
                AppCompatSpinner.this.f1082b.right = 0;
                rect.left = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            if (AppCompatSpinner.this.f1081a == -2) {
                int a = AppCompatSpinner.this.m43007a((SpinnerAdapter) this.f1099a, m42947b());
                int i3 = (AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels - AppCompatSpinner.this.f1082b.left) - AppCompatSpinner.this.f1082b.right;
                if (a > i3) {
                    a = i3;
                }
                m42922i(Math.max(a, (width - paddingLeft) - paddingRight));
            } else if (AppCompatSpinner.this.f1081a == -1) {
                m42922i((width - paddingLeft) - paddingRight);
            } else {
                m42922i(AppCompatSpinner.this.f1081a);
            }
            if (ViewUtils.m42660a(AppCompatSpinner.this)) {
                i = i2 + (((width - paddingRight) - m42909p()) - mo42989g());
            } else {
                i = i2 + paddingLeft + mo42989g();
            }
            m42946b(i);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: a */
        public void mo42999a(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean e = mo42931e();
            m43002h();
            m42916l(2);
            super.mo42948a_();
            ListView b_ = mo42941b_();
            b_.setChoiceMode(1);
            if (Build.VERSION.SDK_INT >= 17) {
                b_.setTextDirection(i);
                b_.setTextAlignment(i2);
            }
            m42914m(AppCompatSpinner.this.getSelectedItemPosition());
            if (!e && (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) != null) {
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.c.2
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        C0196c cVar = C0196c.this;
                        if (!cVar.m43004a(AppCompatSpinner.this)) {
                            C0196c.this.mo42935d();
                            return;
                        }
                        C0196c.this.m43002h();
                        C0196c.super.mo42948a_();
                    }
                };
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
                m42950a(new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.c.3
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
        boolean m43004a(View view) {
            return ViewCompat.m39031ak(view) && view.getGlobalVisibleRect(this.f1102q);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: c */
        public void mo42993c(int i) {
            this.f1103r = i;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0200d
        /* renamed from: g */
        public int mo42989g() {
            return this.f1103r;
        }
    }
}
