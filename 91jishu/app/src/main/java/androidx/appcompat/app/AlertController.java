package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import p006b.p007a.C0863a;
import p006b.p007a.C0868f;
import p006b.p007a.C0872j;
import p006b.p028g.p038l.C1150w;

/* loaded from: classes.dex */
public class AlertController {

    /* renamed from: A */
    NestedScrollView f109A;

    /* renamed from: C */
    private Drawable f111C;

    /* renamed from: D */
    private ImageView f112D;

    /* renamed from: E */
    private TextView f113E;

    /* renamed from: F */
    private TextView f114F;

    /* renamed from: G */
    private View f115G;

    /* renamed from: H */
    ListAdapter f116H;

    /* renamed from: J */
    private int f118J;

    /* renamed from: K */
    private int f119K;

    /* renamed from: L */
    int f120L;

    /* renamed from: M */
    int f121M;

    /* renamed from: N */
    int f122N;

    /* renamed from: O */
    int f123O;

    /* renamed from: P */
    private boolean f124P;

    /* renamed from: R */
    Handler f126R;

    /* renamed from: a */
    private final Context f128a;

    /* renamed from: b */
    final DialogC0093f f129b;

    /* renamed from: c */
    private final Window f130c;

    /* renamed from: d */
    private final int f131d;

    /* renamed from: e */
    private CharSequence f132e;

    /* renamed from: f */
    private CharSequence f133f;

    /* renamed from: g */
    ListView f134g;

    /* renamed from: h */
    private View f135h;

    /* renamed from: i */
    private int f136i;

    /* renamed from: j */
    private int f137j;

    /* renamed from: k */
    private int f138k;

    /* renamed from: l */
    private int f139l;

    /* renamed from: m */
    private int f140m;

    /* renamed from: o */
    Button f142o;

    /* renamed from: p */
    private CharSequence f143p;

    /* renamed from: q */
    Message f144q;

    /* renamed from: r */
    private Drawable f145r;

    /* renamed from: s */
    Button f146s;

    /* renamed from: t */
    private CharSequence f147t;

    /* renamed from: u */
    Message f148u;

    /* renamed from: v */
    private Drawable f149v;

    /* renamed from: w */
    Button f150w;

    /* renamed from: x */
    private CharSequence f151x;

    /* renamed from: y */
    Message f152y;

    /* renamed from: z */
    private Drawable f153z;

    /* renamed from: n */
    private boolean f141n = false;

    /* renamed from: B */
    private int f110B = 0;

    /* renamed from: I */
    int f117I = -1;

    /* renamed from: Q */
    private int f125Q = 0;

    /* renamed from: S */
    private final View.OnClickListener f127S = new View$OnClickListenerC0048a();

    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: a */
        private final int f154a;

        /* renamed from: b */
        private final int f155b;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0872j.f4582h2);
            this.f155b = obtainStyledAttributes.getDimensionPixelOffset(C0872j.f4587i2, -1);
            this.f154a = obtainStyledAttributes.getDimensionPixelOffset(C0872j.f4592j2, -1);
        }

        /* renamed from: a */
        public void m26453a(boolean z, boolean z2) {
            if (!z2 || !z) {
                setPadding(getPaddingLeft(), z ? getPaddingTop() : this.f154a, getPaddingRight(), z2 ? getPaddingBottom() : this.f155b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.app.AlertController$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0048a implements View.OnClickListener {
        View$OnClickListenerC0048a() {
            AlertController.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            Message obtain = ((view != alertController.f142o || (message2 = alertController.f144q) == null) && (view != alertController.f146s || (message2 = alertController.f148u) == null)) ? (view != alertController.f150w || (message = alertController.f152y) == null) ? null : Message.obtain(message) : Message.obtain(message2);
            if (obtain != null) {
                obtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f126R.obtainMessage(1, alertController2.f129b).sendToTarget();
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$b */
    /* loaded from: classes.dex */
    public class C0049b implements NestedScrollView.AbstractC0494b {

        /* renamed from: a */
        final /* synthetic */ View f157a;

        /* renamed from: b */
        final /* synthetic */ View f158b;

        C0049b(View view, View view2) {
            AlertController.this = r1;
            this.f157a = view;
            this.f158b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.AbstractC0494b
        /* renamed from: a */
        public void mo24490a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            AlertController.m26474f(nestedScrollView, this.f157a, this.f158b);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$c */
    /* loaded from: classes.dex */
    public class RunnableC0050c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f160a;

        /* renamed from: b */
        final /* synthetic */ View f161b;

        RunnableC0050c(View view, View view2) {
            AlertController.this = r1;
            this.f160a = view;
            this.f161b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m26474f(AlertController.this.f109A, this.f160a, this.f161b);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$d */
    /* loaded from: classes.dex */
    public class C0051d implements AbsListView.OnScrollListener {

        /* renamed from: a */
        final /* synthetic */ View f163a;

        /* renamed from: b */
        final /* synthetic */ View f164b;

        C0051d(View view, View view2) {
            AlertController.this = r1;
            this.f163a = view;
            this.f164b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            AlertController.m26474f(absListView, this.f163a, this.f164b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$e */
    /* loaded from: classes.dex */
    public class RunnableC0052e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f166a;

        /* renamed from: b */
        final /* synthetic */ View f167b;

        RunnableC0052e(View view, View view2) {
            AlertController.this = r1;
            this.f166a = view;
            this.f167b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m26474f(AlertController.this.f134g, this.f166a, this.f167b);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$f */
    /* loaded from: classes.dex */
    public static class C0053f {

        /* renamed from: A */
        public int f169A;

        /* renamed from: B */
        public int f170B;

        /* renamed from: C */
        public int f171C;

        /* renamed from: D */
        public int f172D;

        /* renamed from: F */
        public boolean[] f174F;

        /* renamed from: G */
        public boolean f175G;

        /* renamed from: H */
        public boolean f176H;

        /* renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f178J;

        /* renamed from: K */
        public Cursor f179K;

        /* renamed from: L */
        public String f180L;

        /* renamed from: M */
        public String f181M;

        /* renamed from: N */
        public AdapterView.OnItemSelectedListener f182N;

        /* renamed from: O */
        public AbstractC0058e f183O;

        /* renamed from: a */
        public final Context f185a;

        /* renamed from: b */
        public final LayoutInflater f186b;

        /* renamed from: d */
        public Drawable f188d;

        /* renamed from: f */
        public CharSequence f190f;

        /* renamed from: g */
        public View f191g;

        /* renamed from: h */
        public CharSequence f192h;

        /* renamed from: i */
        public CharSequence f193i;

        /* renamed from: j */
        public Drawable f194j;

        /* renamed from: k */
        public DialogInterface.OnClickListener f195k;

        /* renamed from: l */
        public CharSequence f196l;

        /* renamed from: m */
        public Drawable f197m;

        /* renamed from: n */
        public DialogInterface.OnClickListener f198n;

        /* renamed from: o */
        public CharSequence f199o;

        /* renamed from: p */
        public Drawable f200p;

        /* renamed from: q */
        public DialogInterface.OnClickListener f201q;

        /* renamed from: s */
        public DialogInterface.OnCancelListener f203s;

        /* renamed from: t */
        public DialogInterface.OnDismissListener f204t;

        /* renamed from: u */
        public DialogInterface.OnKeyListener f205u;

        /* renamed from: v */
        public CharSequence[] f206v;

        /* renamed from: w */
        public ListAdapter f207w;

        /* renamed from: x */
        public DialogInterface.OnClickListener f208x;

        /* renamed from: y */
        public int f209y;

        /* renamed from: z */
        public View f210z;

        /* renamed from: c */
        public int f187c = 0;

        /* renamed from: e */
        public int f189e = 0;

        /* renamed from: E */
        public boolean f173E = false;

        /* renamed from: I */
        public int f177I = -1;

        /* renamed from: P */
        public boolean f184P = true;

        /* renamed from: r */
        public boolean f202r = true;

        /* renamed from: androidx.appcompat.app.AlertController$f$a */
        /* loaded from: classes.dex */
        public class C0054a extends ArrayAdapter<CharSequence> {

            /* renamed from: a */
            final /* synthetic */ RecycleListView f211a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0054a(Context context, int i, int i2, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i, i2, charSequenceArr);
                C0053f.this = r1;
                this.f211a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i, view, viewGroup);
                boolean[] zArr = C0053f.this.f174F;
                if (zArr != null && zArr[i]) {
                    this.f211a.setItemChecked(i, true);
                }
                return view2;
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$b */
        /* loaded from: classes.dex */
        public class C0055b extends CursorAdapter {

            /* renamed from: a */
            private final int f213a;

            /* renamed from: b */
            private final int f214b;

            /* renamed from: c */
            final /* synthetic */ RecycleListView f215c;

            /* renamed from: d */
            final /* synthetic */ AlertController f216d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0055b(Context context, Cursor cursor, boolean z, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z);
                C0053f.this = r1;
                this.f215c = recycleListView;
                this.f216d = alertController;
                Cursor cursor2 = getCursor();
                this.f213a = cursor2.getColumnIndexOrThrow(r1.f180L);
                this.f214b = cursor2.getColumnIndexOrThrow(r1.f181M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(16908308)).setText(cursor.getString(this.f213a));
                RecycleListView recycleListView = this.f215c;
                int position = cursor.getPosition();
                boolean z = true;
                if (cursor.getInt(this.f214b) != 1) {
                    z = false;
                }
                recycleListView.setItemChecked(position, z);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return C0053f.this.f186b.inflate(this.f216d.f121M, viewGroup, false);
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$c */
        /* loaded from: classes.dex */
        public class C0056c implements AdapterView.OnItemClickListener {

            /* renamed from: a */
            final /* synthetic */ AlertController f218a;

            C0056c(AlertController alertController) {
                C0053f.this = r1;
                this.f218a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                C0053f.this.f208x.onClick(this.f218a.f129b, i);
                if (!C0053f.this.f176H) {
                    this.f218a.f129b.dismiss();
                }
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$d */
        /* loaded from: classes.dex */
        public class C0057d implements AdapterView.OnItemClickListener {

            /* renamed from: a */
            final /* synthetic */ RecycleListView f220a;

            /* renamed from: b */
            final /* synthetic */ AlertController f221b;

            C0057d(RecycleListView recycleListView, AlertController alertController) {
                C0053f.this = r1;
                this.f220a = recycleListView;
                this.f221b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                boolean[] zArr = C0053f.this.f174F;
                if (zArr != null) {
                    zArr[i] = this.f220a.isItemChecked(i);
                }
                C0053f.this.f178J.onClick(this.f221b.f129b, i, this.f220a.isItemChecked(i));
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$e */
        /* loaded from: classes.dex */
        public interface AbstractC0058e {
            /* renamed from: a */
            void m26450a(ListView listView);
        }

        public C0053f(Context context) {
            this.f185a = context;
            this.f186b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m26451b(AlertController alertController) {
            ListAdapter listAdapter;
            AdapterView.OnItemClickListener c0057d;
            AdapterView.OnItemSelectedListener onItemSelectedListener;
            RecycleListView recycleListView = (RecycleListView) this.f186b.inflate(alertController.f120L, (ViewGroup) null);
            if (this.f175G) {
                listAdapter = this.f179K == null ? new C0054a(this.f185a, alertController.f121M, 16908308, this.f206v, recycleListView) : new C0055b(this.f185a, this.f179K, false, recycleListView, alertController);
            } else {
                int i = this.f176H ? alertController.f122N : alertController.f123O;
                if (this.f179K != null) {
                    listAdapter = new SimpleCursorAdapter(this.f185a, i, this.f179K, new String[]{this.f180L}, new int[]{16908308});
                } else {
                    listAdapter = this.f207w;
                    if (listAdapter == null) {
                        listAdapter = new C0060h(this.f185a, i, 16908308, this.f206v);
                    }
                }
            }
            AbstractC0058e abstractC0058e = this.f183O;
            if (abstractC0058e != null) {
                abstractC0058e.m26450a(recycleListView);
            }
            alertController.f116H = listAdapter;
            alertController.f117I = this.f177I;
            if (this.f208x == null) {
                if (this.f178J != null) {
                    c0057d = new C0057d(recycleListView, alertController);
                }
                onItemSelectedListener = this.f182N;
                if (onItemSelectedListener != null) {
                    recycleListView.setOnItemSelectedListener(onItemSelectedListener);
                }
                if (!this.f176H) {
                    recycleListView.setChoiceMode(1);
                } else if (this.f175G) {
                    recycleListView.setChoiceMode(2);
                }
                alertController.f134g = recycleListView;
            }
            c0057d = new C0056c(alertController);
            recycleListView.setOnItemClickListener(c0057d);
            onItemSelectedListener = this.f182N;
            if (onItemSelectedListener != null) {
            }
            if (!this.f176H) {
            }
            alertController.f134g = recycleListView;
        }

        /* renamed from: a */
        public void m26452a(AlertController alertController) {
            View view = this.f191g;
            if (view != null) {
                alertController.m26468l(view);
            } else {
                CharSequence charSequence = this.f190f;
                if (charSequence != null) {
                    alertController.m26463q(charSequence);
                }
                Drawable drawable = this.f188d;
                if (drawable != null) {
                    alertController.m26466n(drawable);
                }
                int i = this.f187c;
                if (i != 0) {
                    alertController.m26467m(i);
                }
                int i2 = this.f189e;
                if (i2 != 0) {
                    alertController.m26467m(alertController.m26477c(i2));
                }
            }
            CharSequence charSequence2 = this.f192h;
            if (charSequence2 != null) {
                alertController.m26465o(charSequence2);
            }
            CharSequence charSequence3 = this.f193i;
            if (charSequence3 != null || this.f194j != null) {
                alertController.m26469k(-1, charSequence3, this.f195k, null, this.f194j);
            }
            CharSequence charSequence4 = this.f196l;
            if (charSequence4 != null || this.f197m != null) {
                alertController.m26469k(-2, charSequence4, this.f198n, null, this.f197m);
            }
            CharSequence charSequence5 = this.f199o;
            if (charSequence5 != null || this.f200p != null) {
                alertController.m26469k(-3, charSequence5, this.f201q, null, this.f200p);
            }
            if (this.f206v != null || this.f179K != null || this.f207w != null) {
                m26451b(alertController);
            }
            View view2 = this.f210z;
            if (view2 != null) {
                if (this.f173E) {
                    alertController.m26460t(view2, this.f169A, this.f170B, this.f171C, this.f172D);
                    return;
                } else {
                    alertController.m26461s(view2);
                    return;
                }
            }
            int i3 = this.f209y;
            if (i3 == 0) {
                return;
            }
            alertController.m26462r(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.AlertController$g */
    /* loaded from: classes.dex */
    public static final class HandlerC0059g extends Handler {

        /* renamed from: a */
        private WeakReference<DialogInterface> f223a;

        public HandlerC0059g(DialogInterface dialogInterface) {
            this.f223a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == -3 || i == -2 || i == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f223a.get(), message.what);
            } else if (i != 1) {
            } else {
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$h */
    /* loaded from: classes.dex */
    public static class C0060h extends ArrayAdapter<CharSequence> {
        public C0060h(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, DialogC0093f dialogC0093f, Window window) {
        this.f128a = context;
        this.f129b = dialogC0093f;
        this.f130c = window;
        this.f126R = new HandlerC0059g(dialogC0093f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C0872j.f4448H, C0863a.f4245o, 0);
        this.f118J = obtainStyledAttributes.getResourceId(C0872j.f4453I, 0);
        this.f119K = obtainStyledAttributes.getResourceId(C0872j.f4463K, 0);
        this.f120L = obtainStyledAttributes.getResourceId(C0872j.f4473M, 0);
        this.f121M = obtainStyledAttributes.getResourceId(C0872j.f4478N, 0);
        this.f122N = obtainStyledAttributes.getResourceId(C0872j.f4488P, 0);
        this.f123O = obtainStyledAttributes.getResourceId(C0872j.f4468L, 0);
        this.f124P = obtainStyledAttributes.getBoolean(C0872j.f4483O, true);
        this.f131d = obtainStyledAttributes.getDimensionPixelSize(C0872j.f4458J, 0);
        obtainStyledAttributes.recycle();
        dialogC0093f.m26308d(1);
    }

    /* renamed from: a */
    static boolean m26479a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m26479a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private void m26478b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* renamed from: f */
    static void m26474f(View view, View view2, View view3) {
        int i = 0;
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            if (!view.canScrollVertically(1)) {
                i = 4;
            }
            view3.setVisibility(i);
        }
    }

    /* renamed from: i */
    private ViewGroup m26471i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: j */
    private int m26470j() {
        int i = this.f119K;
        return (i != 0 && this.f125Q == 1) ? i : this.f118J;
    }

    /* renamed from: p */
    private void m26464p(ViewGroup viewGroup, View view, int i, int i2) {
        View findViewById = this.f130c.findViewById(C0868f.f4325B);
        View findViewById2 = this.f130c.findViewById(C0868f.f4324A);
        if (Build.VERSION.SDK_INT >= 23) {
            C1150w.m21578L0(view, i, i2);
            if (findViewById != null) {
                viewGroup.removeView(findViewById);
            }
            if (findViewById2 == null) {
                return;
            }
        } else {
            if (findViewById != null && (i & 1) == 0) {
                viewGroup.removeView(findViewById);
                findViewById = null;
            }
            if (findViewById2 != null && (i & 2) == 0) {
                viewGroup.removeView(findViewById2);
                findViewById2 = null;
            }
            if (findViewById == null && findViewById2 == null) {
                return;
            }
            if (this.f133f != null) {
                this.f109A.setOnScrollChangeListener(new C0049b(findViewById, findViewById2));
                this.f109A.post(new RunnableC0050c(findViewById, findViewById2));
                return;
            }
            ListView listView = this.f134g;
            if (listView != null) {
                listView.setOnScrollListener(new C0051d(findViewById, findViewById2));
                this.f134g.post(new RunnableC0052e(findViewById, findViewById2));
                return;
            }
            if (findViewById != null) {
                viewGroup.removeView(findViewById);
            }
            if (findViewById2 == null) {
                return;
            }
        }
        viewGroup.removeView(findViewById2);
    }

    /* renamed from: u */
    private void m26459u(ViewGroup viewGroup) {
        boolean z;
        Button button;
        Button button2 = (Button) viewGroup.findViewById(16908313);
        this.f142o = button2;
        button2.setOnClickListener(this.f127S);
        boolean z2 = true;
        if (!TextUtils.isEmpty(this.f143p) || this.f145r != null) {
            this.f142o.setText(this.f143p);
            Drawable drawable = this.f145r;
            if (drawable != null) {
                int i = this.f131d;
                drawable.setBounds(0, 0, i, i);
                this.f142o.setCompoundDrawables(this.f145r, null, null, null);
            }
            this.f142o.setVisibility(0);
            z = true;
        } else {
            this.f142o.setVisibility(8);
            z = false;
        }
        Button button3 = (Button) viewGroup.findViewById(16908314);
        this.f146s = button3;
        button3.setOnClickListener(this.f127S);
        if (!TextUtils.isEmpty(this.f147t) || this.f149v != null) {
            this.f146s.setText(this.f147t);
            Drawable drawable2 = this.f149v;
            if (drawable2 != null) {
                int i2 = this.f131d;
                drawable2.setBounds(0, 0, i2, i2);
                this.f146s.setCompoundDrawables(this.f149v, null, null, null);
            }
            this.f146s.setVisibility(0);
            z |= true;
        } else {
            this.f146s.setVisibility(8);
        }
        Button button4 = (Button) viewGroup.findViewById(16908315);
        this.f150w = button4;
        button4.setOnClickListener(this.f127S);
        if (!TextUtils.isEmpty(this.f151x) || this.f153z != null) {
            this.f150w.setText(this.f151x);
            Drawable drawable3 = this.f153z;
            if (drawable3 != null) {
                int i3 = this.f131d;
                drawable3.setBounds(0, 0, i3, i3);
                this.f150w.setCompoundDrawables(this.f153z, null, null, null);
            }
            this.f150w.setVisibility(0);
            z |= true;
        } else {
            this.f150w.setVisibility(8);
        }
        if (m26454z(this.f128a)) {
            if (z) {
                button = this.f142o;
            } else if (z) {
                button = this.f146s;
            } else if (z) {
                button = this.f150w;
            }
            m26478b(button);
        }
        if (!z) {
            z2 = false;
        }
        if (!z2) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: v */
    private void m26458v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f130c.findViewById(C0868f.f4326C);
        this.f109A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f109A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(16908299);
        this.f114F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f133f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f109A.removeView(this.f114F);
        if (this.f134g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f109A.getParent();
        int indexOfChild = viewGroup2.indexOfChild(this.f109A);
        viewGroup2.removeViewAt(indexOfChild);
        viewGroup2.addView(this.f134g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* renamed from: w */
    private void m26457w(ViewGroup viewGroup) {
        View view = this.f135h;
        boolean z = false;
        if (view == null) {
            view = this.f136i != 0 ? LayoutInflater.from(this.f128a).inflate(this.f136i, viewGroup, false) : null;
        }
        if (view != null) {
            z = true;
        }
        if (!z || !m26479a(view)) {
            this.f130c.setFlags(131072, 131072);
        }
        if (!z) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f130c.findViewById(C0868f.f4360o);
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        if (this.f141n) {
            frameLayout.setPadding(this.f137j, this.f138k, this.f139l, this.f140m);
        }
        if (this.f134g == null) {
            return;
        }
        ((LinearLayoutCompat.C0183a) viewGroup.getLayoutParams()).f847a = 0.0f;
    }

    /* renamed from: x */
    private void m26456x(ViewGroup viewGroup) {
        if (this.f115G != null) {
            viewGroup.addView(this.f115G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f130c.findViewById(C0868f.f4344U).setVisibility(8);
            return;
        }
        this.f112D = (ImageView) this.f130c.findViewById(16908294);
        if (!(!TextUtils.isEmpty(this.f132e)) || !this.f124P) {
            this.f130c.findViewById(C0868f.f4344U).setVisibility(8);
            this.f112D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f130c.findViewById(C0868f.f4356k);
        this.f113E = textView;
        textView.setText(this.f132e);
        int i = this.f110B;
        if (i != 0) {
            this.f112D.setImageResource(i);
            return;
        }
        Drawable drawable = this.f111C;
        if (drawable != null) {
            this.f112D.setImageDrawable(drawable);
            return;
        }
        this.f113E.setPadding(this.f112D.getPaddingLeft(), this.f112D.getPaddingTop(), this.f112D.getPaddingRight(), this.f112D.getPaddingBottom());
        this.f112D.setVisibility(8);
    }

    /* renamed from: y */
    private void m26455y() {
        View findViewById;
        ListAdapter listAdapter;
        View findViewById2;
        View findViewById3 = this.f130c.findViewById(C0868f.f4371z);
        int i = C0868f.f4345V;
        View findViewById4 = findViewById3.findViewById(i);
        int i2 = C0868f.f4359n;
        View findViewById5 = findViewById3.findViewById(i2);
        int i3 = C0868f.f4357l;
        View findViewById6 = findViewById3.findViewById(i3);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(C0868f.f4361p);
        m26457w(viewGroup);
        View findViewById7 = viewGroup.findViewById(i);
        View findViewById8 = viewGroup.findViewById(i2);
        View findViewById9 = viewGroup.findViewById(i3);
        ViewGroup m26471i = m26471i(findViewById7, findViewById4);
        ViewGroup m26471i2 = m26471i(findViewById8, findViewById5);
        ViewGroup m26471i3 = m26471i(findViewById9, findViewById6);
        m26458v(m26471i2);
        m26459u(m26471i3);
        m26456x(m26471i);
        int i4 = 0;
        boolean z = viewGroup.getVisibility() != 8;
        boolean z2 = (m26471i == null || m26471i.getVisibility() == 8) ? false : true;
        boolean z3 = (m26471i3 == null || m26471i3.getVisibility() == 8) ? false : true;
        if (!z3 && m26471i2 != null && (findViewById2 = m26471i2.findViewById(C0868f.f4340Q)) != null) {
            findViewById2.setVisibility(0);
        }
        if (z2) {
            NestedScrollView nestedScrollView = this.f109A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View view = null;
            if (this.f133f != null || this.f134g != null) {
                view = m26471i.findViewById(C0868f.f4343T);
            }
            if (view != null) {
                view.setVisibility(0);
            }
        } else if (m26471i2 != null && (findViewById = m26471i2.findViewById(C0868f.f4341R)) != null) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f134g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m26453a(z2, z3);
        }
        if (!z) {
            View view2 = this.f134g;
            if (view2 == null) {
                view2 = this.f109A;
            }
            if (view2 != null) {
                if (z3) {
                    i4 = 2;
                }
                int i5 = z2 ? 1 : 0;
                char c = z2 ? 1 : 0;
                m26464p(m26471i2, view2, i5 | i4, 3);
            }
        }
        ListView listView2 = this.f134g;
        if (listView2 == null || (listAdapter = this.f116H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i6 = this.f117I;
        if (i6 <= -1) {
            return;
        }
        listView2.setItemChecked(i6, true);
        listView2.setSelection(i6);
    }

    /* renamed from: z */
    private static boolean m26454z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0863a.f4244n, typedValue, true);
        return typedValue.data != 0;
    }

    /* renamed from: c */
    public int m26477c(int i) {
        TypedValue typedValue = new TypedValue();
        this.f128a.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: d */
    public ListView m26476d() {
        return this.f134g;
    }

    /* renamed from: e */
    public void m26475e() {
        this.f129b.setContentView(m26470j());
        m26455y();
    }

    /* renamed from: g */
    public boolean m26473g(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f109A;
        return nestedScrollView != null && nestedScrollView.m24500q(keyEvent);
    }

    /* renamed from: h */
    public boolean m26472h(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f109A;
        return nestedScrollView != null && nestedScrollView.m24500q(keyEvent);
    }

    /* renamed from: k */
    public void m26469k(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f126R.obtainMessage(i, onClickListener);
        }
        if (i == -3) {
            this.f151x = charSequence;
            this.f152y = message;
            this.f153z = drawable;
        } else if (i == -2) {
            this.f147t = charSequence;
            this.f148u = message;
            this.f149v = drawable;
        } else if (i != -1) {
            throw new IllegalArgumentException("Button does not exist");
        } else {
            this.f143p = charSequence;
            this.f144q = message;
            this.f145r = drawable;
        }
    }

    /* renamed from: l */
    public void m26468l(View view) {
        this.f115G = view;
    }

    /* renamed from: m */
    public void m26467m(int i) {
        this.f111C = null;
        this.f110B = i;
        ImageView imageView = this.f112D;
        if (imageView != null) {
            if (i == 0) {
                imageView.setVisibility(8);
                return;
            }
            imageView.setVisibility(0);
            this.f112D.setImageResource(this.f110B);
        }
    }

    /* renamed from: n */
    public void m26466n(Drawable drawable) {
        this.f111C = drawable;
        this.f110B = 0;
        ImageView imageView = this.f112D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
                return;
            }
            imageView.setVisibility(0);
            this.f112D.setImageDrawable(drawable);
        }
    }

    /* renamed from: o */
    public void m26465o(CharSequence charSequence) {
        this.f133f = charSequence;
        TextView textView = this.f114F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: q */
    public void m26463q(CharSequence charSequence) {
        this.f132e = charSequence;
        TextView textView = this.f113E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: r */
    public void m26462r(int i) {
        this.f135h = null;
        this.f136i = i;
        this.f141n = false;
    }

    /* renamed from: s */
    public void m26461s(View view) {
        this.f135h = view;
        this.f136i = 0;
        this.f141n = false;
    }

    /* renamed from: t */
    public void m26460t(View view, int i, int i2, int i3, int i4) {
        this.f135h = view;
        this.f136i = 0;
        this.f141n = true;
        this.f137j = i;
        this.f138k = i2;
        this.f139l = i3;
        this.f140m = i4;
    }
}
