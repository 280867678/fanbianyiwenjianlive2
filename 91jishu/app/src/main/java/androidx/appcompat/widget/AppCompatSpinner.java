package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.DialogInterfaceC0065b;
import androidx.appcompat.view.menu.AbstractC0146p;
import p006b.p007a.C0863a;
import p006b.p007a.C0869g;
import p006b.p007a.C0872j;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p007a.p014o.C0897d;
import p006b.p028g.p038l.AbstractC1148u;
import p006b.p028g.p038l.C1150w;

/* loaded from: classes.dex */
public class AppCompatSpinner extends Spinner implements AbstractC1148u {

    /* renamed from: a */
    private static final int[] f785a = {16843505};

    /* renamed from: b */
    private final C0236e f786b;

    /* renamed from: c */
    private final Context f787c;

    /* renamed from: d */
    private AbstractView$OnTouchListenerC0274u f788d;

    /* renamed from: e */
    private SpinnerAdapter f789e;

    /* renamed from: f */
    private final boolean f790f;

    /* renamed from: g */
    private AbstractC0181g f791g;

    /* renamed from: h */
    int f792h;

    /* renamed from: i */
    final Rect f793i;

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$a */
    /* loaded from: classes.dex */
    class C0171a extends AbstractView$OnTouchListenerC0274u {

        /* renamed from: j */
        final /* synthetic */ C0175e f794j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0171a(View view, C0175e c0175e) {
            super(view);
            this.f794j = c0175e;
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
        /* renamed from: b */
        public AbstractC0146p mo25525b() {
            return this.f794j;
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: c */
        public boolean mo25524c() {
            if (!AppCompatSpinner.this.getInternalPopup().mo25998a()) {
                AppCompatSpinner.this.m26005b();
                return true;
            }
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$b */
    /* loaded from: classes.dex */
    class ViewTreeObserver$OnGlobalLayoutListenerC0172b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC0172b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().mo25998a()) {
                AppCompatSpinner.this.m26005b();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                } else {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$c */
    /* loaded from: classes.dex */
    class DialogInterface$OnClickListenerC0173c implements AbstractC0181g, DialogInterface.OnClickListener {

        /* renamed from: a */
        DialogInterfaceC0065b f797a;

        /* renamed from: b */
        private ListAdapter f798b;

        /* renamed from: c */
        private CharSequence f799c;

        DialogInterface$OnClickListenerC0173c() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: a */
        public boolean mo25998a() {
            DialogInterfaceC0065b dialogInterfaceC0065b = this.f797a;
            if (dialogInterfaceC0065b != null) {
                return dialogInterfaceC0065b.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: b */
        public void mo25997b(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: c */
        public int mo25996c() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        public void dismiss() {
            DialogInterfaceC0065b dialogInterfaceC0065b = this.f797a;
            if (dialogInterfaceC0065b != null) {
                dialogInterfaceC0065b.dismiss();
                this.f797a = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: e */
        public void mo25995e(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: f */
        public CharSequence mo25994f() {
            return this.f799c;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: h */
        public Drawable mo25993h() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: i */
        public void mo25992i(CharSequence charSequence) {
            this.f799c = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: j */
        public void mo25991j(int i) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: l */
        public void mo25990l(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: m */
        public void mo25989m(int i, int i2) {
            if (this.f798b == null) {
                return;
            }
            DialogInterfaceC0065b.C0066a c0066a = new DialogInterfaceC0065b.C0066a(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f799c;
            if (charSequence != null) {
                c0066a.setTitle(charSequence);
            }
            DialogInterfaceC0065b create = c0066a.m26420j(this.f798b, AppCompatSpinner.this.getSelectedItemPosition(), this).create();
            this.f797a = create;
            ListView m26432e = create.m26432e();
            if (Build.VERSION.SDK_INT >= 17) {
                m26432e.setTextDirection(i);
                m26432e.setTextAlignment(i2);
            }
            this.f797a.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: n */
        public int mo25988n() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: o */
        public void mo25492o(ListAdapter listAdapter) {
            this.f798b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AppCompatSpinner.this.setSelection(i);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i, this.f798b.getItemId(i));
            }
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d */
    /* loaded from: classes.dex */
    public static class C0174d implements ListAdapter, SpinnerAdapter {

        /* renamed from: a */
        private SpinnerAdapter f801a;

        /* renamed from: b */
        private ListAdapter f802b;

        public C0174d(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f801a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f802b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                    ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                    if (themedSpinnerAdapter.getDropDownViewTheme() == theme) {
                        return;
                    }
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                } else if (!(spinnerAdapter instanceof AbstractC0233c0)) {
                } else {
                    AbstractC0233c0 abstractC0233c0 = (AbstractC0233c0) spinnerAdapter;
                    if (abstractC0233c0.getDropDownViewTheme() != null) {
                        return;
                    }
                    abstractC0233c0.setDropDownViewTheme(theme);
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f802b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f801a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f801a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f801a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f801a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f801a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f802b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f801a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f801a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e */
    /* loaded from: classes.dex */
    class C0175e extends C0277v implements AbstractC0181g {

        /* renamed from: L */
        private CharSequence f803L;

        /* renamed from: M */
        ListAdapter f804M;

        /* renamed from: N */
        private final Rect f805N = new Rect();

        /* renamed from: O */
        private int f806O;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e$a */
        /* loaded from: classes.dex */
        class C0176a implements AdapterView.OnItemClickListener {

            /* renamed from: a */
            final /* synthetic */ AppCompatSpinner f808a;

            C0176a(AppCompatSpinner appCompatSpinner) {
                this.f808a = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                AppCompatSpinner.this.setSelection(i);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    C0175e c0175e = C0175e.this;
                    AppCompatSpinner.this.performItemClick(view, i, c0175e.f804M.getItemId(i));
                }
                C0175e.this.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e$b */
        /* loaded from: classes.dex */
        class ViewTreeObserver$OnGlobalLayoutListenerC0177b implements ViewTreeObserver.OnGlobalLayoutListener {
            ViewTreeObserver$OnGlobalLayoutListenerC0177b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                C0175e c0175e = C0175e.this;
                if (!c0175e.m26001T(AppCompatSpinner.this)) {
                    C0175e.this.dismiss();
                    return;
                }
                C0175e.this.m26003R();
                C0175e.super.show();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e$c */
        /* loaded from: classes.dex */
        class C0178c implements PopupWindow.OnDismissListener {

            /* renamed from: a */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f811a;

            C0178c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f811a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f811a);
                }
            }
        }

        public C0175e(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            m25514C(AppCompatSpinner.this);
            m25508I(true);
            m25503N(0);
            m25506K(new C0176a(AppCompatSpinner.this));
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
        /* renamed from: R */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void m26003R() {
            int i;
            Drawable m25496h = m25496h();
            int i2 = 0;
            if (m25496h != null) {
                m25496h.getPadding(AppCompatSpinner.this.f793i);
                i2 = C0258m0.m25642b(AppCompatSpinner.this) ? AppCompatSpinner.this.f793i.right : -AppCompatSpinner.this.f793i.left;
            } else {
                Rect rect = AppCompatSpinner.this.f793i;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i3 = appCompatSpinner.f792h;
            if (i3 == -2) {
                int m26006a = appCompatSpinner.m26006a((SpinnerAdapter) this.f804M, m25496h());
                int i4 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.f793i;
                int i5 = (i4 - rect2.left) - rect2.right;
                if (m26006a > i5) {
                    m26006a = i5;
                }
                i = Math.max(m26006a, (width - paddingLeft) - paddingRight);
            } else if (i3 != -1) {
                m25512E(i3);
                m25497e(!C0258m0.m25642b(AppCompatSpinner.this) ? i2 + (((width - paddingRight) - m25482y()) - m26002S()) : i2 + paddingLeft + m26002S());
            } else {
                i = (width - paddingLeft) - paddingRight;
            }
            m25512E(i);
            m25497e(!C0258m0.m25642b(AppCompatSpinner.this) ? i2 + (((width - paddingRight) - m25482y()) - m26002S()) : i2 + paddingLeft + m26002S());
        }

        /* renamed from: S */
        public int m26002S() {
            return this.f806O;
        }

        /* renamed from: T */
        boolean m26001T(View view) {
            return C1150w.m21567R(view) && view.getGlobalVisibleRect(this.f805N);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: f */
        public CharSequence mo25994f() {
            return this.f803L;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: i */
        public void mo25992i(CharSequence charSequence) {
            this.f803L = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: l */
        public void mo25990l(int i) {
            this.f806O = i;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: m */
        public void mo25989m(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean mo25500a = mo25500a();
            m26003R();
            m25509H(2);
            super.show();
            ListView mo25494k = mo25494k();
            mo25494k.setChoiceMode(1);
            if (Build.VERSION.SDK_INT >= 17) {
                mo25494k.setTextDirection(i);
                mo25494k.setTextAlignment(i2);
            }
            m25502O(AppCompatSpinner.this.getSelectedItemPosition());
            if (!mo25500a && (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) != null) {
                ViewTreeObserver$OnGlobalLayoutListenerC0177b viewTreeObserver$OnGlobalLayoutListenerC0177b = new ViewTreeObserver$OnGlobalLayoutListenerC0177b();
                viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserver$OnGlobalLayoutListenerC0177b);
                m25507J(new C0178c(viewTreeObserver$OnGlobalLayoutListenerC0177b));
            }
        }

        @Override // androidx.appcompat.widget.C0277v, androidx.appcompat.widget.AppCompatSpinner.AbstractC0181g
        /* renamed from: o */
        public void mo25492o(ListAdapter listAdapter) {
            super.mo25492o(listAdapter);
            this.f804M = listAdapter;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f */
    /* loaded from: classes.dex */
    public static class C0179f extends View.BaseSavedState {
        public static final Parcelable.Creator<C0179f> CREATOR = new C0180a();

        /* renamed from: a */
        boolean f813a;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f$a */
        /* loaded from: classes.dex */
        class C0180a implements Parcelable.Creator<C0179f> {
            C0180a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0179f createFromParcel(Parcel parcel) {
                return new C0179f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0179f[] newArray(int i) {
                return new C0179f[i];
            }
        }

        C0179f(Parcel parcel) {
            super(parcel);
            this.f813a = parcel.readByte() != 0;
        }

        C0179f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.f813a ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$g */
    /* loaded from: classes.dex */
    public interface AbstractC0181g {
        /* renamed from: a */
        boolean mo25998a();

        /* renamed from: b */
        void mo25997b(Drawable drawable);

        /* renamed from: c */
        int mo25996c();

        void dismiss();

        /* renamed from: e */
        void mo25995e(int i);

        /* renamed from: f */
        CharSequence mo25994f();

        /* renamed from: h */
        Drawable mo25993h();

        /* renamed from: i */
        void mo25992i(CharSequence charSequence);

        /* renamed from: j */
        void mo25991j(int i);

        /* renamed from: l */
        void mo25990l(int i);

        /* renamed from: m */
        void mo25989m(int i, int i2);

        /* renamed from: n */
        int mo25988n();

        /* renamed from: o */
        void mo25492o(ListAdapter listAdapter);
    }

    public AppCompatSpinner(Context context) {
        this(context, null);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0863a.f4226L);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
        if (r11 == null) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.appcompat.widget.AppCompatSpinner, android.view.View, android.widget.Spinner] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i, int i2, Resources.Theme theme) {
        super(context, attributeSet, i);
        C0897d c0897d;
        ?? r11;
        TypedArray typedArray;
        TypedArray typedArray2;
        CharSequence[] m25705q;
        SpinnerAdapter spinnerAdapter;
        this.f793i = new Rect();
        C0222b0.m25798a(this, getContext());
        C0242g0 m25700v = C0242g0.m25700v(context, attributeSet, C0872j.f4426C2, i, 0);
        this.f786b = new C0236e(this);
        try {
            if (theme != null) {
                c0897d = new C0897d(context, theme);
            } else {
                int m25708n = m25700v.m25708n(C0872j.f4451H2, 0);
                if (m25708n == 0) {
                    this.f787c = context;
                    r11 = -1;
                    typedArray = null;
                    if (i2 == -1) {
                        try {
                            typedArray2 = context.obtainStyledAttributes(attributeSet, f785a, i, 0);
                            try {
                                boolean hasValue = typedArray2.hasValue(0);
                                r11 = typedArray2;
                                if (hasValue) {
                                    i2 = typedArray2.getInt(0, 0);
                                    r11 = typedArray2;
                                }
                            } catch (Exception e) {
                                e = e;
                                Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                                r11 = typedArray2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            typedArray2 = null;
                        } catch (Throwable th) {
                            th = th;
                            if (typedArray != null) {
                                typedArray.recycle();
                            }
                            throw th;
                        }
                        r11.recycle();
                    }
                    if (i2 != 0) {
                        DialogInterface$OnClickListenerC0173c dialogInterface$OnClickListenerC0173c = new DialogInterface$OnClickListenerC0173c();
                        this.f791g = dialogInterface$OnClickListenerC0173c;
                        dialogInterface$OnClickListenerC0173c.mo25992i(m25700v.m25707o(C0872j.f4441F2));
                    } else if (i2 == 1) {
                        C0175e c0175e = new C0175e(this.f787c, attributeSet, i);
                        C0242g0 m25700v2 = C0242g0.m25700v(this.f787c, attributeSet, C0872j.f4426C2, i, 0);
                        this.f792h = m25700v2.m25709m(C0872j.f4446G2, -2);
                        c0175e.m25499b(m25700v2.m25715g(C0872j.f4436E2));
                        c0175e.mo25992i(m25700v.m25707o(C0872j.f4441F2));
                        m25700v2.m25699w();
                        this.f791g = c0175e;
                        this.f788d = new C0171a(this, c0175e);
                    }
                    m25705q = m25700v.m25705q(C0872j.f4431D2);
                    if (m25705q != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, 17367048, m25705q);
                        arrayAdapter.setDropDownViewResource(C0869g.f4393v);
                        setAdapter(arrayAdapter);
                    }
                    m25700v.m25699w();
                    this.f790f = true;
                    spinnerAdapter = this.f789e;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f789e = null;
                    }
                    this.f786b.m25753e(attributeSet, i);
                    return;
                }
                c0897d = new C0897d(context, m25708n);
            }
            if (i2 == -1) {
            }
            if (i2 != 0) {
            }
            m25705q = m25700v.m25705q(C0872j.f4431D2);
            if (m25705q != null) {
            }
            m25700v.m25699w();
            this.f790f = true;
            spinnerAdapter = this.f789e;
            if (spinnerAdapter != null) {
            }
            this.f786b.m25753e(attributeSet, i);
            return;
        } catch (Throwable th2) {
            th = th2;
            typedArray = r11;
        }
        this.f787c = c0897d;
        r11 = -1;
        typedArray = null;
    }

    /* renamed from: a */
    int m26006a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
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
        drawable.getPadding(this.f793i);
        Rect rect = this.f793i;
        return i2 + rect.left + rect.right;
    }

    /* renamed from: b */
    void m26005b() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f791g.mo25989m(getTextDirection(), getTextAlignment());
        } else {
            this.f791g.mo25989m(-1, -1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f786b;
        if (c0236e != null) {
            c0236e.m25756b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        AbstractC0181g abstractC0181g = this.f791g;
        if (abstractC0181g != null) {
            return abstractC0181g.mo25996c();
        }
        if (Build.VERSION.SDK_INT < 16) {
            return 0;
        }
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        AbstractC0181g abstractC0181g = this.f791g;
        if (abstractC0181g != null) {
            return abstractC0181g.mo25988n();
        }
        if (Build.VERSION.SDK_INT < 16) {
            return 0;
        }
        return super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f791g != null) {
            return this.f792h;
        }
        if (Build.VERSION.SDK_INT < 16) {
            return 0;
        }
        return super.getDropDownWidth();
    }

    final AbstractC0181g getInternalPopup() {
        return this.f791g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        AbstractC0181g abstractC0181g = this.f791g;
        if (abstractC0181g != null) {
            return abstractC0181g.mo25993h();
        }
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        return super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f787c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        AbstractC0181g abstractC0181g = this.f791g;
        return abstractC0181g != null ? abstractC0181g.mo25994f() : super.getPrompt();
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f786b;
        if (c0236e != null) {
            return c0236e.m25755c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f786b;
        if (c0236e != null) {
            return c0236e.m25754d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC0181g abstractC0181g = this.f791g;
        if (abstractC0181g == null || !abstractC0181g.mo25998a()) {
            return;
        }
        this.f791g.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f791g == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m26006a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C0179f c0179f = (C0179f) parcelable;
        super.onRestoreInstanceState(c0179f.getSuperState());
        if (!c0179f.f813a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC0172b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        C0179f c0179f = new C0179f(super.onSaveInstanceState());
        AbstractC0181g abstractC0181g = this.f791g;
        c0179f.f813a = abstractC0181g != null && abstractC0181g.mo25998a();
        return c0179f;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractView$OnTouchListenerC0274u abstractView$OnTouchListenerC0274u = this.f788d;
        if (abstractView$OnTouchListenerC0274u == null || !abstractView$OnTouchListenerC0274u.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        AbstractC0181g abstractC0181g = this.f791g;
        if (abstractC0181g != null) {
            if (abstractC0181g.mo25998a()) {
                return true;
            }
            m26005b();
            return true;
        }
        return super.performClick();
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f790f) {
            this.f789e = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f791g == null) {
            return;
        }
        Context context = this.f787c;
        if (context == null) {
            context = getContext();
        }
        this.f791g.mo25492o(new C0174d(spinnerAdapter, context.getTheme()));
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f786b;
        if (c0236e != null) {
            c0236e.m25752f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f786b;
        if (c0236e != null) {
            c0236e.m25751g(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        AbstractC0181g abstractC0181g = this.f791g;
        if (abstractC0181g != null) {
            abstractC0181g.mo25990l(i);
            this.f791g.mo25995e(i);
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            super.setDropDownHorizontalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        AbstractC0181g abstractC0181g = this.f791g;
        if (abstractC0181g != null) {
            abstractC0181g.mo25991j(i);
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f791g != null) {
            this.f792h = i;
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        AbstractC0181g abstractC0181g = this.f791g;
        if (abstractC0181g != null) {
            abstractC0181g.mo25997b(drawable);
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(C0873a.m22740d(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        AbstractC0181g abstractC0181g = this.f791g;
        if (abstractC0181g != null) {
            abstractC0181g.mo25992i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f786b;
        if (c0236e != null) {
            c0236e.m25749i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f786b;
        if (c0236e != null) {
            c0236e.m25748j(mode);
        }
    }
}
