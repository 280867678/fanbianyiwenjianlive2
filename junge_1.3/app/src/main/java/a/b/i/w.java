package a.b.i;

import a.b.c.i;
import a.h.j.l;
import a.h.j.m;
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
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class w extends Spinner implements l {
    public static final int[] j = {16843505};

    /* renamed from: c  reason: collision with root package name */
    public final Context f469c;

    /* renamed from: d  reason: collision with root package name */
    public h0 f470d;

    /* renamed from: e  reason: collision with root package name */
    public SpinnerAdapter f471e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f472f;

    /* renamed from: g  reason: collision with root package name */
    public f f473g;
    public int h;
    public final Rect i = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public final a.b.i.e f468b = new a.b.i.e(this);

    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!w.this.getInternalPopup().b()) {
                w.this.b();
            }
            ViewTreeObserver viewTreeObserver = w.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements f, DialogInterface.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public i f475b;

        /* renamed from: c  reason: collision with root package name */
        public ListAdapter f476c;

        /* renamed from: d  reason: collision with root package name */
        public CharSequence f477d;

        public b() {
        }

        @Override // a.b.i.w.f
        public void a(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // a.b.i.w.f
        public boolean b() {
            i iVar = this.f475b;
            if (iVar != null) {
                return iVar.isShowing();
            }
            return false;
        }

        @Override // a.b.i.w.f
        public int c() {
            return 0;
        }

        @Override // a.b.i.w.f
        public void d(int i, int i2) {
            if (this.f476c != null) {
                i.a aVar = new i.a(w.this.getPopupContext());
                CharSequence charSequence = this.f477d;
                if (charSequence != null) {
                    aVar.f40a.f1574d = charSequence;
                }
                ListAdapter listAdapter = this.f476c;
                int selectedItemPosition = w.this.getSelectedItemPosition();
                AlertController.b bVar = aVar.f40a;
                bVar.m = listAdapter;
                bVar.n = this;
                bVar.p = selectedItemPosition;
                bVar.o = true;
                i a2 = aVar.a();
                this.f475b = a2;
                ListView listView = a2.f39d.f1567g;
                listView.setTextDirection(i);
                listView.setTextAlignment(i2);
                this.f475b.show();
            }
        }

        @Override // a.b.i.w.f
        public void dismiss() {
            i iVar = this.f475b;
            if (iVar != null) {
                iVar.dismiss();
                this.f475b = null;
            }
        }

        @Override // a.b.i.w.f
        public int g() {
            return 0;
        }

        @Override // a.b.i.w.f
        public Drawable i() {
            return null;
        }

        @Override // a.b.i.w.f
        public CharSequence j() {
            return this.f477d;
        }

        @Override // a.b.i.w.f
        public void l(CharSequence charSequence) {
            this.f477d = charSequence;
        }

        @Override // a.b.i.w.f
        public void m(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // a.b.i.w.f
        public void n(int i) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // a.b.i.w.f
        public void o(ListAdapter listAdapter) {
            this.f476c = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            w.this.setSelection(i);
            if (w.this.getOnItemClickListener() != null) {
                w.this.performItemClick(null, i, this.f476c.getItemId(i));
            }
            i iVar = this.f475b;
            if (iVar != null) {
                iVar.dismiss();
                this.f475b = null;
            }
        }

        @Override // a.b.i.w.f
        public void p(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }
    }

    /* loaded from: classes.dex */
    public static class c implements ListAdapter, SpinnerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public SpinnerAdapter f479b;

        /* renamed from: c  reason: collision with root package name */
        public ListAdapter f480c;

        public c(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f479b = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f480c = (ListAdapter) spinnerAdapter;
            }
            if (theme == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                }
            } else if (spinnerAdapter instanceof t0) {
                t0 t0Var = (t0) spinnerAdapter;
                if (t0Var.getDropDownViewTheme() == null) {
                    t0Var.setDropDownViewTheme(theme);
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f480c;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f479b;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f479b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f479b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f479b;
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
            SpinnerAdapter spinnerAdapter = this.f479b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f479b;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f480c;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f479b;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f479b;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* loaded from: classes.dex */
    public class d extends k0 implements f {
        public CharSequence E;
        public ListAdapter F;
        public final Rect G = new Rect();
        public int H;

        /* loaded from: classes.dex */
        public class a implements AdapterView.OnItemClickListener {
            public a(w wVar) {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                w.this.setSelection(i);
                if (w.this.getOnItemClickListener() != null) {
                    d dVar = d.this;
                    w.this.performItemClick(view, i, dVar.F.getItemId(i));
                }
                d.this.dismiss();
            }
        }

        /* loaded from: classes.dex */
        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                d dVar = d.this;
                w wVar = w.this;
                dVar.getClass();
                if (!(m.l(wVar) && wVar.getGlobalVisibleRect(dVar.G))) {
                    d.this.dismiss();
                    return;
                }
                d.this.t();
                d.this.f();
            }
        }

        /* loaded from: classes.dex */
        public class c implements PopupWindow.OnDismissListener {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f483b;

            public c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f483b = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = w.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f483b);
                }
            }
        }

        public d(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i, 0);
            this.q = w.this;
            s(true);
            this.o = 0;
            this.r = new a(w.this);
        }

        @Override // a.b.i.w.f
        public void d(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean b2 = b();
            t();
            this.A.setInputMethodMode(2);
            f();
            f0 f0Var = this.f395d;
            f0Var.setChoiceMode(1);
            f0Var.setTextDirection(i);
            f0Var.setTextAlignment(i2);
            int selectedItemPosition = w.this.getSelectedItemPosition();
            f0 f0Var2 = this.f395d;
            if (b() && f0Var2 != null) {
                f0Var2.setListSelectionHidden(false);
                f0Var2.setSelection(selectedItemPosition);
                if (f0Var2.getChoiceMode() != 0) {
                    f0Var2.setItemChecked(selectedItemPosition, true);
                }
            }
            if (!b2 && (viewTreeObserver = w.this.getViewTreeObserver()) != null) {
                b bVar = new b();
                viewTreeObserver.addOnGlobalLayoutListener(bVar);
                this.A.setOnDismissListener(new c(bVar));
            }
        }

        @Override // a.b.i.w.f
        public CharSequence j() {
            return this.E;
        }

        @Override // a.b.i.w.f
        public void l(CharSequence charSequence) {
            this.E = charSequence;
        }

        @Override // a.b.i.k0, a.b.i.w.f
        public void o(ListAdapter listAdapter) {
            super.o(listAdapter);
            this.F = listAdapter;
        }

        @Override // a.b.i.w.f
        public void p(int i) {
            this.H = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void t() {
            /*
                r8 = this;
                android.graphics.drawable.Drawable r0 = r8.i()
                r1 = 0
                if (r0 == 0) goto L_0x0026
                a.b.i.w r1 = a.b.i.w.this
                android.graphics.Rect r1 = r1.i
                r0.getPadding(r1)
                a.b.i.w r0 = a.b.i.w.this
                boolean r0 = a.b.i.d1.b(r0)
                if (r0 == 0) goto L_0x001d
                a.b.i.w r0 = a.b.i.w.this
                android.graphics.Rect r0 = r0.i
                int r0 = r0.right
                goto L_0x0024
            L_0x001d:
                a.b.i.w r0 = a.b.i.w.this
                android.graphics.Rect r0 = r0.i
                int r0 = r0.left
                int r0 = -r0
            L_0x0024:
                r1 = r0
                goto L_0x002e
            L_0x0026:
                a.b.i.w r0 = a.b.i.w.this
                android.graphics.Rect r0 = r0.i
                r0.right = r1
                r0.left = r1
            L_0x002e:
                a.b.i.w r0 = a.b.i.w.this
                int r0 = r0.getPaddingLeft()
                a.b.i.w r2 = a.b.i.w.this
                int r2 = r2.getPaddingRight()
                a.b.i.w r3 = a.b.i.w.this
                int r3 = r3.getWidth()
                a.b.i.w r4 = a.b.i.w.this
                int r5 = r4.h
                r6 = -2
                if (r5 != r6) goto L_0x0078
                android.widget.ListAdapter r5 = r8.F
                android.widget.SpinnerAdapter r5 = (android.widget.SpinnerAdapter) r5
                android.graphics.drawable.Drawable r6 = r8.i()
                int r4 = r4.a(r5, r6)
                a.b.i.w r5 = a.b.i.w.this
                android.content.Context r5 = r5.getContext()
                android.content.res.Resources r5 = r5.getResources()
                android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
                int r5 = r5.widthPixels
                a.b.i.w r6 = a.b.i.w.this
                android.graphics.Rect r6 = r6.i
                int r7 = r6.left
                int r5 = r5 - r7
                int r6 = r6.right
                int r5 = r5 - r6
                if (r4 <= r5) goto L_0x0070
                r4 = r5
            L_0x0070:
                int r5 = r3 - r0
                int r5 = r5 - r2
                int r4 = java.lang.Math.max(r4, r5)
                goto L_0x007e
            L_0x0078:
                r4 = -1
                if (r5 != r4) goto L_0x0082
                int r4 = r3 - r0
                int r4 = r4 - r2
            L_0x007e:
                r8.r(r4)
                goto L_0x0085
            L_0x0082:
                r8.r(r5)
            L_0x0085:
                a.b.i.w r4 = a.b.i.w.this
                boolean r4 = a.b.i.d1.b(r4)
                if (r4 == 0) goto L_0x0096
                int r3 = r3 - r2
                int r0 = r8.f397f
                int r3 = r3 - r0
                int r0 = r8.H
                int r3 = r3 - r0
                int r3 = r3 + r1
                goto L_0x009b
            L_0x0096:
                int r2 = r8.H
                int r0 = r0 + r2
                int r3 = r0 + r1
            L_0x009b:
                r8.f398g = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: a.b.i.w.d.t():void");
        }
    }

    /* loaded from: classes.dex */
    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public boolean f485b;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public e[] newArray(int i) {
                return new e[i];
            }
        }

        public e(Parcel parcel) {
            super(parcel);
            this.f485b = parcel.readByte() != 0;
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.f485b ? (byte) 1 : (byte) 0);
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(int i);

        boolean b();

        int c();

        void d(int i, int i2);

        void dismiss();

        int g();

        Drawable i();

        CharSequence j();

        void l(CharSequence charSequence);

        void m(Drawable drawable);

        void n(int i);

        void o(ListAdapter listAdapter);

        void p(int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        if (r5 == null) goto L_0x0054;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public w(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            int[] r0 = a.b.b.w
            r9.<init>(r10, r11, r12)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r9.i = r1
            r1 = 0
            android.content.res.TypedArray r2 = r10.obtainStyledAttributes(r11, r0, r12, r1)
            a.b.i.e r3 = new a.b.i.e
            r3.<init>(r9)
            r9.f468b = r3
            r3 = 4
            int r3 = r2.getResourceId(r3, r1)
            if (r3 == 0) goto L_0x0027
            a.b.h.c r4 = new a.b.h.c
            r4.<init>(r10, r3)
            r9.f469c = r4
            goto L_0x0029
        L_0x0027:
            r9.f469c = r10
        L_0x0029:
            r3 = 0
            r4 = -1
            int[] r5 = a.b.i.w.j     // Catch: all -> 0x0042, Exception -> 0x0045
            android.content.res.TypedArray r5 = r10.obtainStyledAttributes(r11, r5, r12, r1)     // Catch: all -> 0x0042, Exception -> 0x0045
            boolean r6 = r5.hasValue(r1)     // Catch: all -> 0x003c, Exception -> 0x0040
            if (r6 == 0) goto L_0x0051
            int r4 = r5.getInt(r1, r1)     // Catch: all -> 0x003c, Exception -> 0x0040
            goto L_0x0051
        L_0x003c:
            r10 = move-exception
            r3 = r5
            goto L_0x00c7
        L_0x0040:
            r6 = move-exception
            goto L_0x0048
        L_0x0042:
            r10 = move-exception
            goto L_0x00c7
        L_0x0045:
            r5 = move-exception
            r6 = r5
            r5 = r3
        L_0x0048:
            java.lang.String r7 = "AppCompatSpinner"
            java.lang.String r8 = "Could not read android:spinnerMode"
            android.util.Log.i(r7, r8, r6)     // Catch: all -> 0x003c
            if (r5 == 0) goto L_0x0054
        L_0x0051:
            r5.recycle()
        L_0x0054:
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x008e
            if (r4 == r6) goto L_0x005b
            goto L_0x009c
        L_0x005b:
            a.b.i.w$d r4 = new a.b.i.w$d
            android.content.Context r7 = r9.f469c
            r4.<init>(r7, r11, r12)
            android.content.Context r7 = r9.f469c
            a.b.i.x0 r0 = a.b.i.x0.q(r7, r11, r0, r12, r1)
            r7 = 3
            r8 = -2
            int r7 = r0.k(r7, r8)
            r9.h = r7
            android.graphics.drawable.Drawable r7 = r0.g(r6)
            android.widget.PopupWindow r8 = r4.A
            r8.setBackgroundDrawable(r7)
            java.lang.String r5 = r2.getString(r5)
            r4.E = r5
            android.content.res.TypedArray r0 = r0.f490b
            r0.recycle()
            r9.f473g = r4
            a.b.i.v r0 = new a.b.i.v
            r0.<init>(r9, r9, r4)
            r9.f470d = r0
            goto L_0x009c
        L_0x008e:
            a.b.i.w$b r0 = new a.b.i.w$b
            r0.<init>()
            r9.f473g = r0
            java.lang.String r4 = r2.getString(r5)
            r0.l(r4)
        L_0x009c:
            java.lang.CharSequence[] r0 = r2.getTextArray(r1)
            if (r0 == 0) goto L_0x00b3
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            r4 = 17367048(0x1090008, float:2.5162948E-38)
            r1.<init>(r10, r4, r0)
            r10 = 2131492978(0x7f0c0072, float:1.8609423E38)
            r1.setDropDownViewResource(r10)
            r9.setAdapter(r1)
        L_0x00b3:
            r2.recycle()
            r9.f472f = r6
            android.widget.SpinnerAdapter r10 = r9.f471e
            if (r10 == 0) goto L_0x00c1
            r9.setAdapter(r10)
            r9.f471e = r3
        L_0x00c1:
            a.b.i.e r10 = r9.f468b
            r10.d(r11, r12)
            return
        L_0x00c7:
            if (r3 == 0) goto L_0x00cc
            r3.recycle()
        L_0x00cc:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.i.w.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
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
        drawable.getPadding(this.i);
        Rect rect = this.i;
        return i2 + rect.left + rect.right;
    }

    public void b() {
        this.f473g.d(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a.b.i.e eVar = this.f468b;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        f fVar = this.f473g;
        return fVar != null ? fVar.c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        f fVar = this.f473g;
        return fVar != null ? fVar.g() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f473g != null ? this.h : super.getDropDownWidth();
    }

    public final f getInternalPopup() {
        return this.f473g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        f fVar = this.f473g;
        return fVar != null ? fVar.i() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f469c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        f fVar = this.f473g;
        return fVar != null ? fVar.j() : super.getPrompt();
    }

    @Override // a.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        a.b.i.e eVar = this.f468b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // a.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        a.b.i.e eVar = this.f468b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f fVar = this.f473g;
        if (fVar != null && fVar.b()) {
            this.f473g.dismiss();
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f473g != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        if (eVar.f485b && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new a());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        f fVar = this.f473g;
        eVar.f485b = fVar != null && fVar.b();
        return eVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        h0 h0Var = this.f470d;
        if (h0Var == null || !h0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        f fVar = this.f473g;
        if (fVar == null) {
            return super.performClick();
        }
        if (fVar.b()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f472f) {
            this.f471e = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f473g != null) {
            Context context = this.f469c;
            if (context == null) {
                context = getContext();
            }
            this.f473g.o(new c(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        a.b.i.e eVar = this.f468b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        a.b.i.e eVar = this.f468b;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        f fVar = this.f473g;
        if (fVar != null) {
            fVar.p(i);
            this.f473g.a(i);
            return;
        }
        super.setDropDownHorizontalOffset(i);
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        f fVar = this.f473g;
        if (fVar != null) {
            fVar.n(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f473g != null) {
            this.h = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        f fVar = this.f473g;
        if (fVar != null) {
            fVar.m(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(a.b.d.a.a.b(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        f fVar = this.f473g;
        if (fVar != null) {
            fVar.l(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        a.b.i.e eVar = this.f468b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        a.b.i.e eVar = this.f468b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }
}
