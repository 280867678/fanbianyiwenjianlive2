package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import p006b.p007a.C0845a;

/* renamed from: androidx.appcompat.app.b */
/* loaded from: classes.dex */
public class DialogInterfaceC0055b extends DialogC0083f implements DialogInterface {

    /* renamed from: c */
    final AlertController f227c = new AlertController(getContext(), this, getWindow());

    /* renamed from: androidx.appcompat.app.b$a */
    /* loaded from: classes.dex */
    public static class C0056a {

        /* renamed from: a */
        private final AlertController.C0043f f228a;

        /* renamed from: b */
        private final int f229b;

        public C0056a(Context context) {
            this(context, DialogInterfaceC0055b.m183f(context, 0));
        }

        public C0056a(Context context, int i) {
            this.f228a = new AlertController.C0043f(new ContextThemeWrapper(context, DialogInterfaceC0055b.m183f(context, i)));
            this.f229b = i;
        }

        /* renamed from: a */
        public C0056a mo255a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0043f c0043f = this.f228a;
            c0043f.f207w = listAdapter;
            c0043f.f208x = onClickListener;
            return this;
        }

        /* renamed from: b */
        public C0056a mo256b(boolean z) {
            this.f228a.f202r = z;
            return this;
        }

        /* renamed from: c */
        public C0056a mo257c(View view) {
            this.f228a.f191g = view;
            return this;
        }

        public DialogInterfaceC0055b create() {
            DialogInterfaceC0055b dialogInterfaceC0055b = new DialogInterfaceC0055b(this.f228a.f185a, this.f229b);
            this.f228a.mo173a(dialogInterfaceC0055b.f227c);
            dialogInterfaceC0055b.setCancelable(this.f228a.f202r);
            if (this.f228a.f202r) {
                dialogInterfaceC0055b.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0055b.setOnCancelListener(this.f228a.f203s);
            dialogInterfaceC0055b.setOnDismissListener(this.f228a.f204t);
            DialogInterface.OnKeyListener onKeyListener = this.f228a.f205u;
            if (onKeyListener != null) {
                dialogInterfaceC0055b.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0055b;
        }

        /* renamed from: d */
        public C0056a mo259d(Drawable drawable) {
            this.f228a.f188d = drawable;
            return this;
        }

        /* renamed from: e */
        public C0056a mo260e(CharSequence charSequence) {
            this.f228a.f192h = charSequence;
            return this;
        }

        /* renamed from: f */
        public C0056a mo261f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0043f c0043f = this.f228a;
            c0043f.f196l = charSequence;
            c0043f.f198n = onClickListener;
            return this;
        }

        /* renamed from: g */
        public C0056a mo262g(DialogInterface.OnCancelListener onCancelListener) {
            this.f228a.f203s = onCancelListener;
            return this;
        }

        public Context getContext() {
            return this.f228a.f185a;
        }

        /* renamed from: h */
        public C0056a mo264h(DialogInterface.OnKeyListener onKeyListener) {
            this.f228a.f205u = onKeyListener;
            return this;
        }

        /* renamed from: i */
        public C0056a mo265i(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0043f c0043f = this.f228a;
            c0043f.f193i = charSequence;
            c0043f.f195k = onClickListener;
            return this;
        }

        /* renamed from: j */
        public C0056a mo266j(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0043f c0043f = this.f228a;
            c0043f.f207w = listAdapter;
            c0043f.f208x = onClickListener;
            c0043f.f177I = i;
            c0043f.f176H = true;
            return this;
        }

        /* renamed from: k */
        public C0056a mo267k(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0043f c0043f = this.f228a;
            c0043f.f206v = charSequenceArr;
            c0043f.f208x = onClickListener;
            c0043f.f177I = i;
            c0043f.f176H = true;
            return this;
        }

        /* renamed from: l */
        public DialogInterfaceC0055b mo268l() {
            DialogInterfaceC0055b create = create();
            create.show();
            return create;
        }

        public C0056a setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0043f c0043f = this.f228a;
            c0043f.f196l = c0043f.f185a.getText(i);
            this.f228a.f198n = onClickListener;
            return this;
        }

        public C0056a setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0043f c0043f = this.f228a;
            c0043f.f193i = c0043f.f185a.getText(i);
            this.f228a.f195k = onClickListener;
            return this;
        }

        public C0056a setTitle(CharSequence charSequence) {
            this.f228a.f190f = charSequence;
            return this;
        }

        public C0056a setView(View view) {
            AlertController.C0043f c0043f = this.f228a;
            c0043f.f210z = view;
            c0043f.f209y = 0;
            c0043f.f173E = false;
            return this;
        }
    }

    protected DialogInterfaceC0055b(Context context, int i) {
        super(context, m183f(context, i));
    }

    /* renamed from: f */
    static int m183f(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0845a.f4240p, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: e */
    public ListView mo249e() {
        return this.f227c.mo153d();
    }

    /* renamed from: g */
    public void mo250g(CharSequence charSequence) {
        this.f227c.mo161o(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.DialogC0083f, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f227c.mo154e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f227c.mo155g(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f227c.mo156h(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.appcompat.app.DialogC0083f, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f227c.mo162q(charSequence);
    }
}
