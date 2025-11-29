package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes2.dex */
public class FileBackedNativeSessionFile implements NativeSessionFile {
    @NonNull

    /* renamed from: a */
    public final File f27030a;
    @NonNull

    /* renamed from: b */
    public final String f27031b;
    @NonNull

    /* renamed from: c */
    public final String f27032c;

    public FileBackedNativeSessionFile(@NonNull String str, @NonNull String str2, @NonNull File file) {
        this.f27031b = str;
        this.f27032c = str2;
        this.f27030a = file;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    @Nullable
    /* renamed from: a */
    public CrashlyticsReport.FilesPayload.File mo16259a() {
        byte[] c = m16281c();
        if (c != null) {
            return CrashlyticsReport.FilesPayload.File.m16119a().mo16114a(c).mo16115a(this.f27031b).mo16116a();
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    @NonNull
    /* renamed from: b */
    public String mo16258b() {
        return this.f27032c;
    }

    @Nullable
    /* renamed from: c */
    public final byte[] m16281c() {
        byte[] bArr = new byte[8192];
        try {
            InputStream e = mo16257e();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                if (e == null) {
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    if (e != null) {
                        e.close();
                    }
                    return null;
                }
                while (true) {
                    int read = e.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    gZIPOutputStream.write(bArr, 0, read);
                }
                gZIPOutputStream.finish();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                if (e != null) {
                    e.close();
                }
                return byteArray;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    @Nullable
    /* renamed from: e */
    public InputStream mo16257e() {
        if (this.f27030a.exists() && this.f27030a.isFile()) {
            try {
                return new FileInputStream(this.f27030a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
