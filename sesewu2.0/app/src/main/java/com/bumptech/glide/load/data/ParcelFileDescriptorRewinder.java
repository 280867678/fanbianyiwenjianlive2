package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;
import tencent.p243h2.DataRewinder;

/* loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements DataRewinder<ParcelFileDescriptor> {

    /* renamed from: a */
    public final InternalRewinder f1392a;

    /* loaded from: classes.dex */
    public static final class InternalRewinder {

        /* renamed from: a */
        public final ParcelFileDescriptor f1393a;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f1393a = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() {
            try {
                Os.lseek(this.f1393a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f1393a;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    /* loaded from: classes.dex */
    public static final class C0277a implements DataRewinder.AbstractC2223a<ParcelFileDescriptor> {
        @Override // tencent.p243h2.DataRewinder.AbstractC2223a
        /* renamed from: a */
        public Class<ParcelFileDescriptor> mo4442a() {
            return ParcelFileDescriptor.class;
        }

        @Override // tencent.p243h2.DataRewinder.AbstractC2223a
        /* renamed from: b */
        public DataRewinder<ParcelFileDescriptor> mo4441b(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f1392a = new InternalRewinder(parcelFileDescriptor);
    }

    @Override // tencent.p243h2.DataRewinder
    /* renamed from: b */
    public void mo4443b() {
    }

    /* renamed from: c */
    public ParcelFileDescriptor mo4444a() {
        return this.f1392a.rewind();
    }
}
