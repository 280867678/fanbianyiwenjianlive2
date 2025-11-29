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
import androidx.appcompat.app.DialogInterfaceC0055b;
import androidx.appcompat.view.menu.AbstractC0136p;
import p006b.p007a.C0845a;
import p006b.p007a.C0851g;
import p006b.p007a.C0854j;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p007a.p014o.C0879d;
import p006b.p028g.p038l.AbstractC1130u;
import p006b.p028g.p038l.C1132w;

/* loaded from: classes.dex */
public class AppCompatSpinner extends Spinner implements AbstractC1130u {

    /* renamed from: a */
    private static final int[] f785a = {16843505};

    /* renamed from: b */
    private final C0225e f786b;

    /* renamed from: c */
    private final Context f787c;

    /* renamed from: d */
    private AbstractView$OnTouchListenerC0263u f788d;

    /* renamed from: e */
    private SpinnerAdapter f789e;

    /* renamed from: f */
    private final boolean f790f;

    /* renamed from: g */
    private AbstractC0170g f791g;

    /* renamed from: h */
    int f792h;

    /* renamed from: i */
    final Rect f793i;

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$a */
    /* loaded from: classes.dex */
    class C0160a extends AbstractView$OnTouchListenerC0263u {

        /* renamed from: j */
        final /* synthetic */ C0164e f794j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0160a(View view, C0164e c0164e) {
            super(view);
            this.f794j = c0164e;
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
        /* renamed from: b */
        public AbstractC0136p mo459b() {
            return this.f794j;
        }

        @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: c */
        public boolean mo460c() {
            if (!AppCompatSpinner.this.getInternalPopup().mo1183a()) {
                AppCompatSpinner.this.mo1157b();
                return true;
            }
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$b */
    /* loaded from: classes.dex */
    class ViewTreeObserver$OnGlobalLayoutListenerC0161b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC0161b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().mo1183a()) {
                AppCompatSpinner.this.mo1157b();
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
    class DialogInterface$OnClickListenerC0162c implements AbstractC0170g, DialogInterface.OnClickListener {

        /* renamed from: a */
        DialogInterfaceC0055b f797a;

        /* renamed from: b */
        private ListAdapter f798b;

        /* renamed from: c */
        private CharSequence f799c;

        DialogInterface$OnClickListenerC0162c() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: a */
        public boolean mo1183a() {
            DialogInterfaceC0055b dialogInterfaceC0055b = this.f797a;
            if (dialogInterfaceC0055b != null) {
                return dialogInterfaceC0055b.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: b */
        public void mo1184b(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: c */
        public int mo1185c() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        public void dismiss() {
            DialogInterfaceC0055b dialogInterfaceC0055b = this.f797a;
            if (dialogInterfaceC0055b != null) {
                dialogInterfaceC0055b.dismiss();
                this.f797a = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: e */
        public void mo1187e(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: f */
        public CharSequence mo1188f() {
            return this.f799c;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: h */
        public Drawable mo1189h() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: i */
        public void mo1190i(CharSequence charSequence) {
            this.f799c = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: j */
        public void mo1191j(int i) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: l */
        public void mo1192l(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: m */
        public void mo1193m(int i, int i2) {
            if (this.f798b == null) {
                return;
            }
            DialogInterfaceC0055b.C0056a c0056a = new DialogInterfaceC0055b.C0056a(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f799c;
            if (charSequence != null) {
                c0056a.setTitle(charSequence);
            }
            DialogInterfaceC0055b create = c0056a.mo266j(this.f798b, AppCompatSpinner.this.getSelectedItemPosition(), this).create();
            this.f797a = create;
            ListView mo249e = create.mo249e();
            if (Build.VERSION.SDK_INT >= 17) {
                mo249e.setTextDirection(i);
                mo249e.setTextAlignment(i2);
            }
            this.f797a.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: n */
        public int mo1194n() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: o */
        public void mo1195o(ListAdapter listAdapter) {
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
    public static class C0163d implements ListAdapter, SpinnerAdapter {

        /* renamed from: a */
        private SpinnerAdapter f801a;

        /* renamed from: b */
        private ListAdapter f802b;

        public C0163d(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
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
                } else if (!(spinnerAdapter instanceof AbstractC0222c0)) {
                } else {
                    AbstractC0222c0 abstractC0222c0 = (AbstractC0222c0) spinnerAdapter;
                    if (abstractC0222c0.getDropDownViewTheme() != null) {
                        return;
                    }
                    abstractC0222c0.setDropDownViewTheme(theme);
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
    class C0164e extends C0266v implements AbstractC0170g {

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
        class C0165a implements AdapterView.OnItemClickListener {

            /* renamed from: a */
            final /* synthetic */ AppCompatSpinner f808a;

            C0165a(AppCompatSpinner appCompatSpinner) {
                this.f808a = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                AppCompatSpinner.this.setSelection(i);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    C0164e c0164e = C0164e.this;
                    AppCompatSpinner.this.performItemClick(view, i, c0164e.f804M.getItemId(i));
                }
                C0164e.this.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e$b */
        /* loaded from: classes.dex */
        class ViewTreeObserver$OnGlobalLayoutListenerC0166b implements ViewTreeObserver.OnGlobalLayoutListener {
            ViewTreeObserver$OnGlobalLayoutListenerC0166b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                C0164e c0164e = C0164e.this;
                if (!c0164e.mo1212T(AppCompatSpinner.this)) {
                    C0164e.this.dismiss();
                    return;
                }
                C0164e.this.mo1210R();
                C0164e.super.show();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e$c */
        /* loaded from: classes.dex */
        class C0167c implements PopupWindow.OnDismissListener {

            /* renamed from: a */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f811a;

            C0167c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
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

        public C0164e(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            mo1852C(AppCompatSpinner.this);
            mo1858I(true);
            mo1862N(0);
            mo1860K(new C0165a(AppCompatSpinner.this));
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
        /* renamed from: R */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void mo1210R() {
            int i;
            Drawable mo1868h = mo1868h();
            int i2 = 0;
            if (mo1868h != null) {
                mo1868h.getPadding(AppCompatSpinner.this.f793i);
                i2 = C0247m0.m1298b(AppCompatSpinner.this) ? AppCompatSpinner.this.f793i.right : -AppCompatSpinner.this.f793i.left;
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
                int mo1156a = appCompatSpinner.mo1156a((SpinnerAdapter) this.f804M, mo1868h());
                int i4 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.f793i;
                int i5 = (i4 - rect2.left) - rect2.right;
                if (mo1156a > i5) {
                    mo1156a = i5;
                }
                i = Math.max(mo1156a, (width - paddingLeft) - paddingRight);
            } else if (i3 != -1) {
                mo1854E(i3);
                mo1867e(!C0247m0.m1298b(AppCompatSpinner.this) ? i2 + (((width - paddingRight) - mo1877y()) - mo1211S()) : i2 + paddingLeft + mo1211S());
            } else {
                i = (width - paddingLeft) - paddingRight;
            }
            mo1854E(i);
            mo1867e(!C0247m0.m1298b(AppCompatSpinner.this) ? i2 + (((width - paddingRight) - mo1877y()) - mo1211S()) : i2 + paddingLeft + mo1211S());
        }

        /* renamed from: S */
        public int mo1211S() {
            return this.f806O;
        }

        /* renamed from: T */
        boolean mo1212T(View view) {
            return C1132w.m6281R(view) && view.getGlobalVisibleRect(this.f805N);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: f */
        public CharSequence mo1188f() {
            return this.f803L;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: i */
        public void mo1190i(CharSequence charSequence) {
            this.f803L = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: l */
        public void mo1192l(int i) {
            this.f806O = i;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: m */
        public void mo1193m(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean mo558a = mo558a();
            mo1210R();
            mo1857H(2);
            super.show();
            ListView mo562k = mo562k();
            mo562k.setChoiceMode(1);
            if (Build.VERSION.SDK_INT >= 17) {
                mo562k.setTextDirection(i);
                mo562k.setTextAlignment(i2);
            }
            mo1863O(AppCompatSpinner.this.getSelectedItemPosition());
            if (!mo558a && (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) != null) {
                ViewTreeObserver$OnGlobalLayoutListenerC0166b viewTreeObserver$OnGlobalLayoutListenerC0166b = new ViewTreeObserver$OnGlobalLayoutListenerC0166b();
                viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserver$OnGlobalLayoutListenerC0166b);
                mo1859J(new C0167c(viewTreeObserver$OnGlobalLayoutListenerC0166b));
            }
        }

        @Override // androidx.appcompat.widget.C0266v, androidx.appcompat.widget.AppCompatSpinner.AbstractC0170g
        /* renamed from: o */
        public void mo1195o(ListAdapter listAdapter) {
            super.mo1195o(listAdapter);
            this.f804M = listAdapter;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f */
    /* loaded from: classes.dex */
    public static class C0168f extends View.BaseSavedState {
        public static final Parcelable.Creator<C0168f> CREATOR = new C0169a();

        /* renamed from: a */
        boolean f813a;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f$a */
        /* loaded from: classes.dex */
        class C0169a implements Parcelable.Creator<C0168f> {
            C0169a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0168f createFromParcel(Parcel parcel) {
                return new C0168f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0168f[] newArray(int i) {
                return new C0168f[i];
            }
        }

        C0168f(Parcel parcel) {
            super(parcel);
            this.f813a = parcel.readByte() != 0;
        }

        C0168f(Parcelable parcelable) {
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
    public interface AbstractC0170g {
        /* renamed from: a */
        boolean mo1183a();

        /* renamed from: b */
        void mo1184b(Drawable drawable);

        /* renamed from: c */
        int mo1185c();

        void dismiss();

        /* renamed from: e */
        void mo1187e(int i);

        /* renamed from: f */
        CharSequence mo1188f();

        /* renamed from: h */
        Drawable mo1189h();

        /* renamed from: i */
        void mo1190i(CharSequence charSequence);

        /* renamed from: j */
        void mo1191j(int i);

        /* renamed from: l */
        void mo1192l(int i);

        /* renamed from: m */
        void mo1193m(int i, int i2);

        /* renamed from: n */
        int mo1194n();

        /* renamed from: o */
        void mo1195o(ListAdapter listAdapter);
    }

    public AppCompatSpinner(Context context) {
        this(context, null);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0845a.f4220L);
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
        C0879d c0879d;
        ?? r11;
        TypedArray typedArray;
        TypedArray typedArray2;
        CharSequence[] mo1716q;
        SpinnerAdapter spinnerAdapter;
        this.f793i = new Rect();
        C0211b0.m1097a(this, getContext());
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, C0854j.f4420C2, i, 0);
        this.f786b = new C0225e(this);
        try {
            if (theme != null) {
                c0879d = new C0879d(context, theme);
            } else {
                int mo1713n = m1193v.mo1713n(C0854j.f4445H2, 0);
                if (mo1713n == 0) {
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
                        DialogInterface$OnClickListenerC0162c dialogInterface$OnClickListenerC0162c = new DialogInterface$OnClickListenerC0162c();
                        this.f791g = dialogInterface$OnClickListenerC0162c;
                        dialogInterface$OnClickListenerC0162c.mo1190i(m1193v.mo1714o(C0854j.f4435F2));
                    } else if (i2 == 1) {
                        C0164e c0164e = new C0164e(this.f787c, attributeSet, i);
                        C0231g0 m1193v2 = C0231g0.m1193v(this.f787c, attributeSet, C0854j.f4420C2, i, 0);
                        this.f792h = m1193v2.mo1712m(C0854j.f4440G2, -2);
                        c0164e.mo1865b(m1193v2.mo1706g(C0854j.f4430E2));
                        c0164e.mo1190i(m1193v.mo1714o(C0854j.f4435F2));
                        m1193v2.mo1719w();
                        this.f791g = c0164e;
                        this.f788d = new C0160a(this, c0164e);
                    }
                    mo1716q = m1193v.mo1716q(C0854j.f4425D2);
                    if (mo1716q != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, 17367048, mo1716q);
                        arrayAdapter.setDropDownViewResource(C0851g.f4387v);
                        setAdapter(arrayAdapter);
                    }
                    m1193v.mo1719w();
                    this.f790f = true;
                    spinnerAdapter = this.f789e;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f789e = null;
                    }
                    this.f786b.mo1675e(attributeSet, i);
                    return;
                }
                c0879d = new C0879d(context, mo1713n);
            }
            if (i2 == -1) {
            }
            if (i2 != 0) {
            }
            mo1716q = m1193v.mo1716q(C0854j.f4425D2);
            if (mo1716q != null) {
            }
            m1193v.mo1719w();
            this.f790f = true;
            spinnerAdapter = this.f789e;
            if (spinnerAdapter != null) {
            }
            this.f786b.mo1675e(attributeSet, i);
            return;
        } catch (Throwable th2) {
            th = th2;
            typedArray = r11;
        }
        this.f787c = c0879d;
        r11 = -1;
        typedArray = null;
    }

    /* renamed from: a */
    int mo1156a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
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
    void mo1157b() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f791g.mo1193m(getTextDirection(), getTextAlignment());
        } else {
            this.f791g.mo1193m(-1, -1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0225e c0225e = this.f786b;
        if (c0225e != null) {
            c0225e.mo1672b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        AbstractC0170g abstractC0170g = this.f791g;
        if (abstractC0170g != null) {
            return abstractC0170g.mo1185c();
        }
        if (Build.VERSION.SDK_INT < 16) {
            return 0;
        }
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        AbstractC0170g abstractC0170g = this.f791g;
        if (abstractC0170g != null) {
            return abstractC0170g.mo1194n();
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

    final AbstractC0170g getInternalPopup() {
        return this.f791g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        AbstractC0170g abstractC0170g = this.f791g;
        if (abstractC0170g != null) {
            return abstractC0170g.mo1189h();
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
        AbstractC0170g abstractC0170g = this.f791g;
        return abstractC0170g != null ? abstractC0170g.mo1188f() : super.getPrompt();
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public ColorStateList getSupportBackgroundTintList() {
        C0225e c0225e = this.f786b;
        if (c0225e != null) {
            return c0225e.mo1673c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0225e c0225e = this.f786b;
        if (c0225e != null) {
            return c0225e.mo1674d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC0170g abstractC0170g = this.f791g;
        if (abstractC0170g == null || !abstractC0170g.mo1183a()) {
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
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), mo1156a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C0168f c0168f = (C0168f) parcelable;
        super.onRestoreInstanceState(c0168f.getSuperState());
        if (!c0168f.f813a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC0161b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        C0168f c0168f = new C0168f(super.onSaveInstanceState());
        AbstractC0170g abstractC0170g = this.f791g;
        c0168f.f813a = abstractC0170g != null && abstractC0170g.mo1183a();
        return c0168f;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractView$OnTouchListenerC0263u abstractView$OnTouchListenerC0263u = this.f788d;
        if (abstractView$OnTouchListenerC0263u == null || !abstractView$OnTouchListenerC0263u.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        AbstractC0170g abstractC0170g = this.f791g;
        if (abstractC0170g != null) {
            if (abstractC0170g.mo1183a()) {
                return true;
            }
            mo1157b();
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
        this.f791g.mo1195o(new C0163d(spinnerAdapter, context.getTheme()));
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0225e c0225e = this.f786b;
        if (c0225e != null) {
            c0225e.mo1676f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0225e c0225e = this.f786b;
        if (c0225e != null) {
            c0225e.mo1677g(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        AbstractC0170g abstractC0170g = this.f791g;
        if (abstractC0170g != null) {
            abstractC0170g.mo1192l(i);
            this.f791g.mo1187e(i);
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            super.setDropDownHorizontalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        AbstractC0170g abstractC0170g = this.f791g;
        if (abstractC0170g != null) {
            abstractC0170g.mo1191j(i);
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
        AbstractC0170g abstractC0170g = this.f791g;
        if (abstractC0170g != null) {
            abstractC0170g.mo1184b(drawable);
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(C0855a.m4860d(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        AbstractC0170g abstractC0170g = this.f791g;
        if (abstractC0170g != null) {
            abstractC0170g.mo1190i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0225e c0225e = this.f786b;
        if (c0225e != null) {
            c0225e.mo1679i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0225e c0225e = this.f786b;
        if (c0225e != null) {
            c0225e.mo1680j(mode);
        }
    }
}
