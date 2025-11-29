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
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import com.lody.virtual.remote.VParceledListSlice;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class AlertController {

    /* renamed from: A */
    public NestedScrollView f127A;

    /* renamed from: C */
    public Drawable f129C;

    /* renamed from: D */
    public ImageView f130D;

    /* renamed from: E */
    public TextView f131E;

    /* renamed from: F */
    public TextView f132F;

    /* renamed from: G */
    public View f133G;

    /* renamed from: H */
    public ListAdapter f134H;

    /* renamed from: J */
    public int f136J;

    /* renamed from: K */
    public int f137K;

    /* renamed from: L */
    public int f138L;

    /* renamed from: M */
    public int f139M;

    /* renamed from: N */
    public int f140N;

    /* renamed from: O */
    public int f141O;

    /* renamed from: P */
    public boolean f142P;

    /* renamed from: R */
    public Handler f144R;

    /* renamed from: a */
    public final Context f146a;

    /* renamed from: b */
    public final AppCompatDialog f147b;

    /* renamed from: c */
    public final Window f148c;

    /* renamed from: d */
    public final int f149d;

    /* renamed from: e */
    public CharSequence f150e;

    /* renamed from: f */
    public CharSequence f151f;

    /* renamed from: g */
    public ListView f152g;

    /* renamed from: h */
    public View f153h;

    /* renamed from: i */
    public int f154i;

    /* renamed from: j */
    public int f155j;

    /* renamed from: k */
    public int f156k;

    /* renamed from: l */
    public int f157l;

    /* renamed from: m */
    public int f158m;

    /* renamed from: o */
    public Button f160o;

    /* renamed from: p */
    public CharSequence f161p;

    /* renamed from: q */
    public Message f162q;

    /* renamed from: r */
    public Drawable f163r;

    /* renamed from: s */
    public Button f164s;

    /* renamed from: t */
    public CharSequence f165t;

    /* renamed from: u */
    public Message f166u;

    /* renamed from: v */
    public Drawable f167v;

    /* renamed from: w */
    public Button f168w;

    /* renamed from: x */
    public CharSequence f169x;

    /* renamed from: y */
    public Message f170y;

    /* renamed from: z */
    public Drawable f171z;

    /* renamed from: n */
    public boolean f159n = false;

    /* renamed from: B */
    public int f128B = 0;

    /* renamed from: I */
    public int f135I = -1;

    /* renamed from: Q */
    public int f143Q = 0;

    /* renamed from: S */
    public final View.OnClickListener f145S = new View.OnClickListener() { // from class: androidx.appcompat.app.AlertController.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            Message message4;
            AlertController alertController = AlertController.this;
            if (view != alertController.f160o || (message4 = alertController.f162q) == null) {
                AlertController alertController2 = AlertController.this;
                if (view != alertController2.f164s || (message3 = alertController2.f166u) == null) {
                    AlertController alertController3 = AlertController.this;
                    message = (view != alertController3.f168w || (message2 = alertController3.f170y) == null) ? null : Message.obtain(message2);
                } else {
                    message = Message.obtain(message3);
                }
            } else {
                message = Message.obtain(message4);
            }
            if (message != null) {
                message.sendToTarget();
            }
            AlertController alertController4 = AlertController.this;
            alertController4.f144R.obtainMessage(1, alertController4.f147b).sendToTarget();
        }
    };

    /* loaded from: classes.dex */
    public static class AlertParams {

        /* renamed from: A */
        public int f180A;

        /* renamed from: B */
        public int f181B;

        /* renamed from: C */
        public int f182C;

        /* renamed from: D */
        public int f183D;

        /* renamed from: F */
        public boolean[] f185F;

        /* renamed from: G */
        public boolean f186G;

        /* renamed from: H */
        public boolean f187H;

        /* renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f189J;

        /* renamed from: K */
        public Cursor f190K;

        /* renamed from: L */
        public String f191L;

        /* renamed from: M */
        public String f192M;

        /* renamed from: N */
        public AdapterView.OnItemSelectedListener f193N;

        /* renamed from: O */
        public OnPrepareListViewListener f194O;

        /* renamed from: a */
        public final Context f196a;

        /* renamed from: b */
        public final LayoutInflater f197b;

        /* renamed from: d */
        public Drawable f199d;

        /* renamed from: f */
        public CharSequence f201f;

        /* renamed from: g */
        public View f202g;

        /* renamed from: h */
        public CharSequence f203h;

        /* renamed from: i */
        public CharSequence f204i;

        /* renamed from: j */
        public Drawable f205j;

        /* renamed from: k */
        public DialogInterface.OnClickListener f206k;

        /* renamed from: l */
        public CharSequence f207l;

        /* renamed from: m */
        public Drawable f208m;

        /* renamed from: n */
        public DialogInterface.OnClickListener f209n;

        /* renamed from: o */
        public CharSequence f210o;

        /* renamed from: p */
        public Drawable f211p;

        /* renamed from: q */
        public DialogInterface.OnClickListener f212q;

        /* renamed from: s */
        public DialogInterface.OnCancelListener f214s;

        /* renamed from: t */
        public DialogInterface.OnDismissListener f215t;

        /* renamed from: u */
        public DialogInterface.OnKeyListener f216u;

        /* renamed from: v */
        public CharSequence[] f217v;

        /* renamed from: w */
        public ListAdapter f218w;

        /* renamed from: x */
        public DialogInterface.OnClickListener f219x;

        /* renamed from: y */
        public int f220y;

        /* renamed from: z */
        public View f221z;

        /* renamed from: c */
        public int f198c = 0;

        /* renamed from: e */
        public int f200e = 0;

        /* renamed from: E */
        public boolean f184E = false;

        /* renamed from: I */
        public int f188I = -1;

        /* renamed from: P */
        public boolean f195P = true;

        /* renamed from: r */
        public boolean f213r = true;

        /* loaded from: classes.dex */
        public interface OnPrepareListViewListener {
            /* renamed from: a */
            void m42688a(ListView listView);
        }

        public AlertParams(Context context) {
            this.f196a = context;
            this.f197b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* renamed from: a */
        public void m42690a(AlertController alertController) {
            View view = this.f202g;
            if (view != null) {
                alertController.m42699b(view);
            } else {
                CharSequence charSequence = this.f201f;
                if (charSequence != null) {
                    alertController.m42697b(charSequence);
                }
                Drawable drawable = this.f199d;
                if (drawable != null) {
                    alertController.m42711a(drawable);
                }
                int i = this.f198c;
                if (i != 0) {
                    alertController.m42701b(i);
                }
                int i2 = this.f200e;
                if (i2 != 0) {
                    alertController.m42701b(alertController.m42715a(i2));
                }
            }
            CharSequence charSequence2 = this.f203h;
            if (charSequence2 != null) {
                alertController.m42703a(charSequence2);
            }
            if (!(this.f204i == null && this.f205j == null)) {
                alertController.m42713a(-1, this.f204i, this.f206k, (Message) null, this.f205j);
            }
            if (!(this.f207l == null && this.f208m == null)) {
                alertController.m42713a(-2, this.f207l, this.f209n, (Message) null, this.f208m);
            }
            if (!(this.f210o == null && this.f211p == null)) {
                alertController.m42713a(-3, this.f210o, this.f212q, (Message) null, this.f211p);
            }
            if (!(this.f217v == null && this.f190K == null && this.f218w == null)) {
                m42689b(alertController);
            }
            View view2 = this.f221z;
            if (view2 == null) {
                int i3 = this.f220y;
                if (i3 != 0) {
                    alertController.m42695c(i3);
                }
            } else if (this.f184E) {
                alertController.m42709a(view2, this.f180A, this.f181B, this.f182C, this.f183D);
            } else {
                alertController.m42694c(view2);
            }
        }

        /* renamed from: b */
        public final void m42689b(final AlertController alertController) {
            ListAdapter listAdapter;
            int i;
            final RecycleListView recycleListView = (RecycleListView) this.f197b.inflate(alertController.f138L, (ViewGroup) null);
            if (this.f186G) {
                Cursor cursor = this.f190K;
                if (cursor == null) {
                    listAdapter = new ArrayAdapter<CharSequence>(this.f196a, alertController.f139M, 16908308, this.f217v) { // from class: androidx.appcompat.app.AlertController.AlertParams.1
                        @Override // android.widget.ArrayAdapter, android.widget.Adapter
                        public View getView(int i2, View view, ViewGroup viewGroup) {
                            View view2 = super.getView(i2, view, viewGroup);
                            boolean[] zArr = AlertParams.this.f185F;
                            if (zArr != null && zArr[i2]) {
                                recycleListView.setItemChecked(i2, true);
                            }
                            return view2;
                        }
                    };
                } else {
                    listAdapter = new CursorAdapter(this.f196a, cursor, false) { // from class: androidx.appcompat.app.AlertController.AlertParams.2

                        /* renamed from: a */
                        public final int f223a;

                        /* renamed from: b */
                        public final int f224b;

                        {
                            Cursor cursor2 = getCursor();
                            this.f223a = cursor2.getColumnIndexOrThrow(AlertParams.this.f191L);
                            this.f224b = cursor2.getColumnIndexOrThrow(AlertParams.this.f192M);
                        }

                        @Override // android.widget.CursorAdapter
                        public void bindView(View view, Context context, Cursor cursor2) {
                            ((CheckedTextView) view.findViewById(16908308)).setText(cursor2.getString(this.f223a));
                            RecycleListView recycleListView2 = recycleListView;
                            int position = cursor2.getPosition();
                            boolean z = true;
                            if (cursor2.getInt(this.f224b) != 1) {
                                z = false;
                            }
                            recycleListView2.setItemChecked(position, z);
                        }

                        @Override // android.widget.CursorAdapter
                        public View newView(Context context, Cursor cursor2, ViewGroup viewGroup) {
                            return AlertParams.this.f197b.inflate(alertController.f139M, viewGroup, false);
                        }
                    };
                }
            } else {
                if (this.f187H) {
                    i = alertController.f140N;
                } else {
                    i = alertController.f141O;
                }
                int i2 = i;
                Cursor cursor2 = this.f190K;
                if (cursor2 != null) {
                    listAdapter = new SimpleCursorAdapter(this.f196a, i2, cursor2, new String[]{this.f191L}, new int[]{16908308});
                } else {
                    listAdapter = this.f218w;
                    if (listAdapter == null) {
                        listAdapter = new CheckedItemAdapter(this.f196a, i2, 16908308, this.f217v);
                    }
                }
            }
            OnPrepareListViewListener onPrepareListViewListener = this.f194O;
            if (onPrepareListViewListener != null) {
                onPrepareListViewListener.m42688a(recycleListView);
            }
            alertController.f134H = listAdapter;
            alertController.f135I = this.f188I;
            if (this.f219x != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.app.AlertController.AlertParams.3
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                        AlertParams.this.f219x.onClick(alertController.f147b, i3);
                        if (!AlertParams.this.f187H) {
                            alertController.f147b.dismiss();
                        }
                    }
                });
            } else if (this.f189J != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.app.AlertController.AlertParams.4
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                        boolean[] zArr = AlertParams.this.f185F;
                        if (zArr != null) {
                            zArr[i3] = recycleListView.isItemChecked(i3);
                        }
                        AlertParams.this.f189J.onClick(alertController.f147b, i3, recycleListView.isItemChecked(i3));
                    }
                });
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f193N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.f187H) {
                recycleListView.setChoiceMode(1);
            } else if (this.f186G) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f152g = recycleListView;
        }
    }

    /* loaded from: classes.dex */
    private static final class ButtonHandler extends Handler {

        /* renamed from: a */
        public WeakReference<DialogInterface> f230a;

        public ButtonHandler(DialogInterface dialogInterface) {
            this.f230a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == -3 || i == -2 || i == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f230a.get(), message.what);
            } else if (i == 1) {
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CheckedItemAdapter extends ArrayAdapter<CharSequence> {
        public CheckedItemAdapter(Context context, int i, int i2, CharSequence[] charSequenceArr) {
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

    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: a */
        public final int f231a;

        /* renamed from: b */
        public final int f232b;

        public RecycleListView(Context context) {
            this(context, null);
        }

        /* renamed from: a */
        public void m42687a(boolean z, boolean z2) {
            if (!z2 || !z) {
                setPadding(getPaddingLeft(), z ? getPaddingTop() : this.f231a, getPaddingRight(), z2 ? getPaddingBottom() : this.f232b);
            }
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0072R.styleable.RecycleListView);
            this.f232b = obtainStyledAttributes.getDimensionPixelOffset(C0072R.styleable.RecycleListView_paddingBottomNoButtons, -1);
            this.f231a = obtainStyledAttributes.getDimensionPixelOffset(C0072R.styleable.RecycleListView_paddingTopNoTitle, -1);
        }
    }

    public AlertController(Context context, AppCompatDialog appCompatDialog, Window window) {
        this.f146a = context;
        this.f147b = appCompatDialog;
        this.f148c = window;
        this.f144R = new ButtonHandler(appCompatDialog);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C0072R.styleable.AlertDialog, C0072R.attr.alertDialogStyle, 0);
        this.f136J = obtainStyledAttributes.getResourceId(C0072R.styleable.AlertDialog_android_layout, 0);
        this.f137K = obtainStyledAttributes.getResourceId(C0072R.styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.f138L = obtainStyledAttributes.getResourceId(C0072R.styleable.AlertDialog_listLayout, 0);
        this.f139M = obtainStyledAttributes.getResourceId(C0072R.styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.f140N = obtainStyledAttributes.getResourceId(C0072R.styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.f141O = obtainStyledAttributes.getResourceId(C0072R.styleable.AlertDialog_listItemLayout, 0);
        this.f142P = obtainStyledAttributes.getBoolean(C0072R.styleable.AlertDialog_showTitle, true);
        this.f149d = obtainStyledAttributes.getDimensionPixelSize(C0072R.styleable.AlertDialog_buttonIconDimen, 0);
        obtainStyledAttributes.recycle();
        appCompatDialog.m42565a(1);
    }

    /* renamed from: a */
    public static boolean m42712a(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0072R.attr.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    /* renamed from: b */
    public void m42702b() {
        this.f147b.setContentView(m42696c());
        m42692d();
    }

    /* renamed from: c */
    public final int m42696c() {
        int i = this.f137K;
        if (i == 0) {
            return this.f136J;
        }
        return this.f143Q == 1 ? i : this.f136J;
    }

    /* renamed from: d */
    public final void m42692d() {
        ListAdapter listAdapter;
        View findViewById;
        View findViewById2;
        View findViewById3 = this.f148c.findViewById(C0072R.C0076id.parentPanel);
        View findViewById4 = findViewById3.findViewById(C0072R.C0076id.topPanel);
        View findViewById5 = findViewById3.findViewById(C0072R.C0076id.contentPanel);
        View findViewById6 = findViewById3.findViewById(C0072R.C0076id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(C0072R.C0076id.customPanel);
        m42693c(viewGroup);
        View findViewById7 = viewGroup.findViewById(C0072R.C0076id.topPanel);
        View findViewById8 = viewGroup.findViewById(C0072R.C0076id.contentPanel);
        View findViewById9 = viewGroup.findViewById(C0072R.C0076id.buttonPanel);
        ViewGroup a = m42708a(findViewById7, findViewById4);
        ViewGroup a2 = m42708a(findViewById8, findViewById5);
        ViewGroup a3 = m42708a(findViewById9, findViewById6);
        m42698b(a2);
        m42706a(a3);
        m42691d(a);
        int i = 0;
        boolean z = (viewGroup == null || viewGroup.getVisibility() == 8) ? false : true;
        boolean z2 = (a == null || a.getVisibility() == 8) ? false : true;
        boolean z3 = (a3 == null || a3.getVisibility() == 8) ? false : true;
        if (!(z3 || a2 == null || (findViewById2 = a2.findViewById(C0072R.C0076id.textSpacerNoButtons)) == null)) {
            findViewById2.setVisibility(0);
        }
        if (z2) {
            NestedScrollView nestedScrollView = this.f127A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View view = null;
            if (!(this.f151f == null && this.f152g == null)) {
                view = a.findViewById(C0072R.C0076id.titleDividerNoCustom);
            }
            if (view != null) {
                view.setVisibility(0);
            }
        } else if (!(a2 == null || (findViewById = a2.findViewById(C0072R.C0076id.textSpacerNoTitle)) == null)) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f152g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m42687a(z2, z3);
        }
        if (!z) {
            View view2 = this.f152g;
            if (view2 == null) {
                view2 = this.f127A;
            }
            if (view2 != null) {
                if (z3) {
                    i = 2;
                }
                int i2 = z2 ? 1 : 0;
                char c = z2 ? 1 : 0;
                m42705a(a2, view2, i2 | i, 3);
            }
        }
        ListView listView2 = this.f152g;
        if (listView2 != null && (listAdapter = this.f134H) != null) {
            listView2.setAdapter(listAdapter);
            int i3 = this.f135I;
            if (i3 > -1) {
                listView2.setItemChecked(i3, true);
                listView2.setSelection(i3);
            }
        }
    }

    /* renamed from: a */
    public static boolean m42710a(View view) {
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
            if (m42710a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m42697b(CharSequence charSequence) {
        this.f150e = charSequence;
        TextView textView = this.f131E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: c */
    public void m42695c(int i) {
        this.f153h = null;
        this.f154i = i;
        this.f159n = false;
    }

    /* renamed from: b */
    public void m42699b(View view) {
        this.f133G = view;
    }

    /* renamed from: b */
    public void m42701b(int i) {
        this.f129C = null;
        this.f128B = i;
        ImageView imageView = this.f130D;
        if (imageView == null) {
            return;
        }
        if (i != 0) {
            imageView.setVisibility(0);
            this.f130D.setImageResource(this.f128B);
            return;
        }
        imageView.setVisibility(8);
    }

    /* renamed from: c */
    public void m42694c(View view) {
        this.f153h = view;
        this.f154i = 0;
        this.f159n = false;
    }

    /* renamed from: a */
    public void m42703a(CharSequence charSequence) {
        this.f151f = charSequence;
        TextView textView = this.f132F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: c */
    public final void m42693c(ViewGroup viewGroup) {
        View view = this.f153h;
        boolean z = false;
        if (view == null) {
            view = this.f154i != 0 ? LayoutInflater.from(this.f146a).inflate(this.f154i, viewGroup, false) : null;
        }
        if (view != null) {
            z = true;
        }
        if (!z || !m42710a(view)) {
            this.f148c.setFlags(VParceledListSlice.MAX_FIRST_IPC_SIZE, VParceledListSlice.MAX_FIRST_IPC_SIZE);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) this.f148c.findViewById(C0072R.C0076id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (this.f159n) {
                frameLayout.setPadding(this.f155j, this.f156k, this.f157l, this.f158m);
            }
            if (this.f152g != null) {
                ((LinearLayout.LayoutParams) ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams())).weight = 0.0f;
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* renamed from: a */
    public void m42709a(View view, int i, int i2, int i3, int i4) {
        this.f153h = view;
        this.f154i = 0;
        this.f159n = true;
        this.f155j = i;
        this.f156k = i2;
        this.f157l = i3;
        this.f158m = i4;
    }

    /* renamed from: b */
    public boolean m42700b(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f127A;
        return nestedScrollView != null && nestedScrollView.m39238a(keyEvent);
    }

    /* renamed from: b */
    public final void m42698b(ViewGroup viewGroup) {
        this.f127A = (NestedScrollView) this.f148c.findViewById(C0072R.C0076id.scrollView);
        this.f127A.setFocusable(false);
        this.f127A.setNestedScrollingEnabled(false);
        this.f132F = (TextView) viewGroup.findViewById(16908299);
        TextView textView = this.f132F;
        if (textView != null) {
            CharSequence charSequence = this.f151f;
            if (charSequence != null) {
                textView.setText(charSequence);
                return;
            }
            textView.setVisibility(8);
            this.f127A.removeView(this.f132F);
            if (this.f152g != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.f127A.getParent();
                int indexOfChild = viewGroup2.indexOfChild(this.f127A);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(this.f152g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                return;
            }
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m42713a(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f144R.obtainMessage(i, onClickListener);
        }
        if (i == -3) {
            this.f169x = charSequence;
            this.f170y = message;
            this.f171z = drawable;
        } else if (i == -2) {
            this.f165t = charSequence;
            this.f166u = message;
            this.f167v = drawable;
        } else if (i == -1) {
            this.f161p = charSequence;
            this.f162q = message;
            this.f163r = drawable;
        } else {
            throw new IllegalArgumentException("Button does not exist");
        }
    }

    /* renamed from: a */
    public void m42711a(Drawable drawable) {
        this.f129C = drawable;
        this.f128B = 0;
        ImageView imageView = this.f130D;
        if (imageView == null) {
            return;
        }
        if (drawable != null) {
            imageView.setVisibility(0);
            this.f130D.setImageDrawable(drawable);
            return;
        }
        imageView.setVisibility(8);
    }

    /* renamed from: a */
    public int m42715a(int i) {
        TypedValue typedValue = new TypedValue();
        this.f146a.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: d */
    public final void m42691d(ViewGroup viewGroup) {
        if (this.f133G != null) {
            viewGroup.addView(this.f133G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f148c.findViewById(C0072R.C0076id.title_template).setVisibility(8);
            return;
        }
        this.f130D = (ImageView) this.f148c.findViewById(16908294);
        if (!(!TextUtils.isEmpty(this.f150e)) || !this.f142P) {
            this.f148c.findViewById(C0072R.C0076id.title_template).setVisibility(8);
            this.f130D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        this.f131E = (TextView) this.f148c.findViewById(C0072R.C0076id.alertTitle);
        this.f131E.setText(this.f150e);
        int i = this.f128B;
        if (i != 0) {
            this.f130D.setImageResource(i);
            return;
        }
        Drawable drawable = this.f129C;
        if (drawable != null) {
            this.f130D.setImageDrawable(drawable);
            return;
        }
        this.f131E.setPadding(this.f130D.getPaddingLeft(), this.f130D.getPaddingTop(), this.f130D.getPaddingRight(), this.f130D.getPaddingBottom());
        this.f130D.setVisibility(8);
    }

    /* renamed from: a */
    public ListView m42716a() {
        return this.f152g;
    }

    /* renamed from: a */
    public boolean m42714a(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f127A;
        return nestedScrollView != null && nestedScrollView.m39238a(keyEvent);
    }

    @Nullable
    /* renamed from: a */
    public final ViewGroup m42708a(@Nullable View view, @Nullable View view2) {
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

    /* renamed from: a */
    public final void m42705a(ViewGroup viewGroup, View view, int i, int i2) {
        final View findViewById = this.f148c.findViewById(C0072R.C0076id.scrollIndicatorUp);
        View findViewById2 = this.f148c.findViewById(C0072R.C0076id.scrollIndicatorDown);
        if (Build.VERSION.SDK_INT >= 23) {
            ViewCompat.m39652a(view, i, i2);
            if (findViewById != null) {
                viewGroup.removeView(findViewById);
            }
            if (findViewById2 != null) {
                viewGroup.removeView(findViewById2);
                return;
            }
            return;
        }
        final View view2 = null;
        if (findViewById != null && (i & 1) == 0) {
            viewGroup.removeView(findViewById);
            findViewById = null;
        }
        if (findViewById2 == null || (i & 2) != 0) {
            view2 = findViewById2;
        } else {
            viewGroup.removeView(findViewById2);
        }
        if (findViewById != null || view2 != null) {
            if (this.f151f != null) {
                this.f127A.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: androidx.appcompat.app.AlertController.2
                    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                    /* renamed from: a */
                    public void mo39207a(NestedScrollView nestedScrollView, int i3, int i4, int i5, int i6) {
                        AlertController.m42707a(nestedScrollView, findViewById, view2);
                    }
                });
                this.f127A.post(new Runnable() { // from class: androidx.appcompat.app.AlertController.3
                    @Override // java.lang.Runnable
                    public void run() {
                        AlertController.m42707a(AlertController.this.f127A, findViewById, view2);
                    }
                });
                return;
            }
            ListView listView = this.f152g;
            if (listView != null) {
                listView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: androidx.appcompat.app.AlertController.4
                    @Override // android.widget.AbsListView.OnScrollListener
                    public void onScroll(AbsListView absListView, int i3, int i4, int i5) {
                        AlertController.m42707a(absListView, findViewById, view2);
                    }

                    @Override // android.widget.AbsListView.OnScrollListener
                    public void onScrollStateChanged(AbsListView absListView, int i3) {
                    }
                });
                this.f152g.post(new Runnable() { // from class: androidx.appcompat.app.AlertController.5
                    @Override // java.lang.Runnable
                    public void run() {
                        AlertController.m42707a(AlertController.this.f152g, findViewById, view2);
                    }
                });
                return;
            }
            if (findViewById != null) {
                viewGroup.removeView(findViewById);
            }
            if (view2 != null) {
                viewGroup.removeView(view2);
            }
        }
    }

    /* renamed from: a */
    public static void m42707a(View view, View view2, View view3) {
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

    /* renamed from: a */
    public final void m42706a(ViewGroup viewGroup) {
        boolean z;
        this.f160o = (Button) viewGroup.findViewById(16908313);
        this.f160o.setOnClickListener(this.f145S);
        boolean z2 = true;
        if (!TextUtils.isEmpty(this.f161p) || this.f163r != null) {
            this.f160o.setText(this.f161p);
            Drawable drawable = this.f163r;
            if (drawable != null) {
                int i = this.f149d;
                drawable.setBounds(0, 0, i, i);
                this.f160o.setCompoundDrawables(this.f163r, null, null, null);
            }
            this.f160o.setVisibility(0);
            z = true;
        } else {
            this.f160o.setVisibility(8);
            z = false;
        }
        this.f164s = (Button) viewGroup.findViewById(16908314);
        this.f164s.setOnClickListener(this.f145S);
        if (!TextUtils.isEmpty(this.f165t) || this.f167v != null) {
            this.f164s.setText(this.f165t);
            Drawable drawable2 = this.f167v;
            if (drawable2 != null) {
                int i2 = this.f149d;
                drawable2.setBounds(0, 0, i2, i2);
                this.f164s.setCompoundDrawables(this.f167v, null, null, null);
            }
            this.f164s.setVisibility(0);
            z |= true;
        } else {
            this.f164s.setVisibility(8);
        }
        this.f168w = (Button) viewGroup.findViewById(16908315);
        this.f168w.setOnClickListener(this.f145S);
        if (!TextUtils.isEmpty(this.f169x) || this.f171z != null) {
            this.f168w.setText(this.f169x);
            Drawable drawable3 = this.f171z;
            if (drawable3 != null) {
                int i3 = this.f149d;
                drawable3.setBounds(0, 0, i3, i3);
                this.f168w.setCompoundDrawables(this.f171z, null, null, null);
            }
            this.f168w.setVisibility(0);
            z |= true;
        } else {
            this.f168w.setVisibility(8);
        }
        if (m42712a(this.f146a)) {
            if (z) {
                m42704a(this.f160o);
            } else if (z) {
                m42704a(this.f164s);
            } else if (z) {
                m42704a(this.f168w);
            }
        }
        if (!z) {
            z2 = false;
        }
        if (!z2) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: a */
    public final void m42704a(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }
}
