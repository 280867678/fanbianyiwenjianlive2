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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0072R;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {

    /* renamed from: c */
    public final AlertController f233c = new AlertController(getContext(), this, getWindow());

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a */
        public final AlertController.AlertParams f234a;

        /* renamed from: b */
        public final int f235b;

        public Builder(@NonNull Context context) {
            this(context, AlertDialog.m42685b(context, 0));
        }

        /* renamed from: a */
        public Builder mo20872a(@Nullable View view) {
            this.f234a.f202g = view;
            return this;
        }

        @NonNull
        public AlertDialog create() {
            AlertDialog alertDialog = new AlertDialog(this.f234a.f196a, this.f235b);
            this.f234a.m42690a(alertDialog.f233c);
            alertDialog.setCancelable(this.f234a.f213r);
            if (this.f234a.f213r) {
                alertDialog.setCanceledOnTouchOutside(true);
            }
            alertDialog.setOnCancelListener(this.f234a.f214s);
            alertDialog.setOnDismissListener(this.f234a.f215t);
            DialogInterface.OnKeyListener onKeyListener = this.f234a.f216u;
            if (onKeyListener != null) {
                alertDialog.setOnKeyListener(onKeyListener);
            }
            return alertDialog;
        }

        @NonNull
        public Context getContext() {
            return this.f234a.f196a;
        }

        public Builder setNegativeButton(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f234a;
            alertParams.f207l = alertParams.f196a.getText(i);
            this.f234a.f209n = onClickListener;
            return this;
        }

        public Builder setPositiveButton(@StringRes int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f234a;
            alertParams.f204i = alertParams.f196a.getText(i);
            this.f234a.f206k = onClickListener;
            return this;
        }

        public Builder setTitle(@Nullable CharSequence charSequence) {
            this.f234a.f201f = charSequence;
            return this;
        }

        public Builder setView(View view) {
            AlertController.AlertParams alertParams = this.f234a;
            alertParams.f221z = view;
            alertParams.f220y = 0;
            alertParams.f184E = false;
            return this;
        }

        public Builder(@NonNull Context context, @StyleRes int i) {
            this.f234a = new AlertController.AlertParams(new ContextThemeWrapper(context, AlertDialog.m42685b(context, i)));
            this.f235b = i;
        }

        /* renamed from: a */
        public Builder mo20869a(@Nullable CharSequence charSequence) {
            this.f234a.f203h = charSequence;
            return this;
        }

        /* renamed from: a */
        public Builder mo20873a(@Nullable Drawable drawable) {
            this.f234a.f199d = drawable;
            return this;
        }

        /* renamed from: a */
        public Builder mo20874a(DialogInterface.OnKeyListener onKeyListener) {
            this.f234a.f216u = onKeyListener;
            return this;
        }

        /* renamed from: a */
        public Builder mo20870a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f234a;
            alertParams.f218w = listAdapter;
            alertParams.f219x = onClickListener;
            return this;
        }

        /* renamed from: a */
        public Builder mo20871a(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f234a;
            alertParams.f218w = listAdapter;
            alertParams.f219x = onClickListener;
            alertParams.f188I = i;
            alertParams.f187H = true;
            return this;
        }

        /* renamed from: a */
        public AlertDialog m42684a() {
            AlertDialog create = create();
            create.show();
            return create;
        }
    }

    public AlertDialog(@NonNull Context context, @StyleRes int i) {
        super(context, m42685b(context, i));
    }

    /* renamed from: b */
    public static int m42685b(@NonNull Context context, @StyleRes int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C0072R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f233c.m42702b();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f233c.m42714a(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f233c.m42700b(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f233c.m42697b(charSequence);
    }

    /* renamed from: b */
    public ListView m42686b() {
        return this.f233c.m42716a();
    }
}
