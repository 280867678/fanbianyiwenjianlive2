package com.bumptech.glide.load.p135a;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.p135a.DataRewinder;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.a.m */
/* loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements DataRewinder<ParcelFileDescriptor> {

    /* renamed from: a */
    private final C1768b f11505a;

    @Override // com.bumptech.glide.load.p135a.DataRewinder
    /* renamed from: b */
    public void mo24784b() {
    }

    /* renamed from: c */
    public static boolean m25288c() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @RequiresApi(21)
    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f11505a = new C1768b(parcelFileDescriptor);
    }

    @NonNull
    @RequiresApi(21)
    /* renamed from: d */
    public ParcelFileDescriptor mo24785a() throws IOException {
        return this.f11505a.m25285a();
    }

    /* compiled from: ParcelFileDescriptorRewinder.java */
    @RequiresApi(21)
    /* renamed from: com.bumptech.glide.load.a.m$a */
    /* loaded from: classes.dex */
    public static final class C1767a implements DataRewinder.AbstractC1761a<ParcelFileDescriptor> {
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DataRewinder<ParcelFileDescriptor> mo24781a(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.p135a.DataRewinder.AbstractC1761a
        @NonNull
        /* renamed from: a */
        public Class<ParcelFileDescriptor> mo24782a() {
            return ParcelFileDescriptor.class;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ParcelFileDescriptorRewinder.java */
    @RequiresApi(21)
    /* renamed from: com.bumptech.glide.load.a.m$b */
    /* loaded from: classes.dex */
    public static final class C1768b {

        /* renamed from: a */
        private final ParcelFileDescriptor f11506a;

        C1768b(ParcelFileDescriptor parcelFileDescriptor) {
            this.f11506a = parcelFileDescriptor;
        }

        /* renamed from: a */
        ParcelFileDescriptor m25285a() throws IOException {
            try {
                Os.lseek(this.f11506a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f11506a;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }
}
