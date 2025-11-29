package com.slzhibo.library.p018ui.view.widget.matisse.internal.entity;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.slzhibo.library.R$string;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album */
/* loaded from: classes2.dex */
public class Album implements Parcelable {
    public static final Parcelable.Creator<Album> CREATOR = new C2918a();

    /* renamed from: f */
    public static final String f8874f = String.valueOf(-1);

    /* renamed from: b */
    public final String f8875b;

    /* renamed from: c */
    public final Uri f8876c;

    /* renamed from: d */
    public final String f8877d;

    /* renamed from: e */
    public long f8878e;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album$a */
    /* loaded from: classes2.dex */
    public static class C2918a implements Parcelable.Creator<Album> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @Nullable
        public Album createFromParcel(Parcel parcel) {
            return new Album(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Album[] newArray(int i) {
            return new Album[i];
        }
    }

    public /* synthetic */ Album(Parcel parcel, C2918a aVar) {
        this(parcel);
    }

    /* renamed from: a */
    public static Album m13804a(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("uri"));
        String string2 = cursor.getString(cursor.getColumnIndex("bucket_id"));
        if (string == null) {
            string = "";
        }
        return new Album(string2, Uri.parse(string), cursor.getString(cursor.getColumnIndex("bucket_display_name")), cursor.getLong(cursor.getColumnIndex("count")));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: n */
    public void m13803n() {
        this.f8878e++;
    }

    /* renamed from: o */
    public long m13802o() {
        return this.f8878e;
    }

    /* renamed from: p */
    public Uri m13801p() {
        return this.f8876c;
    }

    /* renamed from: q */
    public String m13800q() {
        return this.f8875b;
    }

    /* renamed from: r */
    public boolean m13799r() {
        return f8874f.equals(this.f8875b);
    }

    /* renamed from: s */
    public boolean m13798s() {
        return this.f8878e == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f8875b);
        parcel.writeParcelable(this.f8876c, 0);
        parcel.writeString(this.f8877d);
        parcel.writeLong(this.f8878e);
    }

    public Album(String str, Uri uri, String str2, long j) {
        this.f8875b = str;
        this.f8876c = uri;
        this.f8877d = str2;
        this.f8878e = j;
    }

    public Album(Parcel parcel) {
        this.f8875b = parcel.readString();
        this.f8876c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8877d = parcel.readString();
        this.f8878e = parcel.readLong();
    }

    /* renamed from: a */
    public String m13805a(Context context) {
        if (m13799r()) {
            return context.getString(R$string.fq_album_name_all);
        }
        return this.f8877d;
    }
}
