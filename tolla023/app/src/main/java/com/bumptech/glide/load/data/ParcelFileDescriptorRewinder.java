package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.bumptech.glide.load.data.AbstractC3578e;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements AbstractC3578e<ParcelFileDescriptor> {

    /* renamed from: a */
    private final InternalRewinder f14208a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class InternalRewinder {

        /* renamed from: a */
        private final ParcelFileDescriptor f14209a;

        InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f14209a = parcelFileDescriptor;
        }

        ParcelFileDescriptor rewind() {
            try {
                Os.lseek(this.f14209a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f14209a;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    /* loaded from: classes.dex */
    public static final class C3572a implements AbstractC3578e.AbstractC3579a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.AbstractC3578e.AbstractC3579a
        /* renamed from: a */
        public Class<ParcelFileDescriptor> mo14330a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3578e.AbstractC3579a
        /* renamed from: c */
        public AbstractC3578e<ParcelFileDescriptor> mo14329b(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f14208a = new InternalRewinder(parcelFileDescriptor);
    }

    /* renamed from: c */
    public static boolean m14904c() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3578e
    /* renamed from: b */
    public void mo14332b() {
    }

    @Override // com.bumptech.glide.load.data.AbstractC3578e
    /* renamed from: d */
    public ParcelFileDescriptor mo14333a() {
        return this.f14208a.rewind();
    }
}
