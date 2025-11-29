package com.google.firebase.encoders;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.Writer;

/* compiled from: com.google.firebase:firebase-encoders-json@@16.1.0 */
/* loaded from: classes2.dex */
public interface DataEncoder {
    @NonNull
    /* renamed from: a */
    String mo15635a(@NonNull Object obj);

    /* renamed from: a */
    void mo15634a(@NonNull Object obj, @NonNull Writer writer) throws IOException;
}
