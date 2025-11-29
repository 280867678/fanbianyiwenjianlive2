package i.a.a;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.StyleRes;
import android.support.v7.app.AlertDialog;

/* compiled from: RationaleDialogConfig.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public String f14808a;

    /* renamed from: b  reason: collision with root package name */
    public String f14809b;

    /* renamed from: c  reason: collision with root package name */
    public int f14810c;

    /* renamed from: d  reason: collision with root package name */
    public int f14811d;

    /* renamed from: e  reason: collision with root package name */
    public String f14812e;

    /* renamed from: f  reason: collision with root package name */
    public String[] f14813f;

    public d(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i2, int i3, @NonNull String[] strArr) {
        this.f14808a = str;
        this.f14809b = str2;
        this.f14812e = str3;
        this.f14810c = i2;
        this.f14811d = i3;
        this.f14813f = strArr;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("positiveButton", this.f14808a);
        bundle.putString("negativeButton", this.f14809b);
        bundle.putString("rationaleMsg", this.f14812e);
        bundle.putInt("theme", this.f14810c);
        bundle.putInt("requestCode", this.f14811d);
        bundle.putStringArray("permissions", this.f14813f);
        return bundle;
    }

    public AlertDialog b(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder;
        int i2 = this.f14810c;
        if (i2 > 0) {
            builder = new AlertDialog.Builder(context, i2);
        } else {
            builder = new AlertDialog.Builder(context);
        }
        return builder.setCancelable(false).setPositiveButton(this.f14808a, onClickListener).setNegativeButton(this.f14809b, onClickListener).setMessage(this.f14812e).create();
    }

    public d(Bundle bundle) {
        this.f14808a = bundle.getString("positiveButton");
        this.f14809b = bundle.getString("negativeButton");
        this.f14812e = bundle.getString("rationaleMsg");
        this.f14810c = bundle.getInt("theme");
        this.f14811d = bundle.getInt("requestCode");
        this.f14813f = bundle.getStringArray("permissions");
    }

    public android.app.AlertDialog a(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder;
        int i2 = this.f14810c;
        if (i2 > 0) {
            builder = new AlertDialog.Builder(context, i2);
        } else {
            builder = new AlertDialog.Builder(context);
        }
        return builder.setCancelable(false).setPositiveButton(this.f14808a, onClickListener).setNegativeButton(this.f14809b, onClickListener).setMessage(this.f14812e).create();
    }
}
