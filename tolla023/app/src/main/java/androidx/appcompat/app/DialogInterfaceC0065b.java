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
import p006b.p007a.C0871a;

/* renamed from: androidx.appcompat.app.b */
/* loaded from: classes.dex */
public class DialogInterfaceC0065b extends DialogC0093f implements DialogInterface {

    /* renamed from: c */
    final AlertController f227c = new AlertController(getContext(), this, getWindow());

    /* renamed from: androidx.appcompat.app.b$a */
    /* loaded from: classes.dex */
    public static class C0066a {

        /* renamed from: a */
        private final AlertController.C0053f f228a;

        /* renamed from: b */
        private final int f229b;

        public C0066a(Context context) {
            this(context, DialogInterfaceC0065b.m27466f(context, 0));
        }

        public C0066a(Context context, int i) {
            this.f228a = new AlertController.C0053f(new ContextThemeWrapper(context, DialogInterfaceC0065b.m27466f(context, i)));
            this.f229b = i;
        }

        /* renamed from: a */
        public C0066a m27464a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0053f c0053f = this.f228a;
            c0053f.f207w = listAdapter;
            c0053f.f208x = onClickListener;
            return this;
        }

        /* renamed from: b */
        public C0066a m27463b(boolean z) {
            this.f228a.f202r = z;
            return this;
        }

        /* renamed from: c */
        public C0066a m27462c(View view) {
            this.f228a.f191g = view;
            return this;
        }

        public DialogInterfaceC0065b create() {
            DialogInterfaceC0065b dialogInterfaceC0065b = new DialogInterfaceC0065b(this.f228a.f185a, this.f229b);
            this.f228a.m27487a(dialogInterfaceC0065b.f227c);
            dialogInterfaceC0065b.setCancelable(this.f228a.f202r);
            if (this.f228a.f202r) {
                dialogInterfaceC0065b.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0065b.setOnCancelListener(this.f228a.f203s);
            dialogInterfaceC0065b.setOnDismissListener(this.f228a.f204t);
            DialogInterface.OnKeyListener onKeyListener = this.f228a.f205u;
            if (onKeyListener != null) {
                dialogInterfaceC0065b.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0065b;
        }

        /* renamed from: d */
        public C0066a m27461d(Drawable drawable) {
            this.f228a.f188d = drawable;
            return this;
        }

        /* renamed from: e */
        public C0066a m27460e(CharSequence charSequence) {
            this.f228a.f192h = charSequence;
            return this;
        }

        /* renamed from: f */
        public C0066a m27459f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0053f c0053f = this.f228a;
            c0053f.f196l = charSequence;
            c0053f.f198n = onClickListener;
            return this;
        }

        /* renamed from: g */
        public C0066a m27458g(DialogInterface.OnCancelListener onCancelListener) {
            this.f228a.f203s = onCancelListener;
            return this;
        }

        public Context getContext() {
            return this.f228a.f185a;
        }

        /* renamed from: h */
        public C0066a m27457h(DialogInterface.OnKeyListener onKeyListener) {
            this.f228a.f205u = onKeyListener;
            return this;
        }

        /* renamed from: i */
        public C0066a m27456i(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0053f c0053f = this.f228a;
            c0053f.f193i = charSequence;
            c0053f.f195k = onClickListener;
            return this;
        }

        /* renamed from: j */
        public C0066a m27455j(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0053f c0053f = this.f228a;
            c0053f.f207w = listAdapter;
            c0053f.f208x = onClickListener;
            c0053f.f177I = i;
            c0053f.f176H = true;
            return this;
        }

        /* renamed from: k */
        public C0066a m27454k(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0053f c0053f = this.f228a;
            c0053f.f206v = charSequenceArr;
            c0053f.f208x = onClickListener;
            c0053f.f177I = i;
            c0053f.f176H = true;
            return this;
        }

        /* renamed from: l */
        public DialogInterfaceC0065b m27453l() {
            DialogInterfaceC0065b create = create();
            create.show();
            return create;
        }

        public C0066a setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0053f c0053f = this.f228a;
            c0053f.f196l = c0053f.f185a.getText(i);
            this.f228a.f198n = onClickListener;
            return this;
        }

        public C0066a setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0053f c0053f = this.f228a;
            c0053f.f193i = c0053f.f185a.getText(i);
            this.f228a.f195k = onClickListener;
            return this;
        }

        public C0066a setTitle(CharSequence charSequence) {
            this.f228a.f190f = charSequence;
            return this;
        }

        public C0066a setView(View view) {
            AlertController.C0053f c0053f = this.f228a;
            c0053f.f210z = view;
            c0053f.f209y = 0;
            c0053f.f173E = false;
            return this;
        }
    }

    protected DialogInterfaceC0065b(Context context, int i) {
        super(context, m27466f(context, i));
    }

    /* renamed from: f */
    static int m27466f(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0871a.f4231p, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: e */
    public ListView m27467e() {
        return this.f227c.m27511d();
    }

    /* renamed from: g */
    public void m27465g(CharSequence charSequence) {
        this.f227c.m27500o(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.DialogC0093f, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f227c.m27510e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f227c.m27508g(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f227c.m27507h(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.appcompat.app.DialogC0093f, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f227c.m27498q(charSequence);
    }
}
