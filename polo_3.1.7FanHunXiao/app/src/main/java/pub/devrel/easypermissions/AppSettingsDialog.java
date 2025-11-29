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
import android.support.p001v4.app.Fragment;
import android.support.p004v7.app.AlertDialog;

/* loaded from: classes2.dex */
public class AppSettingsDialog implements Parcelable {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final Parcelable.Creator<AppSettingsDialog> CREATOR = new C6417a();
    @StyleRes

    /* renamed from: b */
    public final int f21334b;

    /* renamed from: c */
    public final String f21335c;

    /* renamed from: d */
    public final String f21336d;

    /* renamed from: e */
    public final String f21337e;

    /* renamed from: f */
    public final String f21338f;

    /* renamed from: g */
    public final int f21339g;

    /* renamed from: h */
    public final int f21340h;

    /* renamed from: i */
    public Context f21341i;

    /* renamed from: pub.devrel.easypermissions.AppSettingsDialog$a */
    /* loaded from: classes2.dex */
    public static class C6417a implements Parcelable.Creator<AppSettingsDialog> {
        @Override // android.os.Parcelable.Creator
        public AppSettingsDialog createFromParcel(Parcel parcel) {
            return new AppSettingsDialog(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public AppSettingsDialog[] newArray(int i) {
            return new AppSettingsDialog[i];
        }
    }

    public /* synthetic */ AppSettingsDialog(Parcel parcel, C6417a aVar) {
        this(parcel);
    }

    /* renamed from: a */
    public static AppSettingsDialog m33a(Intent intent, Activity activity) {
        AppSettingsDialog appSettingsDialog = (AppSettingsDialog) intent.getParcelableExtra("extra_app_settings");
        appSettingsDialog.m32a(activity);
        return appSettingsDialog;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: n */
    public int m31n() {
        return this.f21340h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeInt(this.f21334b);
        parcel.writeString(this.f21335c);
        parcel.writeString(this.f21336d);
        parcel.writeString(this.f21337e);
        parcel.writeString(this.f21338f);
        parcel.writeInt(this.f21339g);
        parcel.writeInt(this.f21340h);
    }

    public AppSettingsDialog(Parcel parcel) {
        this.f21334b = parcel.readInt();
        this.f21335c = parcel.readString();
        this.f21336d = parcel.readString();
        this.f21337e = parcel.readString();
        this.f21338f = parcel.readString();
        this.f21339g = parcel.readInt();
        this.f21340h = parcel.readInt();
    }

    /* renamed from: a */
    public final void m32a(Object obj) {
        if (obj instanceof Activity) {
            this.f21341i = (Activity) obj;
        } else if (obj instanceof Fragment) {
            this.f21341i = ((Fragment) obj).getContext();
        } else {
            throw new IllegalStateException("Unknown object: " + obj);
        }
    }

    /* renamed from: a */
    public AlertDialog m34a(DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        AlertDialog.Builder builder;
        int i = this.f21334b;
        if (i > 0) {
            builder = new AlertDialog.Builder(this.f21341i, i);
        } else {
            builder = new AlertDialog.Builder(this.f21341i);
        }
        return builder.setCancelable(false).setTitle(this.f21336d).setMessage(this.f21335c).setPositiveButton(this.f21337e, onClickListener).setNegativeButton(this.f21338f, onClickListener2).show();
    }
}
