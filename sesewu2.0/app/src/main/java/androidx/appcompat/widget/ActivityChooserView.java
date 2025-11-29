package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.qq.ssw6.R;
import java.util.Objects;
import tencent.p271i.C2348b;
import tencent.p333k.AppCompatResources;
import tencent.p457o.ShowableListMenu;
import tencent.p458o0.ActionProvider;
import tencent.p458o0.ViewCompat;
import tencent.p488p.ActivityChooserModel;
import tencent.p488p.C4251y;
import tencent.p488p.ForwardingListener;

/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: a */
    public final C0042f f224a;

    /* renamed from: b */
    public final View$OnClickListenerC0043g f225b;

    /* renamed from: c */
    public final View f226c;

    /* renamed from: d */
    public final Drawable f227d;

    /* renamed from: e */
    public final FrameLayout f228e;

    /* renamed from: f */
    public final ImageView f229f;

    /* renamed from: g */
    public final FrameLayout f230g;

    /* renamed from: h */
    public final ImageView f231h;

    /* renamed from: i */
    public final int f232i;

    /* renamed from: j */
    public ActionProvider f233j;

    /* renamed from: k */
    public final DataSetObserver f234k;

    /* renamed from: l */
    public final ViewTreeObserver.OnGlobalLayoutListener f235l;

    /* renamed from: m */
    public C4251y f236m;

    /* renamed from: n */
    public PopupWindow.OnDismissListener f237n;

    /* renamed from: o */
    public int f238o;

    /* renamed from: p */
    public boolean f239p;

    /* renamed from: q */
    public int f240q;

    /* loaded from: classes.dex */
    public static class InnerLayout extends LinearLayout {

        /* renamed from: a */
        public static final int[] f241a = {16842964};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            Drawable drawable;
            int resourceId;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f241a);
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
                drawable = obtainStyledAttributes.getDrawable(0);
            } else {
                drawable = AppCompatResources.m7561a(context, resourceId);
            }
            setBackgroundDrawable(drawable);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$a */
    /* loaded from: classes.dex */
    public class C0037a extends DataSetObserver {
        public C0037a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.f224a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.f224a.notifyDataSetInvalidated();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$b */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC0038b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserver$OnGlobalLayoutListenerC0038b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ActivityChooserView.this.m12522b()) {
                return;
            }
            if (!ActivityChooserView.this.isShown()) {
                ActivityChooserView.this.getListPopupWindow().dismiss();
                return;
            }
            ActivityChooserView.this.getListPopupWindow().show();
            ActionProvider bVar = ActivityChooserView.this.f233j;
            if (bVar != null) {
                bVar.m6593i(true);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$c */
    /* loaded from: classes.dex */
    public class C0039c extends View.AccessibilityDelegate {
        public C0039c(ActivityChooserView activityChooserView) {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCanOpenPopup(true);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$d */
    /* loaded from: classes.dex */
    public class C0040d extends ForwardingListener {
        public C0040d(View view) {
            super(view);
        }

        @Override // tencent.p488p.ForwardingListener
        /* renamed from: b */
        public ShowableListMenu mo5075b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // tencent.p488p.ForwardingListener
        /* renamed from: c */
        public boolean mo5074c() {
            ActivityChooserView.this.m12521c();
            return true;
        }

        @Override // tencent.p488p.ForwardingListener
        /* renamed from: d */
        public boolean mo5073d() {
            ActivityChooserView.this.m12523a();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$e */
    /* loaded from: classes.dex */
    public class C0041e extends DataSetObserver {
        public C0041e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            Objects.requireNonNull(ActivityChooserView.this.f224a);
            throw null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$f */
    /* loaded from: classes.dex */
    public class C0042f extends BaseAdapter {

        /* renamed from: a */
        public int f242a = 4;

        /* renamed from: b */
        public boolean f243b;

        /* renamed from: c */
        public boolean f244c;

        public C0042f() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            throw null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            if (this.f244c) {
                throw null;
            } else if (!this.f243b) {
                throw null;
            } else {
                throw null;
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            if (!this.f244c) {
                return 0;
            }
            throw null;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (!this.f244c) {
                if (view == null || view.getId() != R.id.list_item) {
                    view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(R.layout.abc_activity_chooser_view_list_item, viewGroup, false);
                }
                ActivityChooserView.this.getContext().getPackageManager();
                ImageView imageView = (ImageView) view.findViewById(R.id.icon);
                getItem(i);
                throw null;
            }
            throw null;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$g */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0043g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        public View$OnClickListenerC0043g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f230g) {
                activityChooserView.m12523a();
                Objects.requireNonNull(ActivityChooserView.this.f224a);
                throw null;
            } else if (view == activityChooserView.f228e) {
                activityChooserView.m12520d(activityChooserView.f238o);
                throw null;
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f237n;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
            ActionProvider bVar = ActivityChooserView.this.f233j;
            if (bVar != null) {
                bVar.m6593i(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (!((C0042f) adapterView.getAdapter()).f244c) {
                ActivityChooserView.this.m12523a();
                ActivityChooserView activityChooserView = ActivityChooserView.this;
                Objects.requireNonNull(activityChooserView);
                boolean z = activityChooserView.f224a.f243b;
                throw null;
            }
            throw null;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f230g) {
                Objects.requireNonNull(activityChooserView.f224a);
                throw null;
            }
            throw new IllegalArgumentException();
        }
    }

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public boolean m12523a() {
        if (!m12522b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f235l);
        return true;
    }

    /* renamed from: b */
    public boolean m12522b() {
        return getListPopupWindow().isShowing();
    }

    /* renamed from: c */
    public boolean m12521c() {
        if (m12522b() || !this.f239p) {
            return false;
        }
        m12520d(this.f238o);
        throw null;
    }

    /* renamed from: d */
    public void m12520d(int i) {
        Objects.requireNonNull(this.f224a);
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    public ActivityChooserModel getDataModel() {
        Objects.requireNonNull(this.f224a);
        return null;
    }

    public C4251y getListPopupWindow() {
        if (this.f236m == null) {
            C4251y yVar = new C4251y(getContext(), null, R.attr.listPopupWindowStyle, 0);
            this.f236m = yVar;
            yVar.mo5065n(this.f224a);
            C4251y yVar2 = this.f236m;
            yVar2.f16840p = this;
            yVar2.m5062q(true);
            C4251y yVar3 = this.f236m;
            View$OnClickListenerC0043g gVar = this.f225b;
            yVar3.f16841q = gVar;
            yVar3.f16850z.setOnDismissListener(gVar);
        }
        return this.f236m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Objects.requireNonNull(this.f224a);
        this.f239p = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Objects.requireNonNull(this.f224a);
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f235l);
        }
        if (m12522b()) {
            m12523a();
        }
        this.f239p = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f226c.layout(0, 0, i3 - i, i4 - i2);
        if (!m12522b()) {
            m12523a();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        View view = this.f226c;
        if (this.f230g.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(ActivityChooserModel dVar) {
        C0042f fVar = this.f224a;
        Objects.requireNonNull(ActivityChooserView.this.f224a);
        if (dVar == null || !ActivityChooserView.this.isShown()) {
            fVar.notifyDataSetChanged();
            if (m12522b()) {
                m12523a();
                m12521c();
                return;
            }
            return;
        }
        DataSetObserver dataSetObserver = ActivityChooserView.this.f234k;
        throw null;
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.f240q = i;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.f229f.setContentDescription(getContext().getString(i));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f229f.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i) {
        this.f238o = i;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f237n = onDismissListener;
    }

    public void setProvider(ActionProvider bVar) {
        this.f233j = bVar;
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f234k = new C0037a();
        this.f235l = new ViewTreeObserver$OnGlobalLayoutListenerC0038b();
        this.f238o = 4;
        int[] iArr = C2348b.f10444e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        ViewCompat.m6523p(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        this.f238o = obtainStyledAttributes.getInt(1, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(R.layout.abc_activity_chooser_view, (ViewGroup) this, true);
        View$OnClickListenerC0043g gVar = new View$OnClickListenerC0043g();
        this.f225b = gVar;
        View findViewById = findViewById(R.id.activity_chooser_view_content);
        this.f226c = findViewById;
        this.f227d = findViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.default_activity_button);
        this.f230g = frameLayout;
        frameLayout.setOnClickListener(gVar);
        frameLayout.setOnLongClickListener(gVar);
        this.f231h = (ImageView) frameLayout.findViewById(R.id.image);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.expand_activities_button);
        frameLayout2.setOnClickListener(gVar);
        frameLayout2.setAccessibilityDelegate(new C0039c(this));
        frameLayout2.setOnTouchListener(new C0040d(frameLayout2));
        this.f228e = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(R.id.image);
        this.f229f = imageView;
        imageView.setImageDrawable(drawable);
        C0042f fVar = new C0042f();
        this.f224a = fVar;
        fVar.registerDataSetObserver(new C0041e());
        Resources resources = context.getResources();
        this.f232i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
    }
}
