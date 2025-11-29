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
import androidx.appcompat.C0060R;
import androidx.appcompat.app.AlertController;

/* renamed from: androidx.appcompat.app.c */
/* loaded from: classes.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {

    /* renamed from: b */
    static final int f337b = 0;

    /* renamed from: c */
    static final int f338c = 1;

    /* renamed from: a */
    final AlertController f339a;

    protected AlertDialog(@NonNull Context context) {
        this(context, 0);
    }

    protected AlertDialog(@NonNull Context context, @StyleRes int i) {
        super(context, m43635a(context, i));
        this.f339a = new AlertController(getContext(), this, getWindow());
    }

    protected AlertDialog(@NonNull Context context, boolean z, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }

    /* renamed from: a */
    static int m43635a(@NonNull Context context, @StyleRes int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0060R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: a */
    public Button m43639a(int i) {
        return this.f339a.m43798e(i);
    }

    /* renamed from: a */
    public ListView m43640a() {
        return this.f339a.m43811b();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f339a.m43812a(charSequence);
    }

    /* renamed from: a */
    public void m43633a(View view) {
        this.f339a.m43808b(view);
    }

    /* renamed from: a */
    public void m43631a(CharSequence charSequence) {
        this.f339a.m43806b(charSequence);
    }

    /* renamed from: b */
    public void m43629b(View view) {
        this.f339a.m43803c(view);
    }

    /* renamed from: a */
    public void m43632a(View view, int i, int i2, int i3, int i4) {
        this.f339a.m43818a(view, i, i2, i3, i4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    void m43630b(int i) {
        this.f339a.m43810b(i);
    }

    /* renamed from: a */
    public void m43636a(int i, CharSequence charSequence, Message message) {
        this.f339a.m43822a(i, charSequence, (DialogInterface.OnClickListener) null, message, (Drawable) null);
    }

    /* renamed from: a */
    public void m43638a(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f339a.m43822a(i, charSequence, onClickListener, (Message) null, (Drawable) null);
    }

    /* renamed from: a */
    public void m43637a(int i, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.f339a.m43822a(i, charSequence, onClickListener, (Message) null, drawable);
    }

    /* renamed from: c */
    public void m43628c(int i) {
        this.f339a.m43804c(i);
    }

    /* renamed from: a */
    public void m43634a(Drawable drawable) {
        this.f339a.m43820a(drawable);
    }

    /* renamed from: d */
    public void m43627d(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        this.f339a.m43804c(typedValue.resourceId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f339a.m43825a();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f339a.m43823a(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f339a.m43809b(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* compiled from: AlertDialog.java */
    /* renamed from: androidx.appcompat.app.c$a */
    /* loaded from: classes.dex */
    public static class C0112a {

        /* renamed from: a */
        private final AlertController.C0074a f340a;

        /* renamed from: b */
        private final int f341b;

        public C0112a(@NonNull Context context) {
            this(context, AlertDialog.m43635a(context, 0));
        }

        public C0112a(@NonNull Context context, @StyleRes int i) {
            this.f340a = new AlertController.C0074a(new ContextThemeWrapper(context, AlertDialog.m43635a(context, i)));
            this.f341b = i;
        }

        @NonNull
        /* renamed from: a */
        public Context m43626a() {
            return this.f340a.f157a;
        }

        /* renamed from: a */
        public C0112a m43625a(@StringRes int i) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f162f = aVar.f157a.getText(i);
            return this;
        }

        /* renamed from: a */
        public C0112a m43609a(@Nullable CharSequence charSequence) {
            this.f340a.f162f = charSequence;
            return this;
        }

        /* renamed from: a */
        public C0112a m43614a(@Nullable View view) {
            this.f340a.f163g = view;
            return this;
        }

        /* renamed from: b */
        public C0112a m43602b(@StringRes int i) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f164h = aVar.f157a.getText(i);
            return this;
        }

        /* renamed from: b */
        public C0112a m43598b(@Nullable CharSequence charSequence) {
            this.f340a.f164h = charSequence;
            return this;
        }

        /* renamed from: c */
        public C0112a m43594c(@DrawableRes int i) {
            this.f340a.f159c = i;
            return this;
        }

        /* renamed from: a */
        public C0112a m43615a(@Nullable Drawable drawable) {
            this.f340a.f160d = drawable;
            return this;
        }

        /* renamed from: d */
        public C0112a m43589d(@AttrRes int i) {
            TypedValue typedValue = new TypedValue();
            this.f340a.f157a.getTheme().resolveAttribute(i, typedValue, true);
            this.f340a.f159c = typedValue.resourceId;
            return this;
        }

        /* renamed from: a */
        public C0112a m43623a(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f165i = aVar.f157a.getText(i);
            this.f340a.f167k = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0112a m43608a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f165i = charSequence;
            aVar.f167k = onClickListener;
            return this;
        }

        /* renamed from: b */
        public C0112a m43600b(Drawable drawable) {
            this.f340a.f166j = drawable;
            return this;
        }

        /* renamed from: b */
        public C0112a m43601b(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f168l = aVar.f157a.getText(i);
            this.f340a.f170n = onClickListener;
            return this;
        }

        /* renamed from: b */
        public C0112a m43597b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f168l = charSequence;
            aVar.f170n = onClickListener;
            return this;
        }

        /* renamed from: c */
        public C0112a m43592c(Drawable drawable) {
            this.f340a.f169m = drawable;
            return this;
        }

        /* renamed from: c */
        public C0112a m43593c(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f171o = aVar.f157a.getText(i);
            this.f340a.f173q = onClickListener;
            return this;
        }

        /* renamed from: c */
        public C0112a m43591c(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f171o = charSequence;
            aVar.f173q = onClickListener;
            return this;
        }

        /* renamed from: d */
        public C0112a m43587d(Drawable drawable) {
            this.f340a.f172p = drawable;
            return this;
        }

        /* renamed from: a */
        public C0112a m43607a(boolean z) {
            this.f340a.f174r = z;
            return this;
        }

        /* renamed from: a */
        public C0112a m43621a(DialogInterface.OnCancelListener onCancelListener) {
            this.f340a.f175s = onCancelListener;
            return this;
        }

        /* renamed from: a */
        public C0112a m43620a(DialogInterface.OnDismissListener onDismissListener) {
            this.f340a.f176t = onDismissListener;
            return this;
        }

        /* renamed from: a */
        public C0112a m43619a(DialogInterface.OnKeyListener onKeyListener) {
            this.f340a.f177u = onKeyListener;
            return this;
        }

        /* renamed from: d */
        public C0112a m43588d(@ArrayRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f178v = aVar.f157a.getResources().getTextArray(i);
            this.f340a.f180x = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0112a m43605a(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f178v = charSequenceArr;
            aVar.f180x = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0112a m43610a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f179w = listAdapter;
            aVar.f180x = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0112a m43617a(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f150K = cursor;
            aVar.f151L = str;
            aVar.f180x = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0112a m43622a(@ArrayRes int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f178v = aVar.f157a.getResources().getTextArray(i);
            AlertController.C0074a aVar2 = this.f340a;
            aVar2.f149J = onMultiChoiceClickListener;
            aVar2.f145F = zArr;
            aVar2.f146G = true;
            return this;
        }

        /* renamed from: a */
        public C0112a m43604a(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f178v = charSequenceArr;
            aVar.f149J = onMultiChoiceClickListener;
            aVar.f145F = zArr;
            aVar.f146G = true;
            return this;
        }

        /* renamed from: a */
        public C0112a m43616a(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f150K = cursor;
            aVar.f149J = onMultiChoiceClickListener;
            aVar.f152M = str;
            aVar.f151L = str2;
            aVar.f146G = true;
            return this;
        }

        /* renamed from: a */
        public C0112a m43624a(@ArrayRes int i, int i2, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f178v = aVar.f157a.getResources().getTextArray(i);
            AlertController.C0074a aVar2 = this.f340a;
            aVar2.f180x = onClickListener;
            aVar2.f148I = i2;
            aVar2.f147H = true;
            return this;
        }

        /* renamed from: a */
        public C0112a m43618a(Cursor cursor, int i, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f150K = cursor;
            aVar.f180x = onClickListener;
            aVar.f148I = i;
            aVar.f151L = str;
            aVar.f147H = true;
            return this;
        }

        /* renamed from: a */
        public C0112a m43606a(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f178v = charSequenceArr;
            aVar.f180x = onClickListener;
            aVar.f148I = i;
            aVar.f147H = true;
            return this;
        }

        /* renamed from: a */
        public C0112a m43611a(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f179w = listAdapter;
            aVar.f180x = onClickListener;
            aVar.f148I = i;
            aVar.f147H = true;
            return this;
        }

        /* renamed from: a */
        public C0112a m43612a(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.f340a.f154O = onItemSelectedListener;
            return this;
        }

        /* renamed from: e */
        public C0112a m43586e(int i) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f182z = null;
            aVar.f181y = i;
            aVar.f144E = false;
            return this;
        }

        /* renamed from: b */
        public C0112a m43599b(View view) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f182z = view;
            aVar.f181y = 0;
            aVar.f144E = false;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        /* renamed from: a */
        public C0112a m43613a(View view, int i, int i2, int i3, int i4) {
            AlertController.C0074a aVar = this.f340a;
            aVar.f182z = view;
            aVar.f181y = 0;
            aVar.f144E = true;
            aVar.f140A = i;
            aVar.f141B = i2;
            aVar.f142C = i3;
            aVar.f143D = i4;
            return this;
        }

        @Deprecated
        /* renamed from: b */
        public C0112a m43596b(boolean z) {
            this.f340a.f153N = z;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: c */
        public C0112a m43590c(boolean z) {
            this.f340a.f156Q = z;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public AlertDialog m43603b() {
            AlertDialog cVar = new AlertDialog(this.f340a.f157a, this.f341b);
            this.f340a.m43796a(cVar.f339a);
            cVar.setCancelable(this.f340a.f174r);
            if (this.f340a.f174r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f340a.f175s);
            cVar.setOnDismissListener(this.f340a.f176t);
            if (this.f340a.f177u != null) {
                cVar.setOnKeyListener(this.f340a.f177u);
            }
            return cVar;
        }

        /* renamed from: c */
        public AlertDialog m43595c() {
            AlertDialog b = m43603b();
            b.show();
            return b;
        }
    }
}
