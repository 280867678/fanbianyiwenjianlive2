package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.bumptech.glide.load.data.AbstractC3505e;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements AbstractC3505e<ParcelFileDescriptor> {

    /* renamed from: a */
    private final InternalRewinder f14035a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class InternalRewinder {

        /* renamed from: a */
        private final ParcelFileDescriptor f14036a;

        InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f14036a = parcelFileDescriptor;
        }

        ParcelFileDescriptor rewind() {
            try {
                Os.lseek(this.f14036a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f14036a;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    /* loaded from: classes.dex */
    public static final class C3499a implements AbstractC3505e.AbstractC3506a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.AbstractC3505e.AbstractC3506a
        /* renamed from: a */
        public Class<ParcelFileDescriptor> mo13419a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3505e.AbstractC3506a
        /* renamed from: c */
        public AbstractC3505e<ParcelFileDescriptor> mo13418b(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f14035a = new InternalRewinder(parcelFileDescriptor);
    }

    /* renamed from: c */
    public static boolean m13993c() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3505e
    /* renamed from: b */
    public void mo13421b() {
    }

    @Override // com.bumptech.glide.load.data.AbstractC3505e
    /* renamed from: d */
    public ParcelFileDescriptor mo13422a() {
        return this.f14035a.rewind();
    }
}
