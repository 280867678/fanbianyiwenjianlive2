package com.bumptech.glide.load.p142a;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.p142a.DataRewinder;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.a.m */
/* loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements DataRewinder<ParcelFileDescriptor> {

    /* renamed from: a */
    private final C2052b f13249a;

    @Override // com.bumptech.glide.load.p142a.DataRewinder
    /* renamed from: b */
    public void mo27917b() {
    }

    /* renamed from: c */
    public static boolean m28421c() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @RequiresApi(21)
    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f13249a = new C2052b(parcelFileDescriptor);
    }

    @NonNull
    @RequiresApi(21)
    /* renamed from: d */
    public ParcelFileDescriptor mo27918a() throws IOException {
        return this.f13249a.m28418a();
    }

    /* compiled from: ParcelFileDescriptorRewinder.java */
    @RequiresApi(21)
    /* renamed from: com.bumptech.glide.load.a.m$a */
    /* loaded from: classes.dex */
    public static final class C2051a implements DataRewinder.AbstractC2045a<ParcelFileDescriptor> {
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DataRewinder<ParcelFileDescriptor> mo27914a(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.p142a.DataRewinder.AbstractC2045a
        @NonNull
        /* renamed from: a */
        public Class<ParcelFileDescriptor> mo27915a() {
            return ParcelFileDescriptor.class;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ParcelFileDescriptorRewinder.java */
    @RequiresApi(21)
    /* renamed from: com.bumptech.glide.load.a.m$b */
    /* loaded from: classes.dex */
    public static final class C2052b {

        /* renamed from: a */
        private final ParcelFileDescriptor f13250a;

        C2052b(ParcelFileDescriptor parcelFileDescriptor) {
            this.f13250a = parcelFileDescriptor;
        }

        /* renamed from: a */
        ParcelFileDescriptor m28418a() throws IOException {
            try {
                Os.lseek(this.f13250a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f13250a;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }
}
