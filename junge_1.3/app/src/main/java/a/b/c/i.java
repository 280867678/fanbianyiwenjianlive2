package a.b.c;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class i extends s implements DialogInterface {

    /* renamed from: d  reason: collision with root package name */
    public final AlertController f39d = new AlertController(getContext(), this, getWindow());

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final AlertController.b f40a;

        /* renamed from: b  reason: collision with root package name */
        public final int f41b;

        public a(Context context) {
            int c2 = i.c(context, 0);
            this.f40a = new AlertController.b(new ContextThemeWrapper(context, i.c(context, c2)));
            this.f41b = c2;
        }

        public i a() {
            i iVar = new i(this.f40a.f1571a, this.f41b);
            AlertController.b bVar = this.f40a;
            AlertController alertController = iVar.f39d;
            View view = bVar.f1575e;
            if (view != null) {
                alertController.G = view;
            } else {
                CharSequence charSequence = bVar.f1574d;
                if (charSequence != null) {
                    alertController.f1565e = charSequence;
                    TextView textView = alertController.E;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f1573c;
                if (drawable != null) {
                    alertController.C = drawable;
                    alertController.B = 0;
                    ImageView imageView = alertController.D;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.D.setImageDrawable(drawable);
                    }
                }
            }
            CharSequence charSequence2 = bVar.f1576f;
            if (charSequence2 != null) {
                alertController.f1566f = charSequence2;
                TextView textView2 = alertController.F;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.f1577g;
            if (charSequence3 != null) {
                alertController.e(-1, charSequence3, bVar.h, null, null);
            }
            CharSequence charSequence4 = bVar.i;
            if (charSequence4 != null) {
                alertController.e(-2, charSequence4, bVar.j, null, null);
            }
            if (bVar.m != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f1572b.inflate(alertController.L, (ViewGroup) null);
                int i = bVar.o ? alertController.N : alertController.O;
                ListAdapter listAdapter = bVar.m;
                if (listAdapter == null) {
                    listAdapter = new AlertController.d(bVar.f1571a, i, 16908308, null);
                }
                alertController.H = listAdapter;
                alertController.I = bVar.p;
                if (bVar.n != null) {
                    recycleListView.setOnItemClickListener(new h(bVar, alertController));
                }
                if (bVar.o) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.f1567g = recycleListView;
            }
            iVar.setCancelable(this.f40a.k);
            if (this.f40a.k) {
                iVar.setCanceledOnTouchOutside(true);
            }
            this.f40a.getClass();
            iVar.setOnCancelListener(null);
            this.f40a.getClass();
            iVar.setOnDismissListener(null);
            DialogInterface.OnKeyListener onKeyListener = this.f40a.l;
            if (onKeyListener != null) {
                iVar.setOnKeyListener(onKeyListener);
            }
            return iVar;
        }
    }

    public i(Context context, int i) {
        super(context, c(context, i));
    }

    public static int c(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x02e4, code lost:
        if (r3 != null) goto L_0x02f0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02ee, code lost:
        if (r3 != null) goto L_0x02f0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02f0, code lost:
        r3.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0353, code lost:
        if (r7 != null) goto L_0x03a7;
     */
    @Override // a.b.c.s, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.c.i.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f39d.A;
        if (nestedScrollView != null && nestedScrollView.l(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f39d.A;
        if (nestedScrollView != null && nestedScrollView.l(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // a.b.c.s, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f39d;
        alertController.f1565e = charSequence;
        TextView textView = alertController.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
