package com.liulishuo.filedownloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class FileDownloadHeader implements Parcelable {
    public static final Parcelable.Creator<FileDownloadHeader> CREATOR = new a();
    private HashMap<String, List<String>> o0;

    /* loaded from: classes2.dex */
    static class a implements Parcelable.Creator<FileDownloadHeader> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileDownloadHeader createFromParcel(Parcel parcel) {
            return new FileDownloadHeader(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileDownloadHeader[] newArray(int i) {
            return new FileDownloadHeader[i];
        }
    }

    public FileDownloadHeader() {
    }

    public void a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        } else if (str2 != null) {
            if (this.o0 == null) {
                this.o0 = new HashMap<>();
            }
            List<String> list = this.o0.get(str);
            if (list == null) {
                list = new ArrayList<>();
                this.o0.put(str, list);
            }
            if (!list.contains(str2)) {
                list.add(str2);
            }
        } else {
            throw new NullPointerException("value == null");
        }
    }

    public void b(String str) {
        HashMap<String, List<String>> hashMap = this.o0;
        if (hashMap != null) {
            hashMap.remove(str);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.o0.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.o0);
    }

    protected FileDownloadHeader(Parcel parcel) {
        this.o0 = parcel.readHashMap(String.class.getClassLoader());
    }

    public void a(String str) {
        String[] split = str.split(":");
        a(split[0].trim(), split[1].trim());
    }

    public HashMap<String, List<String>> a() {
        return this.o0;
    }
}
