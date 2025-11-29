package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes2.dex */
public class BytesBackedNativeSessionFile implements NativeSessionFile {
    @Nullable

    /* renamed from: a */
    public final byte[] f26867a;
    @NonNull

    /* renamed from: b */
    public final String f26868b;
    @NonNull

    /* renamed from: c */
    public final String f26869c;

    public BytesBackedNativeSessionFile(@NonNull String str, @NonNull String str2, @Nullable byte[] bArr) {
        this.f26868b = str;
        this.f26869c = str2;
        this.f26867a = bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    @Nullable
    /* renamed from: a */
    public CrashlyticsReport.FilesPayload.File mo16259a() {
        byte[] c = m16496c();
        if (c == null) {
            return null;
        }
        return CrashlyticsReport.FilesPayload.File.m16119a().mo16114a(c).mo16115a(this.f26868b).mo16116a();
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    @NonNull
    /* renamed from: b */
    public String mo16258b() {
        return this.f26869c;
    }

    @Nullable
    /* renamed from: c */
    public final byte[] m16496c() {
        if (m16495d()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(this.f26867a);
            gZIPOutputStream.finish();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public final boolean m16495d() {
        byte[] bArr = this.f26867a;
        return bArr == null || bArr.length == 0;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    @Nullable
    /* renamed from: e */
    public InputStream mo16257e() {
        if (m16495d()) {
            return null;
        }
        return new ByteArrayInputStream(this.f26867a);
    }
}
