package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferProgress;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer */
/* loaded from: classes2.dex */
public abstract class MultipleFileTransfer<T extends Transfer> extends AbstractTransfer {

    /* renamed from: e */
    protected final Collection<? extends T> f7456e;

    /* renamed from: f */
    private AtomicBoolean f7457f = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultipleFileTransfer(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, Collection<? extends T> collection) {
        super(str, transferProgress, progressListenerChain);
        this.f7456e = collection;
    }

    /* renamed from: d */
    public void m64855d() {
        boolean z = false;
        for (T t : this.f7456e) {
            if (t.mo64900j() == Transfer.TransferState.Failed) {
                mo64856a(Transfer.TransferState.Failed);
                return;
            } else if (t.mo64900j() == Transfer.TransferState.Canceled) {
                z = true;
            }
        }
        if (z) {
            mo64856a(Transfer.TransferState.Canceled);
        } else {
            mo64856a(Transfer.TransferState.Completed);
        }
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.AbstractTransfer
    /* renamed from: a */
    public void mo64856a(Transfer.TransferState transferState) {
        super.mo64856a(transferState);
        int i = C30391.f7458a[transferState.ordinal()];
        if (i == 1) {
            m64914a(1);
        } else if (i != 2) {
            if (i == 3) {
                m64914a(4);
            } else if (i == 4) {
                m64914a(16);
            } else if (i == 5) {
                m64914a(8);
            }
        } else if (this.f7457f.compareAndSet(false, true)) {
            m64914a(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C30391 {

        /* renamed from: a */
        static final /* synthetic */ int[] f7458a = new int[Transfer.TransferState.values().length];

        static {
            try {
                f7458a[Transfer.TransferState.Waiting.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7458a[Transfer.TransferState.InProgress.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7458a[Transfer.TransferState.Completed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7458a[Transfer.TransferState.Canceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7458a[Transfer.TransferState.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}
