package de.robv.android.xposed.services;

import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class DirectAccessService extends BaseService {
    @Override // de.robv.android.xposed.services.BaseService
    /* renamed from: a */
    public FileResult mo6067a(String str) throws IOException {
        File file = new File(str);
        return new FileResult(file.length(), file.lastModified());
    }

    /* renamed from: b */
    public byte[] m6065b(String str) throws IOException {
        File file = new File(str);
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream = new FileInputStream(file);
        fileInputStream.read(bArr);
        fileInputStream.close();
        return bArr;
    }

    @Override // de.robv.android.xposed.services.BaseService
    /* renamed from: a */
    public FileResult mo6066a(String str, long j, long j2) throws IOException {
        File file = new File(str);
        long length = file.length();
        long lastModified = file.lastModified();
        if (j == length && j2 == lastModified) {
            return new FileResult(length, lastModified);
        }
        return new FileResult(new BufferedInputStream(new FileInputStream(str), SKWinNTUtils.MEM_DECOMMIT), length, lastModified);
    }

    @Override // de.robv.android.xposed.services.BaseService
    /* renamed from: b */
    public FileResult mo6064b(String str, long j, long j2) throws IOException {
        File file = new File(str);
        long length = file.length();
        long lastModified = file.lastModified();
        if (j == length && j2 == lastModified) {
            return new FileResult(length, lastModified);
        }
        return new FileResult(m6065b(str), length, lastModified);
    }
}
