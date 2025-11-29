package com.google.firebase.encoders;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* compiled from: com.google.firebase:firebase-encoders-json@@16.1.0 */
/* loaded from: classes2.dex */
public interface ObjectEncoderContext {
    @NonNull
    /* renamed from: a */
    ObjectEncoderContext mo15624a(@NonNull String str, int i) throws IOException;

    @NonNull
    /* renamed from: a */
    ObjectEncoderContext mo15623a(@NonNull String str, long j) throws IOException;

    @NonNull
    /* renamed from: a */
    ObjectEncoderContext mo15622a(@NonNull String str, @Nullable Object obj) throws IOException;

    @NonNull
    /* renamed from: a */
    ObjectEncoderContext mo15621a(@NonNull String str, boolean z) throws IOException;
}
