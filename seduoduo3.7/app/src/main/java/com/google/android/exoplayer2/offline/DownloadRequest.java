package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new Parcelable.Creator<DownloadRequest>() { // from class: com.google.android.exoplayer2.offline.DownloadRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadRequest[] newArray(int i) {
            return new DownloadRequest[i];
        }
    };

    /* renamed from: a */
    public final String f16411a;

    /* renamed from: b */
    public final Uri f16412b;
    @Nullable

    /* renamed from: c */
    public final String f16413c;

    /* renamed from: d */
    public final List<StreamKey> f16414d;
    @Nullable

    /* renamed from: e */
    public final byte[] f16415e;
    @Nullable

    /* renamed from: f */
    public final String f16416f;

    /* renamed from: g */
    public final byte[] f16417g;

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a */
        public final String f16418a;

        /* renamed from: b */
        public final Uri f16419b;
        @Nullable

        /* renamed from: c */
        public String f16420c;
        @Nullable

        /* renamed from: d */
        public List<StreamKey> f16421d;
        @Nullable

        /* renamed from: e */
        public byte[] f16422e;
        @Nullable

        /* renamed from: f */
        public String f16423f;
        @Nullable

        /* renamed from: g */
        public byte[] f16424g;

        public Builder(String str, Uri uri) {
            this.f16418a = str;
            this.f16419b = uri;
        }

        /* renamed from: a */
        public Builder m28360a(@Nullable List<StreamKey> list) {
            this.f16421d = list;
            return this;
        }

        /* renamed from: b */
        public Builder m28358b(@Nullable String str) {
            this.f16420c = str;
            return this;
        }

        /* renamed from: a */
        public Builder m28361a(@Nullable String str) {
            this.f16423f = str;
            return this;
        }

        /* renamed from: b */
        public Builder m28357b(@Nullable byte[] bArr) {
            this.f16422e = bArr;
            return this;
        }

        /* renamed from: a */
        public Builder m28359a(@Nullable byte[] bArr) {
            this.f16424g = bArr;
            return this;
        }

        /* renamed from: a */
        public DownloadRequest m28362a() {
            String str = this.f16418a;
            Uri uri = this.f16419b;
            String str2 = this.f16420c;
            List list = this.f16421d;
            if (list == null) {
                list = ImmutableList.m18412o();
            }
            return new DownloadRequest(str, uri, str2, list, this.f16422e, this.f16423f, this.f16424g);
        }
    }

    /* loaded from: classes.dex */
    public static class UnsupportedRequestException extends IOException {
    }

    /* renamed from: a */
    public DownloadRequest m28363a(DownloadRequest downloadRequest) {
        List list;
        Assertions.m25714a(this.f16411a.equals(downloadRequest.f16411a));
        if (this.f16414d.isEmpty() || downloadRequest.f16414d.isEmpty()) {
            list = Collections.emptyList();
        } else {
            list = new ArrayList(this.f16414d);
            for (int i = 0; i < downloadRequest.f16414d.size(); i++) {
                StreamKey streamKey = downloadRequest.f16414d.get(i);
                if (!list.contains(streamKey)) {
                    list.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.f16411a, downloadRequest.f16412b, downloadRequest.f16413c, list, downloadRequest.f16415e, downloadRequest.f16416f, downloadRequest.f16417g);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f16411a.equals(downloadRequest.f16411a) && this.f16412b.equals(downloadRequest.f16412b) && Util.m25334a((Object) this.f16413c, (Object) downloadRequest.f16413c) && this.f16414d.equals(downloadRequest.f16414d) && Arrays.equals(this.f16415e, downloadRequest.f16415e) && Util.m25334a((Object) this.f16416f, (Object) downloadRequest.f16416f) && Arrays.equals(this.f16417g, downloadRequest.f16417g);
    }

    public final int hashCode() {
        int hashCode = ((this.f16411a.hashCode() * 31 * 31) + this.f16412b.hashCode()) * 31;
        String str = this.f16413c;
        int i = 0;
        int hashCode2 = (((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f16414d.hashCode()) * 31) + Arrays.hashCode(this.f16415e)) * 31;
        String str2 = this.f16416f;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((hashCode2 + i) * 31) + Arrays.hashCode(this.f16417g);
    }

    public String toString() {
        String str = this.f16413c;
        String str2 = this.f16411a;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16411a);
        parcel.writeString(this.f16412b.toString());
        parcel.writeString(this.f16413c);
        parcel.writeInt(this.f16414d.size());
        for (int i2 = 0; i2 < this.f16414d.size(); i2++) {
            parcel.writeParcelable(this.f16414d.get(i2), 0);
        }
        parcel.writeByteArray(this.f16415e);
        parcel.writeString(this.f16416f);
        parcel.writeByteArray(this.f16417g);
    }

    public DownloadRequest(String str, Uri uri, @Nullable String str2, List<StreamKey> list, @Nullable byte[] bArr, @Nullable String str3, @Nullable byte[] bArr2) {
        int b = Util.m25299b(uri, str2);
        boolean z = true;
        if (b == 0 || b == 2 || b == 1) {
            z = str3 != null ? false : z;
            StringBuilder sb = new StringBuilder(49);
            sb.append("customCacheKey must be null for type: ");
            sb.append(b);
            Assertions.m25713a(z, sb.toString());
        }
        this.f16411a = str;
        this.f16412b = uri;
        this.f16413c = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f16414d = Collections.unmodifiableList(arrayList);
        this.f16415e = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f16416f = str3;
        this.f16417g = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : Util.f19582f;
    }

    public DownloadRequest(Parcel parcel) {
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16411a = readString;
        String readString2 = parcel.readString();
        Util.m25335a(readString2);
        this.f16412b = Uri.parse(readString2);
        this.f16413c = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f16414d = Collections.unmodifiableList(arrayList);
        this.f16415e = parcel.createByteArray();
        this.f16416f = parcel.readString();
        byte[] createByteArray = parcel.createByteArray();
        Util.m25335a(createByteArray);
        this.f16417g = createByteArray;
    }
}
