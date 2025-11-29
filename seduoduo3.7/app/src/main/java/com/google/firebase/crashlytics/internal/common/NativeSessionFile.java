package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.InputStream;

/* loaded from: classes2.dex */
public interface NativeSessionFile {
    @Nullable
    /* renamed from: a */
    CrashlyticsReport.FilesPayload.File mo16259a();

    @NonNull
    /* renamed from: b */
    String mo16258b();

    @Nullable
    /* renamed from: e */
    InputStream mo16257e();
}
