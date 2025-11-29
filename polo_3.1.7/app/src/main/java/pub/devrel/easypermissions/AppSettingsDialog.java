package pub.devrel.easypermissions;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.RestrictTo;
import android.support.annotation.StyleRes;
import android.support.v4.app.Fragment;
import android.support.v7.app.AlertDialog;

/* loaded from: classes2.dex */
public class AppSettingsDialog implements Parcelable {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final Parcelable.Creator<AppSettingsDialog> CREATOR = new a();
    @StyleRes

    /* renamed from: b  reason: collision with root package name */
    public final int f14971b;

    /* renamed from: c  reason: collision with root package name */
    public final String f14972c;

    /* renamed from: d  reason: collision with root package name */
    public final String f14973d;

    /* renamed from: e  reason: collision with root package name */
    public final String f14974e;

    /* renamed from: f  reason: collision with root package name */
    public final String f14975f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14976g;

    /* renamed from: h  reason: collision with root package name */
    public final int f14977h;

    /* renamed from: i  reason: collision with root package name */
    public Context f14978i;

    /* loaded from: classes2.dex */
    public static class a implements Parcelable.Creator<AppSettingsDialog> {
        @Override // android.os.Parcelable.Creator
        public AppSettingsDialog createFromParcel(Parcel parcel) {
            return new AppSettingsDialog(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public AppSettingsDialog[] newArray(int i2) {
            return new AppSettingsDialog[i2];
        }
    }

    public /* synthetic */ AppSettingsDialog(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static AppSettingsDialog a(Intent intent, Activity activity) {
        AppSettingsDialog appSettingsDialog = (AppSettingsDialog) intent.getParcelableExtra("extra_app_settings");
        appSettingsDialog.a(activity);
        return appSettingsDialog;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int n() {
        return this.f14977h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i2) {
        parcel.writeInt(this.f14971b);
        parcel.writeString(this.f14972c);
        parcel.writeString(this.f14973d);
        parcel.writeString(this.f14974e);
        parcel.writeString(this.f14975f);
        parcel.writeInt(this.f14976g);
        parcel.writeInt(this.f14977h);
    }

    public AppSettingsDialog(Parcel parcel) {
        this.f14971b = parcel.readInt();
        this.f14972c = parcel.readString();
        this.f14973d = parcel.readString();
        this.f14974e = parcel.readString();
        this.f14975f = parcel.readString();
        this.f14976g = parcel.readInt();
        this.f14977h = parcel.readInt();
    }

    public final void a(Object obj) {
        if (obj instanceof Activity) {
            this.f14978i = (Activity) obj;
        } else if (obj instanceof Fragment) {
            this.f14978i = ((Fragment) obj).getContext();
        } else {
            throw new IllegalStateException("Unknown object: " + obj);
        }
    }

    public AlertDialog a(DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        AlertDialog.Builder builder;
        int i2 = this.f14971b;
        if (i2 > 0) {
            builder = new AlertDialog.Builder(this.f14978i, i2);
        } else {
            builder = new AlertDialog.Builder(this.f14978i);
        }
        return builder.setCancelable(false).setTitle(this.f14973d).setMessage(this.f14972c).setPositiveButton(this.f14974e, onClickListener).setNegativeButton(this.f14975f, onClickListener2).show();
    }
}
