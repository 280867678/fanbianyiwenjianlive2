package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.bumptech.glide.load.data.AbstractC3487e;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements AbstractC3487e<ParcelFileDescriptor> {

    /* renamed from: a */
    private final InternalRewinder f14029a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class InternalRewinder {

        /* renamed from: a */
        private final ParcelFileDescriptor f14030a;

        InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f14030a = parcelFileDescriptor;
        }

        ParcelFileDescriptor rewind() {
            try {
                Os.lseek(this.f14030a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f14030a;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    /* loaded from: classes.dex */
    public static final class C3481a implements AbstractC3487e.AbstractC3488a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.AbstractC3487e.AbstractC3488a
        /* renamed from: a */
        public Class<ParcelFileDescriptor> mo12946a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3487e.AbstractC3488a
        /* renamed from: c */
        public AbstractC3487e<ParcelFileDescriptor> mo12947b(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f14029a = new InternalRewinder(parcelFileDescriptor);
    }

    /* renamed from: c */
    public static boolean m15907c() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3487e
    /* renamed from: b */
    public void mo12943b() {
    }

    @Override // com.bumptech.glide.load.data.AbstractC3487e
    /* renamed from: d */
    public ParcelFileDescriptor mo12942a() {
        return this.f14029a.rewind();
    }
}
