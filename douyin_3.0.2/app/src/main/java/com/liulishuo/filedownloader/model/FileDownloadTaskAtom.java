package com.liulishuo.filedownloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;

/* loaded from: classes2.dex */
public class FileDownloadTaskAtom implements Parcelable {
    public static final Parcelable.Creator<FileDownloadTaskAtom> CREATOR = new Parcelable.Creator<FileDownloadTaskAtom>() { // from class: com.liulishuo.filedownloader.model.FileDownloadTaskAtom.1
        /* renamed from: a */
        public FileDownloadTaskAtom createFromParcel(Parcel parcel) {
            return new FileDownloadTaskAtom(parcel);
        }

        /* renamed from: a */
        public FileDownloadTaskAtom[] newArray(int i) {
            return new FileDownloadTaskAtom[i];
        }
    };

    /* renamed from: a */
    private String f25380a;

    /* renamed from: b */
    private String f25381b;

    /* renamed from: c */
    private long f25382c;

    /* renamed from: d */
    private int f25383d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FileDownloadTaskAtom(String str, String str2, long j) {
        m11152a(str);
        m11150b(str2);
        m11153a(j);
    }

    /* renamed from: a */
    public int m11154a() {
        int i = this.f25383d;
        if (i != 0) {
            return i;
        }
        int b = FileDownloadUtils.m11296b(m11151b(), m11149c());
        this.f25383d = b;
        return b;
    }

    /* renamed from: b */
    public String m11151b() {
        return this.f25380a;
    }

    /* renamed from: a */
    public void m11152a(String str) {
        this.f25380a = str;
    }

    /* renamed from: c */
    public String m11149c() {
        return this.f25381b;
    }

    /* renamed from: b */
    public void m11150b(String str) {
        this.f25381b = str;
    }

    /* renamed from: d */
    public long m11148d() {
        return this.f25382c;
    }

    /* renamed from: a */
    public void m11153a(long j) {
        this.f25382c = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f25380a);
        parcel.writeString(this.f25381b);
        parcel.writeLong(this.f25382c);
    }

    protected FileDownloadTaskAtom(Parcel parcel) {
        this.f25380a = parcel.readString();
        this.f25381b = parcel.readString();
        this.f25382c = parcel.readLong();
    }
}
