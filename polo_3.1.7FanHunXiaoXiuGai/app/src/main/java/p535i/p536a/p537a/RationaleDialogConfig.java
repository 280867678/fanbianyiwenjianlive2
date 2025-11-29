package p535i.p536a.p537a;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.StyleRes;
import android.support.p004v7.app.AlertDialog;

/* renamed from: i.a.a.d */
/* loaded from: classes2.dex */
public class RationaleDialogConfig {

    /* renamed from: a */
    public String f21108a;

    /* renamed from: b */
    public String f21109b;

    /* renamed from: c */
    public int f21110c;

    /* renamed from: d */
    public int f21111d;

    /* renamed from: e */
    public String f21112e;

    /* renamed from: f */
    public String[] f21113f;

    public RationaleDialogConfig(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String[] strArr) {
        this.f21108a = str;
        this.f21109b = str2;
        this.f21112e = str3;
        this.f21110c = i;
        this.f21111d = i2;
        this.f21113f = strArr;
    }

    /* renamed from: a */
    public Bundle m147a() {
        Bundle bundle = new Bundle();
        bundle.putString("positiveButton", this.f21108a);
        bundle.putString("negativeButton", this.f21109b);
        bundle.putString("rationaleMsg", this.f21112e);
        bundle.putInt("theme", this.f21110c);
        bundle.putInt("requestCode", this.f21111d);
        bundle.putStringArray("permissions", this.f21113f);
        return bundle;
    }

    /* renamed from: b */
    public AlertDialog m145b(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder;
        int i = this.f21110c;
        if (i > 0) {
            builder = new AlertDialog.Builder(context, i);
        } else {
            builder = new AlertDialog.Builder(context);
        }
        return builder.setCancelable(false).setPositiveButton(this.f21108a, onClickListener).setNegativeButton(this.f21109b, onClickListener).setMessage(this.f21112e).create();
    }

    public RationaleDialogConfig(Bundle bundle) {
        this.f21108a = bundle.getString("positiveButton");
        this.f21109b = bundle.getString("negativeButton");
        this.f21112e = bundle.getString("rationaleMsg");
        this.f21110c = bundle.getInt("theme");
        this.f21111d = bundle.getInt("requestCode");
        this.f21113f = bundle.getStringArray("permissions");
    }

    /* renamed from: a */
    public android.app.AlertDialog m146a(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder;
        int i = this.f21110c;
        if (i > 0) {
            builder = new AlertDialog.Builder(context, i);
        } else {
            builder = new AlertDialog.Builder(context);
        }
        return builder.setCancelable(false).setPositiveButton(this.f21108a, onClickListener).setNegativeButton(this.f21109b, onClickListener).setMessage(this.f21112e).create();
    }
}
