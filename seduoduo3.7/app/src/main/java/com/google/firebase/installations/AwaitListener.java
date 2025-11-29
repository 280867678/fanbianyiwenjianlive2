package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public final class AwaitListener implements OnCompleteListener<Void> {

    /* renamed from: a */
    public final CountDownLatch f27518a = new CountDownLatch(1);

    @Override // com.google.android.gms.tasks.OnCompleteListener
    /* renamed from: a */
    public void mo15603a(@NonNull Task<Void> task) {
        this.f27518a.countDown();
    }
}
