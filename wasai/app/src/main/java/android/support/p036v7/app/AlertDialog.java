package android.support.p036v7.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p036v7.app.AlertController;
import android.support.p036v7.p037a.C0512a;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: android.support.v7.app.c */
/* loaded from: classes.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {

    /* renamed from: a */
    final AlertController f2776a = new AlertController(getContext(), this, getWindow());

    protected AlertDialog(Context context, int i) {
        super(context, m23346a(context, i));
    }

    /* renamed from: a */
    static int m23346a(Context context, int i) {
        if (((i >>> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0512a.C0513a.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.support.p036v7.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f2776a.m23376a(charSequence);
    }

    @Override // android.support.p036v7.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2776a.m23389a();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f2776a.m23387a(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f2776a.m23373b(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* compiled from: AlertDialog.java */
    /* renamed from: android.support.v7.app.c$a */
    /* loaded from: classes.dex */
    public static class C0541a {

        /* renamed from: a */
        private final AlertController.C0528a f2777a;

        /* renamed from: b */
        private final int f2778b;

        public C0541a(Context context) {
            this(context, AlertDialog.m23346a(context, 0));
        }

        public C0541a(Context context, int i) {
            this.f2777a = new AlertController.C0528a(new ContextThemeWrapper(context, AlertDialog.m23346a(context, i)));
            this.f2778b = i;
        }

        /* renamed from: a */
        public Context m23345a() {
            return this.f2777a.f2726a;
        }

        /* renamed from: a */
        public C0541a m23339a(CharSequence charSequence) {
            this.f2777a.f2731f = charSequence;
            return this;
        }

        /* renamed from: a */
        public C0541a m23341a(View view) {
            this.f2777a.f2732g = view;
            return this;
        }

        /* renamed from: b */
        public C0541a m23335b(CharSequence charSequence) {
            this.f2777a.f2733h = charSequence;
            return this;
        }

        /* renamed from: a */
        public C0541a m23342a(Drawable drawable) {
            this.f2777a.f2729d = drawable;
            return this;
        }

        /* renamed from: a */
        public C0541a m23344a(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0528a aVar = this.f2777a;
            aVar.f2734i = aVar.f2726a.getText(i);
            this.f2777a.f2736k = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0541a m23338a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0528a aVar = this.f2777a;
            aVar.f2734i = charSequence;
            aVar.f2736k = onClickListener;
            return this;
        }

        /* renamed from: a */
        public C0541a m23337a(boolean z) {
            this.f2777a.f2743r = z;
            return this;
        }

        /* renamed from: a */
        public C0541a m23343a(DialogInterface.OnKeyListener onKeyListener) {
            this.f2777a.f2746u = onKeyListener;
            return this;
        }

        /* renamed from: a */
        public C0541a m23340a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0528a aVar = this.f2777a;
            aVar.f2748w = listAdapter;
            aVar.f2749x = onClickListener;
            return this;
        }

        /* renamed from: b */
        public AlertDialog m23336b() {
            AlertDialog cVar = new AlertDialog(this.f2777a.f2726a, this.f2778b);
            this.f2777a.m23362a(cVar.f2776a);
            cVar.setCancelable(this.f2777a.f2743r);
            if (this.f2777a.f2743r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f2777a.f2744s);
            cVar.setOnDismissListener(this.f2777a.f2745t);
            if (this.f2777a.f2746u != null) {
                cVar.setOnKeyListener(this.f2777a.f2746u);
            }
            return cVar;
        }
    }
}
