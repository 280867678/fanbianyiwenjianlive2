package androidx.appcompat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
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
import com.qq.ssw6.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p302j.AlertDialog;
import tencent.p333k.AppCompatResources;
import tencent.p458o0.ViewCompat;
import tencent.p488p.AppCompatBackgroundHelper;
import tencent.p488p.C4242o0;
import tencent.p488p.C4251y;
import tencent.p488p.DropDownListView;
import tencent.p488p.ForwardingListener;

/* loaded from: classes.dex */
public class AppCompatSpinner extends Spinner {

    /* renamed from: i */
    public static final int[] f271i = {16843505};

    /* renamed from: a */
    public final AppCompatBackgroundHelper f272a;

    /* renamed from: b */
    public final Context f273b;

    /* renamed from: c */
    public ForwardingListener f274c;

    /* renamed from: d */
    public SpinnerAdapter f275d;

    /* renamed from: e */
    public final boolean f276e;

    /* renamed from: f */
    public AbstractC0053f f277f;

    /* renamed from: g */
    public int f278g;

    /* renamed from: h */
    public final Rect f279h;

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC0044a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserver$OnGlobalLayoutListenerC0044a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().isShowing()) {
                AppCompatSpinner.this.m12517b();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$b */
    /* loaded from: classes.dex */
    public class DialogInterface$OnClickListenerC0045b implements AbstractC0053f, DialogInterface.OnClickListener {

        /* renamed from: a */
        public AlertDialog f280a;

        /* renamed from: b */
        public ListAdapter f281b;

        /* renamed from: c */
        public CharSequence f282c;

        public DialogInterface$OnClickListenerC0045b() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: a */
        public int mo12515a() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: d */
        public Drawable mo12514d() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        public void dismiss() {
            AlertDialog cVar = this.f280a;
            if (cVar != null) {
                cVar.dismiss();
                this.f280a = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: f */
        public void mo12513f(CharSequence charSequence) {
            this.f282c = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: g */
        public void mo12512g(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: h */
        public void mo12511h(int i) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: i */
        public void mo12510i(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        public boolean isShowing() {
            AlertDialog cVar = this.f280a;
            if (cVar != null) {
                return cVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: j */
        public void mo12509j(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: k */
        public void mo12508k(int i, int i2) {
            if (this.f281b != null) {
                AlertDialog.C2499a aVar = new AlertDialog.C2499a(AppCompatSpinner.this.getPopupContext());
                CharSequence charSequence = this.f282c;
                if (charSequence != null) {
                    aVar.setTitle(charSequence);
                }
                ListAdapter listAdapter = this.f281b;
                int selectedItemPosition = AppCompatSpinner.this.getSelectedItemPosition();
                AlertController.C0021b bVar = aVar.f11005a;
                bVar.f115k = listAdapter;
                bVar.f116l = this;
                bVar.f119o = selectedItemPosition;
                bVar.f118n = true;
                AlertDialog create = aVar.create();
                this.f280a = create;
                ListView listView = create.f11004c.f83g;
                listView.setTextDirection(i);
                listView.setTextAlignment(i2);
                this.f280a.show();
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: l */
        public int mo12507l() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: m */
        public CharSequence mo12506m() {
            return this.f282c;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: n */
        public void mo5065n(ListAdapter listAdapter) {
            this.f281b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AppCompatSpinner.this.setSelection(i);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i, this.f281b.getItemId(i));
            }
            AlertDialog cVar = this.f280a;
            if (cVar != null) {
                cVar.dismiss();
                this.f280a = null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$c */
    /* loaded from: classes.dex */
    public static class C0046c implements ListAdapter, SpinnerAdapter {

        /* renamed from: a */
        public SpinnerAdapter f283a;

        /* renamed from: b */
        public ListAdapter f284b;

        public C0046c(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f283a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f284b = (ListAdapter) spinnerAdapter;
            }
            if (theme == null) {
                return;
            }
            if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                }
            } else if (spinnerAdapter instanceof tencent.p488p.ThemedSpinnerAdapter) {
                tencent.p488p.ThemedSpinnerAdapter g0Var = (tencent.p488p.ThemedSpinnerAdapter) spinnerAdapter;
                if (g0Var.getDropDownViewTheme() == null) {
                    g0Var.setDropDownViewTheme(theme);
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f284b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f283a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f283a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.f283a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.f283a;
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
            SpinnerAdapter spinnerAdapter = this.f283a;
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
            SpinnerAdapter spinnerAdapter = this.f283a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.f284b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f283a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f283a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d */
    /* loaded from: classes.dex */
    public class C0047d extends C4251y implements AbstractC0053f {

        /* renamed from: C */
        public CharSequence f285C;

        /* renamed from: D */
        public ListAdapter f286D;

        /* renamed from: O */
        public final Rect f287O = new Rect();

        /* renamed from: P */
        public int f288P;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d$a */
        /* loaded from: classes.dex */
        public class C0048a implements AdapterView.OnItemClickListener {
            public C0048a(AppCompatSpinner appCompatSpinner) {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                AppCompatSpinner.this.setSelection(i);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    C0047d dVar = C0047d.this;
                    AppCompatSpinner.this.performItemClick(view, i, dVar.f286D.getItemId(i));
                }
                C0047d.this.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d$b */
        /* loaded from: classes.dex */
        public class ViewTreeObserver$OnGlobalLayoutListenerC0049b implements ViewTreeObserver.OnGlobalLayoutListener {
            public ViewTreeObserver$OnGlobalLayoutListenerC0049b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                C0047d dVar = C0047d.this;
                AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
                Objects.requireNonNull(dVar);
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (!(appCompatSpinner.isAttachedToWindow() && appCompatSpinner.getGlobalVisibleRect(dVar.f287O))) {
                    C0047d.this.dismiss();
                    return;
                }
                C0047d.this.m12516r();
                C0047d.this.show();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d$c */
        /* loaded from: classes.dex */
        public class C0050c implements PopupWindow.OnDismissListener {

            /* renamed from: a */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f289a;

            public C0050c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f289a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f289a);
                }
            }
        }

        public C0047d(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i, 0);
            this.f16840p = AppCompatSpinner.this;
            m5062q(true);
            this.f16838n = 0;
            this.f16841q = new C0048a(AppCompatSpinner.this);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: f */
        public void mo12513f(CharSequence charSequence) {
            this.f285C = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: i */
        public void mo12510i(int i) {
            this.f288P = i;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: k */
        public void mo12508k(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean isShowing = isShowing();
            m12516r();
            this.f16850z.setInputMethodMode(2);
            show();
            DropDownListView uVar = this.f16827c;
            uVar.setChoiceMode(1);
            uVar.setTextDirection(i);
            uVar.setTextAlignment(i2);
            int selectedItemPosition = AppCompatSpinner.this.getSelectedItemPosition();
            DropDownListView uVar2 = this.f16827c;
            if (isShowing() && uVar2 != null) {
                uVar2.setListSelectionHidden(false);
                uVar2.setSelection(selectedItemPosition);
                if (uVar2.getChoiceMode() != 0) {
                    uVar2.setItemChecked(selectedItemPosition, true);
                }
            }
            if (!isShowing && (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) != null) {
                ViewTreeObserver$OnGlobalLayoutListenerC0049b bVar = new ViewTreeObserver$OnGlobalLayoutListenerC0049b();
                viewTreeObserver.addOnGlobalLayoutListener(bVar);
                this.f16850z.setOnDismissListener(new C0050c(bVar));
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: m */
        public CharSequence mo12506m() {
            return this.f285C;
        }

        @Override // tencent.p488p.C4251y, androidx.appcompat.widget.AppCompatSpinner.AbstractC0053f
        /* renamed from: n */
        public void mo5065n(ListAdapter listAdapter) {
            super.mo5065n(listAdapter);
            this.f286D = listAdapter;
        }

        /* renamed from: r */
        public void m12516r() {
            int i;
            Drawable d = m5071d();
            int i2 = 0;
            if (d != null) {
                d.getPadding(AppCompatSpinner.this.f279h);
                i2 = C4242o0.m5130b(AppCompatSpinner.this) ? AppCompatSpinner.this.f279h.right : -AppCompatSpinner.this.f279h.left;
            } else {
                Rect rect = AppCompatSpinner.this.f279h;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i3 = appCompatSpinner.f278g;
            if (i3 == -2) {
                int a = appCompatSpinner.m12518a((SpinnerAdapter) this.f286D, m5071d());
                int i4 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.f279h;
                int i5 = (i4 - rect2.left) - rect2.right;
                if (a > i5) {
                    a = i5;
                }
                m5063p(Math.max(a, (width - paddingLeft) - paddingRight));
            } else if (i3 == -1) {
                m5063p((width - paddingLeft) - paddingRight);
            } else {
                m5063p(i3);
            }
            if (C4242o0.m5130b(AppCompatSpinner.this)) {
                i = (((width - paddingRight) - this.f16829e) - this.f288P) + i2;
            } else {
                i = paddingLeft + this.f288P + i2;
            }
            this.f16830f = i;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e */
    /* loaded from: classes.dex */
    public static class C0051e extends View.BaseSavedState {
        public static final Parcelable.Creator<C0051e> CREATOR = new C0052a();

        /* renamed from: a */
        public boolean f290a;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e$a */
        /* loaded from: classes.dex */
        public class C0052a implements Parcelable.Creator<C0051e> {
            @Override // android.os.Parcelable.Creator
            public C0051e createFromParcel(Parcel parcel) {
                return new C0051e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0051e[] newArray(int i) {
                return new C0051e[i];
            }
        }

        public C0051e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.f290a ? (byte) 1 : (byte) 0);
        }

        public C0051e(Parcel parcel) {
            super(parcel);
            this.f290a = parcel.readByte() != 0;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f */
    /* loaded from: classes.dex */
    public interface AbstractC0053f {
        /* renamed from: a */
        int mo12515a();

        /* renamed from: d */
        Drawable mo12514d();

        void dismiss();

        /* renamed from: f */
        void mo12513f(CharSequence charSequence);

        /* renamed from: g */
        void mo12512g(Drawable drawable);

        /* renamed from: h */
        void mo12511h(int i);

        /* renamed from: i */
        void mo12510i(int i);

        boolean isShowing();

        /* renamed from: j */
        void mo12509j(int i);

        /* renamed from: k */
        void mo12508k(int i, int i2);

        /* renamed from: l */
        int mo12507l();

        /* renamed from: m */
        CharSequence mo12506m();

        /* renamed from: n */
        void mo5065n(ListAdapter listAdapter);
    }

    public AppCompatSpinner(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public int m12518a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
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
        drawable.getPadding(this.f279h);
        Rect rect = this.f279h;
        return i2 + rect.left + rect.right;
    }

    /* renamed from: b */
    public void m12517b() {
        this.f277f.mo12508k(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper eVar = this.f272a;
        if (eVar != null) {
            eVar.m5213a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        AbstractC0053f fVar = this.f277f;
        if (fVar != null) {
            return fVar.mo12515a();
        }
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        AbstractC0053f fVar = this.f277f;
        if (fVar != null) {
            return fVar.mo12507l();
        }
        return super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f277f != null) {
            return this.f278g;
        }
        return super.getDropDownWidth();
    }

    public final AbstractC0053f getInternalPopup() {
        return this.f277f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        AbstractC0053f fVar = this.f277f;
        if (fVar != null) {
            return fVar.mo12514d();
        }
        return super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f273b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        AbstractC0053f fVar = this.f277f;
        return fVar != null ? fVar.mo12506m() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper eVar = this.f272a;
        if (eVar != null) {
            return eVar.m5212b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper eVar = this.f272a;
        if (eVar != null) {
            return eVar.m5211c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC0053f fVar = this.f277f;
        if (fVar != null && fVar.isShowing()) {
            this.f277f.dismiss();
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f277f != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m12518a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C0051e eVar = (C0051e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        if (eVar.f290a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC0044a());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        C0051e eVar = new C0051e(super.onSaveInstanceState());
        AbstractC0053f fVar = this.f277f;
        eVar.f290a = fVar != null && fVar.isShowing();
        return eVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener wVar = this.f274c;
        if (wVar == null || !wVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        AbstractC0053f fVar = this.f277f;
        if (fVar == null) {
            return super.performClick();
        }
        if (fVar.isShowing()) {
            return true;
        }
        m12517b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper eVar = this.f272a;
        if (eVar != null) {
            eVar.m5209e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper eVar = this.f272a;
        if (eVar != null) {
            eVar.m5208f(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        AbstractC0053f fVar = this.f277f;
        if (fVar != null) {
            fVar.mo12510i(i);
            this.f277f.mo12509j(i);
            return;
        }
        super.setDropDownHorizontalOffset(i);
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        AbstractC0053f fVar = this.f277f;
        if (fVar != null) {
            fVar.mo12511h(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f277f != null) {
            this.f278g = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        AbstractC0053f fVar = this.f277f;
        if (fVar != null) {
            fVar.mo12512g(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(AppCompatResources.m7561a(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        AbstractC0053f fVar = this.f277f;
        if (fVar != null) {
            fVar.mo12513f(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper eVar = this.f272a;
        if (eVar != null) {
            eVar.m5206h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper eVar = this.f272a;
        if (eVar != null) {
            eVar.m5205i(mode);
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.spinnerStyle);
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f276e) {
            this.f275d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f277f != null) {
            Context context = this.f273b;
            if (context == null) {
                context = getContext();
            }
            this.f277f.mo5065n(new C0046c(spinnerAdapter, context.getTheme()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
        if (r4 == null) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            r9.<init>(r10, r11, r12)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r9.f279h = r0
            android.content.Context r0 = r9.getContext()
            tencent.p488p.ThemeUtils.m5197a(r9, r0)
            int[] r0 = tencent.p271i.C2348b.f10461v
            r1 = 0
            android.content.res.TypedArray r0 = r10.obtainStyledAttributes(r11, r0, r12, r1)
            tencent.p.e r2 = new tencent.p.e
            r2.<init>(r9)
            r9.f272a = r2
            r2 = 4
            int r2 = r0.getResourceId(r2, r1)
            if (r2 == 0) goto L2e
            tencent.n.c r3 = new tencent.n.c
            r3.<init>(r10, r2)
            r9.f273b = r3
            goto L30
        L2e:
            r9.f273b = r10
        L30:
            r2 = 0
            r3 = -1
            int[] r4 = androidx.appcompat.widget.AppCompatSpinner.f271i     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            android.content.res.TypedArray r4 = r10.obtainStyledAttributes(r11, r4, r12, r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            boolean r5 = r4.hasValue(r1)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L47
            if (r5 == 0) goto L58
            int r3 = r4.getInt(r1, r1)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L47
            goto L58
        L43:
            r10 = move-exception
            r2 = r4
            goto Ld0
        L47:
            r5 = move-exception
            goto L4f
        L49:
            r10 = move-exception
            goto Ld0
        L4c:
            r4 = move-exception
            r5 = r4
            r4 = r2
        L4f:
            java.lang.String r6 = "AppCompatSpinner"
            java.lang.String r7 = "Could not read android:spinnerMode"
            android.util.Log.i(r6, r7, r5)     // Catch: java.lang.Throwable -> L43
            if (r4 == 0) goto L5b
        L58:
            r4.recycle()
        L5b:
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L97
            if (r3 == r5) goto L62
            goto La5
        L62:
            androidx.appcompat.widget.AppCompatSpinner$d r3 = new androidx.appcompat.widget.AppCompatSpinner$d
            android.content.Context r6 = r9.f273b
            r3.<init>(r6, r11, r12)
            android.content.Context r6 = r9.f273b
            int[] r7 = tencent.p271i.C2348b.f10461v
            tencent.p.k0 r6 = tencent.p488p.TintTypedArray.m5157r(r6, r11, r7, r12, r1)
            r7 = 3
            r8 = -2
            int r7 = r6.m5163l(r7, r8)
            r9.f278g = r7
            android.graphics.drawable.Drawable r7 = r6.m5168g(r5)
            android.widget.PopupWindow r8 = r3.f16850z
            r8.setBackgroundDrawable(r7)
            java.lang.String r4 = r0.getString(r4)
            r3.f285C = r4
            android.content.res.TypedArray r4 = r6.f16731b
            r4.recycle()
            r9.f277f = r3
            tencent.p.m r4 = new tencent.p.m
            r4.<init>(r9, r9, r3)
            r9.f274c = r4
            goto La5
        L97:
            androidx.appcompat.widget.AppCompatSpinner$b r3 = new androidx.appcompat.widget.AppCompatSpinner$b
            r3.<init>()
            r9.f277f = r3
            java.lang.String r4 = r0.getString(r4)
            r3.mo12513f(r4)
        La5:
            java.lang.CharSequence[] r1 = r0.getTextArray(r1)
            if (r1 == 0) goto Lbc
            android.widget.ArrayAdapter r3 = new android.widget.ArrayAdapter
            r4 = 17367048(0x1090008, float:2.5162948E-38)
            r3.<init>(r10, r4, r1)
            r10 = 2131558677(0x7f0d0115, float:1.8742677E38)
            r3.setDropDownViewResource(r10)
            r9.setAdapter(r3)
        Lbc:
            r0.recycle()
            r9.f276e = r5
            android.widget.SpinnerAdapter r10 = r9.f275d
            if (r10 == 0) goto Lca
            r9.setAdapter(r10)
            r9.f275d = r2
        Lca:
            tencent.p.e r10 = r9.f272a
            r10.m5210d(r11, r12)
            return
        Ld0:
            if (r2 == 0) goto Ld5
            r2.recycle()
        Ld5:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
