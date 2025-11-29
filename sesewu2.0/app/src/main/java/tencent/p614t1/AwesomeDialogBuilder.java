package tencent.p614t1;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.Objects;
import tencent.p302j.AlertDialog;
import tencent.p703vs.C5964j;

/* renamed from: tencent.t1.f */
/* loaded from: classes.dex */
public abstract class AwesomeDialogBuilder<T> {

    /* renamed from: a */
    public Dialog f20439a;

    /* renamed from: b */
    public View f20440b;

    /* renamed from: c */
    public TextView f20441c;

    /* renamed from: d */
    public TextView f20442d;

    /* renamed from: e */
    public Context f20443e;

    public AwesomeDialogBuilder(Context context) {
        C5964j.m2153e(context, UContent.f3484Q);
        AlertDialog.C2499a aVar = new AlertDialog.C2499a(context);
        C5964j.m2153e(aVar, "dialogBuilder");
        View inflate = LayoutInflater.from(aVar.getContext()).inflate(mo3417b(), (ViewGroup) null);
        C5964j.m2154d(inflate, "from(dialogBuilder.context).inflate(layout, null)");
        this.f20440b = inflate;
        AlertDialog create = aVar.setView(inflate).create();
        C5964j.m2154d(create, "dialogBuilder.setView(dialogView).create()");
        this.f20439a = create;
        if (create.getWindow() != null) {
            Dialog dialog = this.f20439a;
            if (dialog != null) {
                Window window = dialog.getWindow();
                C5964j.m2155c(window);
                window.setBackgroundDrawable(new ColorDrawable(0));
                Dialog dialog2 = this.f20439a;
                if (dialog2 != null) {
                    Window window2 = dialog2.getWindow();
                    C5964j.m2155c(window2);
                    window2.requestFeature(1);
                } else {
                    C5964j.m2147k("dialog");
                    throw null;
                }
            } else {
                C5964j.m2147k("dialog");
                throw null;
            }
        }
        ImageView imageView = (ImageView) m3424a(R.id.dialog_icon);
        this.f20441c = (TextView) m3424a(R.id.dialog_title);
        TextView textView = (TextView) m3424a(R.id.dialog_message);
        this.f20442d = textView;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        RelativeLayout relativeLayout = (RelativeLayout) m3424a(R.id.colored_circle);
        this.f20443e = context;
    }

    /* renamed from: a */
    public final <ViewClass extends View> ViewClass m3424a(int i) {
        View view = this.f20440b;
        if (view != null) {
            ViewClass viewclass = (ViewClass) view.findViewById(i);
            Objects.requireNonNull(viewclass, "null cannot be cast to non-null type ViewClass of com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeDialogBuilder.findView");
            return viewclass;
        }
        C5964j.m2147k("dialogView");
        throw null;
    }

    /* renamed from: b */
    public abstract int mo3417b();

    /* renamed from: c */
    public final Dialog m3423c() {
        Dialog dialog;
        try {
            dialog = this.f20439a;
        } catch (Exception unused) {
            Log.d("[AwSDialog : dismiss]", " Erro ao remover diálogo (%s)");
        }
        if (dialog != null) {
            dialog.dismiss();
            Dialog dialog2 = this.f20439a;
            if (dialog2 != null) {
                dialog2.dismiss();
                Dialog dialog3 = this.f20439a;
                if (dialog3 != null) {
                    return dialog3;
                }
                C5964j.m2147k("dialog");
                throw null;
            }
            C5964j.m2147k("dialog");
            throw null;
        }
        C5964j.m2147k("dialog");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final T m3422d(boolean z) {
        Dialog dialog = this.f20439a;
        if (dialog != null) {
            dialog.setCancelable(z);
            return this;
        }
        C5964j.m2147k("dialog");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final T m3421e(CharSequence charSequence) {
        C5964j.m2153e(charSequence, "message");
        TextView textView = this.f20442d;
        if (textView != null) {
            textView.setText(charSequence);
            return this;
        }
        C5964j.m2147k("tvMessage");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final T m3420f(CharSequence charSequence) {
        C5964j.m2153e(charSequence, "title");
        TextView textView = this.f20441c;
        if (textView != null) {
            textView.setText(charSequence);
            return this;
        }
        C5964j.m2147k("tvTitle");
        throw null;
    }

    /* renamed from: g */
    public final Dialog m3419g() {
        try {
            Context context = this.f20443e;
            if (!(context instanceof Activity)) {
                Dialog dialog = this.f20439a;
                if (dialog != null) {
                    dialog.show();
                } else {
                    C5964j.m2147k("dialog");
                    throw null;
                }
            } else if (context == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
            } else if (!((Activity) context).isFinishing()) {
                Dialog dialog2 = this.f20439a;
                if (dialog2 != null) {
                    dialog2.show();
                } else {
                    C5964j.m2147k("dialog");
                    throw null;
                }
            }
        } catch (Exception unused) {
            Log.e("[AwSDialog:showAlert]", "Erro ao exibir alert");
        }
        Dialog dialog3 = this.f20439a;
        if (dialog3 != null) {
            return dialog3;
        }
        C5964j.m2147k("dialog");
        throw null;
    }
}
