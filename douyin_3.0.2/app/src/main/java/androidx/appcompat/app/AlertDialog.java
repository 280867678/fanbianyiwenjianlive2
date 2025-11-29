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
    static final int f340b = 0;

    /* renamed from: c */
    static final int f341c = 1;

    /* renamed from: a */
    final AlertController f342a;

    protected AlertDialog(@NonNull Context context) {
        this(context, 0);
    }

    protected AlertDialog(@NonNull Context context, @StyleRes int i) {
        super(context, m38710a(context, i));
        this.f342a = new AlertController(getContext(), this, getWindow());
    }

    protected AlertDialog(@NonNull Context context, boolean z, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }

    /* renamed from: a */
    static int m38710a(@NonNull Context context, @StyleRes int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0060R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: a */
    public Button m38714a(int i) {
        return this.f342a.m38865e(i);
    }

    /* renamed from: a */
    public ListView m38715a() {
        return this.f342a.m38878b();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f342a.m38879a(charSequence);
    }

    /* renamed from: a */
    public void m38708a(View view) {
        this.f342a.m38875b(view);
    }

    /* renamed from: a */
    public void m38706a(CharSequence charSequence) {
        this.f342a.m38873b(charSequence);
    }

    /* renamed from: b */
    public void m38704b(View view) {
        this.f342a.m38870c(view);
    }

    /* renamed from: a */
    public void m38707a(View view, int i, int i2, int i3, int i4) {
        this.f342a.m38885a(view, i, i2, i3, i4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    void m38705b(int i) {
        this.f342a.m38877b(i);
    }

    /* renamed from: a */
    public void m38711a(int i, CharSequence charSequence, Message message) {
        this.f342a.m38889a(i, charSequence, (DialogInterface.OnClickListener) null, message, (Drawable) null);
    }

    /* renamed from: a */
    public void m38713a(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f342a.m38889a(i, charSequence, onClickListener, (Message) null, (Drawable) null);
    }

    /* renamed from: a */
    public void m38712a(int i, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.f342a.m38889a(i, charSequence, onClickListener, (Message) null, drawable);
    }

    /* renamed from: c */
    public void m38703c(int i) {
        this.f342a.m38871c(i);
    }

    /* renamed from: a */
    public void m38709a(Drawable drawable) {
        this.f342a.m38887a(drawable);
    }

    /* renamed from: d */
    public void m38702d(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        this.f342a.m38871c(typedValue.resourceId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f342a.m38892a();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f342a.m38890a(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f342a.m38876b(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* compiled from: AlertDialog.java */
    /* renamed from: androidx.appcompat.app.c$a */
    /* loaded from: classes.dex */
    public static class C0109a {

        /* renamed from: a */
        private final AlertController.C0074a f343a;

        /* renamed from: b */
        private final int f344b;

        public C0109a(@NonNull Context context) {
            this(context, AlertDialog.m38710a(context, 0));
        }

        public C0109a(@NonNull Context context, @StyleRes int i) {
            this.f343a = new AlertController.C0074a(new ContextThemeWrapper(context, AlertDialog.m38710a(context, i)));
            this.f344b = i;
        }

        @NonNull
        /* renamed from: a */
        public Context m38701a() {
            return this.f343a.f157a;
        }

        /* renamed from: a */
        public C0109a m38700a(@StringRes int i) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f162f = aVar.f157a.getText(i);
            return this;
        }

        /* renamed from: a */
        public C0109a m38684a(@Nullable CharSequence charSequence) {
            this.f343a.f162f = charSequence;
            return this;
        }

        /* renamed from: a */
        public C0109a m38689a(@Nullable View view) {
            this.f343a.f163g = view;
            return this;
        }

        /* renamed from: b */
        public C0109a m38677b(@StringRes int i) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f164h = aVar.f157a.getText(i);
            return this;
        }

        /* renamed from: b */
        public C0109a m38673b(@Nullable CharSequence charSequence) {
            this.f343a.f164h = charSequence;
            return this;
        }

        /* renamed from: c */
        public C0109a m38669c(@DrawableRes int i) {
            this.f343a.f159c = i;
            return this;
        }

        /* renamed from: a */
        public C0109a m38690a(@Nullable Drawable drawable) {
            this.f343a.f160d = drawable;
            return this;
        }

        /* renamed from: d */
        public C0109a m38664d(@AttrRes int i) {
            TypedValue typedValue = new TypedValue();
            this.f343a.f157a.getTheme().resolveAttribute(i, typedValue, true);
            this.f343a.f159c = typedValue.resourceId;
            return this;
        }

        /* renamed from: a */
        public C0109a m38698a(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f165i = aVar.f157a.getText(i);
            this.f343a.f167k = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0109a m38683a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f165i = charSequence;
            aVar.f167k = onClickListener;
            return this;
        }

        /* renamed from: b */
        public C0109a m38675b(Drawable drawable) {
            this.f343a.f166j = drawable;
            return this;
        }

        /* renamed from: b */
        public C0109a m38676b(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f168l = aVar.f157a.getText(i);
            this.f343a.f170n = onClickListener;
            return this;
        }

        /* renamed from: b */
        public C0109a m38672b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f168l = charSequence;
            aVar.f170n = onClickListener;
            return this;
        }

        /* renamed from: c */
        public C0109a m38667c(Drawable drawable) {
            this.f343a.f169m = drawable;
            return this;
        }

        /* renamed from: c */
        public C0109a m38668c(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f171o = aVar.f157a.getText(i);
            this.f343a.f173q = onClickListener;
            return this;
        }

        /* renamed from: c */
        public C0109a m38666c(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f171o = charSequence;
            aVar.f173q = onClickListener;
            return this;
        }

        /* renamed from: d */
        public C0109a m38662d(Drawable drawable) {
            this.f343a.f172p = drawable;
            return this;
        }

        /* renamed from: a */
        public C0109a m38682a(boolean z) {
            this.f343a.f174r = z;
            return this;
        }

        /* renamed from: a */
        public C0109a m38696a(DialogInterface.OnCancelListener onCancelListener) {
            this.f343a.f175s = onCancelListener;
            return this;
        }

        /* renamed from: a */
        public C0109a m38695a(DialogInterface.OnDismissListener onDismissListener) {
            this.f343a.f176t = onDismissListener;
            return this;
        }

        /* renamed from: a */
        public C0109a m38694a(DialogInterface.OnKeyListener onKeyListener) {
            this.f343a.f177u = onKeyListener;
            return this;
        }

        /* renamed from: d */
        public C0109a m38663d(@ArrayRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f178v = aVar.f157a.getResources().getTextArray(i);
            this.f343a.f180x = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0109a m38680a(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f178v = charSequenceArr;
            aVar.f180x = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0109a m38685a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f179w = listAdapter;
            aVar.f180x = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0109a m38692a(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f150K = cursor;
            aVar.f151L = str;
            aVar.f180x = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0109a m38697a(@ArrayRes int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f178v = aVar.f157a.getResources().getTextArray(i);
            AlertController.C0074a aVar2 = this.f343a;
            aVar2.f149J = onMultiChoiceClickListener;
            aVar2.f145F = zArr;
            aVar2.f146G = true;
            return this;
        }

        /* renamed from: a */
        public C0109a m38679a(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f178v = charSequenceArr;
            aVar.f149J = onMultiChoiceClickListener;
            aVar.f145F = zArr;
            aVar.f146G = true;
            return this;
        }

        /* renamed from: a */
        public C0109a m38691a(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f150K = cursor;
            aVar.f149J = onMultiChoiceClickListener;
            aVar.f152M = str;
            aVar.f151L = str2;
            aVar.f146G = true;
            return this;
        }

        /* renamed from: a */
        public C0109a m38699a(@ArrayRes int i, int i2, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f178v = aVar.f157a.getResources().getTextArray(i);
            AlertController.C0074a aVar2 = this.f343a;
            aVar2.f180x = onClickListener;
            aVar2.f148I = i2;
            aVar2.f147H = true;
            return this;
        }

        /* renamed from: a */
        public C0109a m38693a(Cursor cursor, int i, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f150K = cursor;
            aVar.f180x = onClickListener;
            aVar.f148I = i;
            aVar.f151L = str;
            aVar.f147H = true;
            return this;
        }

        /* renamed from: a */
        public C0109a m38681a(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f178v = charSequenceArr;
            aVar.f180x = onClickListener;
            aVar.f148I = i;
            aVar.f147H = true;
            return this;
        }

        /* renamed from: a */
        public C0109a m38686a(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f179w = listAdapter;
            aVar.f180x = onClickListener;
            aVar.f148I = i;
            aVar.f147H = true;
            return this;
        }

        /* renamed from: a */
        public C0109a m38687a(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.f343a.f154O = onItemSelectedListener;
            return this;
        }

        /* renamed from: e */
        public C0109a m38661e(int i) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f182z = null;
            aVar.f181y = i;
            aVar.f144E = false;
            return this;
        }

        /* renamed from: b */
        public C0109a m38674b(View view) {
            AlertController.C0074a aVar = this.f343a;
            aVar.f182z = view;
            aVar.f181y = 0;
            aVar.f144E = false;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        /* renamed from: a */
        public C0109a m38688a(View view, int i, int i2, int i3, int i4) {
            AlertController.C0074a aVar = this.f343a;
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
        public C0109a m38671b(boolean z) {
            this.f343a.f153N = z;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: c */
        public C0109a m38665c(boolean z) {
            this.f343a.f156Q = z;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public AlertDialog m38678b() {
            AlertDialog cVar = new AlertDialog(this.f343a.f157a, this.f344b);
            this.f343a.m38863a(cVar.f342a);
            cVar.setCancelable(this.f343a.f174r);
            if (this.f343a.f174r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f343a.f175s);
            cVar.setOnDismissListener(this.f343a.f176t);
            if (this.f343a.f177u != null) {
                cVar.setOnKeyListener(this.f343a.f177u);
            }
            return cVar;
        }

        /* renamed from: c */
        public AlertDialog m38670c() {
            AlertDialog b = m38678b();
            b.show();
            return b;
        }
    }
}
