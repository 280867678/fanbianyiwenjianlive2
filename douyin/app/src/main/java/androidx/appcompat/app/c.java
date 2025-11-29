package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.ArrayRes;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertController;

/* compiled from: AlertDialog.java */
/* loaded from: classes.dex */
public class c extends e implements DialogInterface {
    static final int r0 = 0;
    static final int s0 = 1;
    final AlertController q0;

    /* compiled from: AlertDialog.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final AlertController.f f95a;

        /* renamed from: b  reason: collision with root package name */
        private final int f96b;

        public a(@NonNull Context context) {
            this(context, c.a(context, 0));
        }

        public a a(@Nullable View view) {
            this.f95a.g = view;
            return this;
        }

        @NonNull
        public Context b() {
            return this.f95a.f54a;
        }

        public a c(@StringRes int i) {
            AlertController.f fVar = this.f95a;
            fVar.h = fVar.f54a.getText(i);
            return this;
        }

        public a d(@StringRes int i) {
            AlertController.f fVar = this.f95a;
            fVar.f = fVar.f54a.getText(i);
            return this;
        }

        public a e(int i) {
            AlertController.f fVar = this.f95a;
            fVar.z = null;
            fVar.y = i;
            fVar.E = false;
            return this;
        }

        public a(@NonNull Context context, @StyleRes int i) {
            this.f95a = new AlertController.f(new ContextThemeWrapper(context, c.a(context, i)));
            this.f96b = i;
        }

        public a a(@Nullable CharSequence charSequence) {
            this.f95a.h = charSequence;
            return this;
        }

        public a b(@Nullable CharSequence charSequence) {
            this.f95a.f = charSequence;
            return this;
        }

        public a c(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.i = charSequence;
            fVar.k = onClickListener;
            return this;
        }

        public a d(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.i = fVar.f54a.getText(i);
            this.f95a.k = onClickListener;
            return this;
        }

        public a a(@DrawableRes int i) {
            this.f95a.f56c = i;
            return this;
        }

        public a b(@AttrRes int i) {
            TypedValue typedValue = new TypedValue();
            this.f95a.f54a.getTheme().resolveAttribute(i, typedValue, true);
            this.f95a.f56c = typedValue.resourceId;
            return this;
        }

        public a a(@Nullable Drawable drawable) {
            this.f95a.f57d = drawable;
            return this;
        }

        public a c(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.o = fVar.f54a.getText(i);
            this.f95a.q = onClickListener;
            return this;
        }

        public a d(Drawable drawable) {
            this.f95a.j = drawable;
            return this;
        }

        public a a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.l = charSequence;
            fVar.n = onClickListener;
            return this;
        }

        public a b(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.l = fVar.f54a.getText(i);
            this.f95a.n = onClickListener;
            return this;
        }

        public a c(Drawable drawable) {
            this.f95a.p = drawable;
            return this;
        }

        public a a(boolean z) {
            this.f95a.r = z;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a c(boolean z) {
            this.f95a.Q = z;
            return this;
        }

        public a a(DialogInterface.OnCancelListener onCancelListener) {
            this.f95a.s = onCancelListener;
            return this;
        }

        public a b(Drawable drawable) {
            this.f95a.m = drawable;
            return this;
        }

        public c c() {
            c a2 = a();
            a2.show();
            return a2;
        }

        public a a(DialogInterface.OnDismissListener onDismissListener) {
            this.f95a.t = onDismissListener;
            return this;
        }

        public a b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.o = charSequence;
            fVar.q = onClickListener;
            return this;
        }

        public a a(DialogInterface.OnKeyListener onKeyListener) {
            this.f95a.u = onKeyListener;
            return this;
        }

        public a a(@ArrayRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.v = fVar.f54a.getResources().getTextArray(i);
            this.f95a.x = onClickListener;
            return this;
        }

        public a b(View view) {
            AlertController.f fVar = this.f95a;
            fVar.z = view;
            fVar.y = 0;
            fVar.E = false;
            return this;
        }

        public a a(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.v = charSequenceArr;
            fVar.x = onClickListener;
            return this;
        }

        @Deprecated
        public a b(boolean z) {
            this.f95a.N = z;
            return this;
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.w = listAdapter;
            fVar.x = onClickListener;
            return this;
        }

        public a a(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.f fVar = this.f95a;
            fVar.K = cursor;
            fVar.L = str;
            fVar.x = onClickListener;
            return this;
        }

        public a a(@ArrayRes int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.v = fVar.f54a.getResources().getTextArray(i);
            AlertController.f fVar2 = this.f95a;
            fVar2.J = onMultiChoiceClickListener;
            fVar2.F = zArr;
            fVar2.G = true;
            return this;
        }

        public a a(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.v = charSequenceArr;
            fVar.J = onMultiChoiceClickListener;
            fVar.F = zArr;
            fVar.G = true;
            return this;
        }

        public a a(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.K = cursor;
            fVar.J = onMultiChoiceClickListener;
            fVar.M = str;
            fVar.L = str2;
            fVar.G = true;
            return this;
        }

        public a a(@ArrayRes int i, int i2, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.v = fVar.f54a.getResources().getTextArray(i);
            AlertController.f fVar2 = this.f95a;
            fVar2.x = onClickListener;
            fVar2.I = i2;
            fVar2.H = true;
            return this;
        }

        public a a(Cursor cursor, int i, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.K = cursor;
            fVar.x = onClickListener;
            fVar.I = i;
            fVar.L = str;
            fVar.H = true;
            return this;
        }

        public a a(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.v = charSequenceArr;
            fVar.x = onClickListener;
            fVar.I = i;
            fVar.H = true;
            return this;
        }

        public a a(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f95a;
            fVar.w = listAdapter;
            fVar.x = onClickListener;
            fVar.I = i;
            fVar.H = true;
            return this;
        }

        public a a(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.f95a.O = onItemSelectedListener;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public a a(View view, int i, int i2, int i3, int i4) {
            AlertController.f fVar = this.f95a;
            fVar.z = view;
            fVar.y = 0;
            fVar.E = true;
            fVar.A = i;
            fVar.B = i2;
            fVar.C = i3;
            fVar.D = i4;
            return this;
        }

        @NonNull
        public c a() {
            c cVar = new c(this.f95a.f54a, this.f96b);
            this.f95a.a(cVar.q0);
            cVar.setCancelable(this.f95a.r);
            if (this.f95a.r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f95a.s);
            cVar.setOnDismissListener(this.f95a.t);
            DialogInterface.OnKeyListener onKeyListener = this.f95a.u;
            if (onKeyListener != null) {
                cVar.setOnKeyListener(onKeyListener);
            }
            return cVar;
        }
    }

    protected c(@NonNull Context context) {
        this(context, 0);
    }

    static int a(@NonNull Context context, @StyleRes int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public Button b(int i) {
        return this.q0.a(i);
    }

    public ListView c() {
        return this.q0.a();
    }

    public void d(int i) {
        this.q0.d(i);
    }

    public void e(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        this.q0.d(typedValue.resourceId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.e, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.q0.b();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.q0.a(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.q0.b(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.appcompat.app.e, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.q0.b(charSequence);
    }

    protected c(@NonNull Context context, @StyleRes int i) {
        super(context, a(context, i));
        this.q0 = new AlertController(getContext(), this, getWindow());
    }

    public void b(View view) {
        this.q0.b(view);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    void c(int i) {
        this.q0.c(i);
    }

    protected c(@NonNull Context context, boolean z, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }

    public void a(View view) {
        this.q0.a(view);
    }

    public void a(CharSequence charSequence) {
        this.q0.a(charSequence);
    }

    public void a(View view, int i, int i2, int i3, int i4) {
        this.q0.a(view, i, i2, i3, i4);
    }

    public void a(int i, CharSequence charSequence, Message message) {
        this.q0.a(i, charSequence, (DialogInterface.OnClickListener) null, message, (Drawable) null);
    }

    public void a(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.q0.a(i, charSequence, onClickListener, (Message) null, (Drawable) null);
    }

    public void a(int i, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.q0.a(i, charSequence, onClickListener, (Message) null, drawable);
    }

    public void a(Drawable drawable) {
        this.q0.a(drawable);
    }
}
