package com.liulishuo.filedownloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.n0.h;

/* loaded from: classes2.dex */
public class FileDownloadTaskAtom implements Parcelable {
    public static final Parcelable.Creator<FileDownloadTaskAtom> CREATOR = new a();
    private String o0;
    private String p0;
    private long q0;
    private int r0;

    /* loaded from: classes2.dex */
    static class a implements Parcelable.Creator<FileDownloadTaskAtom> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileDownloadTaskAtom createFromParcel(Parcel parcel) {
            return new FileDownloadTaskAtom(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileDownloadTaskAtom[] newArray(int i) {
            return new FileDownloadTaskAtom[i];
        }
    }

    public FileDownloadTaskAtom(String str, String str2, long j) {
        b(str);
        a(str2);
        a(j);
    }

    public int a() {
        int i = this.r0;
        if (i != 0) {
            return i;
        }
        int c2 = h.c(d(), b());
        this.r0 = c2;
        return c2;
    }

    public void b(String str) {
        this.o0 = str;
    }

    public long c() {
        return this.q0;
    }

    public String d() {
        return this.o0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0);
        parcel.writeString(this.p0);
        parcel.writeLong(this.q0);
    }

    public String b() {
        return this.p0;
    }

    public void a(String str) {
        this.p0 = str;
    }

    public void a(long j) {
        this.q0 = j;
    }

    protected FileDownloadTaskAtom(Parcel parcel) {
        this.o0 = parcel.readString();
        this.p0 = parcel.readString();
        this.q0 = parcel.readLong();
    }
}
