package com.liulishuo.filedownloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;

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
    private String f27564a;

    /* renamed from: b */
    private String f27565b;

    /* renamed from: c */
    private long f27566c;

    /* renamed from: d */
    private int f27567d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FileDownloadTaskAtom(String str, String str2, long j) {
        m13554a(str);
        m13552b(str2);
        m13555a(j);
    }

    /* renamed from: a */
    public int m13556a() {
        int i = this.f27567d;
        if (i != 0) {
            return i;
        }
        int b = FileDownloadUtils.m13698b(m13553b(), m13551c());
        this.f27567d = b;
        return b;
    }

    /* renamed from: b */
    public String m13553b() {
        return this.f27564a;
    }

    /* renamed from: a */
    public void m13554a(String str) {
        this.f27564a = str;
    }

    /* renamed from: c */
    public String m13551c() {
        return this.f27565b;
    }

    /* renamed from: b */
    public void m13552b(String str) {
        this.f27565b = str;
    }

    /* renamed from: d */
    public long m13550d() {
        return this.f27566c;
    }

    /* renamed from: a */
    public void m13555a(long j) {
        this.f27566c = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f27564a);
        parcel.writeString(this.f27565b);
        parcel.writeLong(this.f27566c);
    }

    protected FileDownloadTaskAtom(Parcel parcel) {
        this.f27564a = parcel.readString();
        this.f27565b = parcel.readString();
        this.f27566c = parcel.readLong();
    }
}
