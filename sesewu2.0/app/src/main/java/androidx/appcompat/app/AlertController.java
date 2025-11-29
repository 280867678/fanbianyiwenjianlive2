package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import tencent.p271i.C2348b;
import tencent.p302j.AppCompatDialog;

/* loaded from: classes.dex */
public class AlertController {

    /* renamed from: A */
    public NestedScrollView f59A;

    /* renamed from: C */
    public Drawable f61C;

    /* renamed from: D */
    public ImageView f62D;

    /* renamed from: E */
    public TextView f63E;

    /* renamed from: F */
    public TextView f64F;

    /* renamed from: G */
    public View f65G;

    /* renamed from: H */
    public ListAdapter f66H;

    /* renamed from: J */
    public int f68J;

    /* renamed from: K */
    public int f69K;

    /* renamed from: L */
    public int f70L;

    /* renamed from: M */
    public int f71M;

    /* renamed from: N */
    public int f72N;

    /* renamed from: O */
    public int f73O;

    /* renamed from: P */
    public boolean f74P;

    /* renamed from: Q */
    public Handler f75Q;

    /* renamed from: a */
    public final Context f77a;

    /* renamed from: b */
    public final AppCompatDialog f78b;

    /* renamed from: c */
    public final Window f79c;

    /* renamed from: d */
    public final int f80d;

    /* renamed from: e */
    public CharSequence f81e;

    /* renamed from: f */
    public CharSequence f82f;

    /* renamed from: g */
    public ListView f83g;

    /* renamed from: h */
    public View f84h;

    /* renamed from: i */
    public int f85i;

    /* renamed from: j */
    public int f86j;

    /* renamed from: k */
    public int f87k;

    /* renamed from: l */
    public int f88l;

    /* renamed from: m */
    public int f89m;

    /* renamed from: o */
    public Button f91o;

    /* renamed from: p */
    public CharSequence f92p;

    /* renamed from: q */
    public Message f93q;

    /* renamed from: r */
    public Drawable f94r;

    /* renamed from: s */
    public Button f95s;

    /* renamed from: t */
    public CharSequence f96t;

    /* renamed from: u */
    public Message f97u;

    /* renamed from: v */
    public Drawable f98v;

    /* renamed from: w */
    public Button f99w;

    /* renamed from: x */
    public CharSequence f100x;

    /* renamed from: y */
    public Message f101y;

    /* renamed from: z */
    public Drawable f102z;

    /* renamed from: n */
    public boolean f90n = false;

    /* renamed from: B */
    public int f60B = 0;

    /* renamed from: I */
    public int f67I = -1;

    /* renamed from: R */
    public final View.OnClickListener f76R = new View$OnClickListenerC0020a();

    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: a */
        public final int f103a;

        /* renamed from: b */
        public final int f104b;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2348b.f10459t);
            this.f104b = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f103a = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0020a implements View.OnClickListener {
        public View$OnClickListenerC0020a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            Message message4;
            AlertController alertController = AlertController.this;
            if (view == alertController.f91o && (message4 = alertController.f93q) != null) {
                message = Message.obtain(message4);
            } else if (view != alertController.f95s || (message3 = alertController.f97u) == null) {
                message = (view != alertController.f99w || (message2 = alertController.f101y) == null) ? null : Message.obtain(message2);
            } else {
                message = Message.obtain(message3);
            }
            if (message != null) {
                message.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f75Q.obtainMessage(1, alertController2.f78b).sendToTarget();
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$b */
    /* loaded from: classes.dex */
    public static class C0021b {

        /* renamed from: a */
        public final Context f105a;

        /* renamed from: b */
        public final LayoutInflater f106b;

        /* renamed from: c */
        public Drawable f107c;

        /* renamed from: d */
        public CharSequence f108d;

        /* renamed from: e */
        public View f109e;

        /* renamed from: f */
        public CharSequence f110f;

        /* renamed from: g */
        public DialogInterface.OnClickListener f111g;

        /* renamed from: h */
        public CharSequence f112h;

        /* renamed from: i */
        public DialogInterface.OnClickListener f113i;

        /* renamed from: j */
        public DialogInterface.OnKeyListener f114j;

        /* renamed from: k */
        public ListAdapter f115k;

        /* renamed from: l */
        public DialogInterface.OnClickListener f116l;

        /* renamed from: m */
        public View f117m;

        /* renamed from: n */
        public boolean f118n;

        /* renamed from: o */
        public int f119o = -1;

        public C0021b(Context context) {
            this.f105a = context;
            this.f106b = (LayoutInflater) context.getSystemService("layout_inflater");
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$c */
    /* loaded from: classes.dex */
    public static final class HandlerC0022c extends Handler {

        /* renamed from: a */
        public WeakReference<DialogInterface> f120a;

        public HandlerC0022c(DialogInterface dialogInterface) {
            this.f120a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == -3 || i == -2 || i == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f120a.get(), message.what);
            } else if (i == 1) {
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$d */
    /* loaded from: classes.dex */
    public static class C0023d extends ArrayAdapter<CharSequence> {
        public C0023d(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, (Object[]) null);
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

    public AlertController(Context context, AppCompatDialog nVar, Window window) {
        this.f77a = context;
        this.f78b = nVar;
        this.f79c = window;
        this.f75Q = new HandlerC0022c(nVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C2348b.f10445f, R.attr.alertDialogStyle, 0);
        this.f68J = obtainStyledAttributes.getResourceId(0, 0);
        this.f69K = obtainStyledAttributes.getResourceId(2, 0);
        this.f70L = obtainStyledAttributes.getResourceId(4, 0);
        this.f71M = obtainStyledAttributes.getResourceId(5, 0);
        this.f72N = obtainStyledAttributes.getResourceId(7, 0);
        this.f73O = obtainStyledAttributes.getResourceId(3, 0);
        this.f74P = obtainStyledAttributes.getBoolean(6, true);
        this.f80d = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        nVar.m7994c(1);
    }

    /* renamed from: a */
    public static boolean m12546a(View view) {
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
            if (m12546a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final void m12545b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    public final ViewGroup m12544c(View view, View view2) {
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

    /* renamed from: d */
    public void m12543d(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        Message obtainMessage = onClickListener != null ? this.f75Q.obtainMessage(i, onClickListener) : null;
        if (i == -3) {
            this.f100x = charSequence;
            this.f101y = obtainMessage;
            this.f102z = null;
        } else if (i == -2) {
            this.f96t = charSequence;
            this.f97u = obtainMessage;
            this.f98v = null;
        } else if (i == -1) {
            this.f92p = charSequence;
            this.f93q = obtainMessage;
            this.f94r = null;
        } else {
            throw new IllegalArgumentException("Button does not exist");
        }
    }
}
