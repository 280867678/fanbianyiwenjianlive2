package com.liulishuo.okdownload.core.file;

import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.Util;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

public class DownloadUriOutputStream implements DownloadOutputStream {
    @NonNull
    private final FileChannel channel;
    @NonNull
    final FileOutputStream fos;
    @NonNull
    final BufferedOutputStream out;
    @NonNull
    final ParcelFileDescriptor pdf;

    public static class Factory implements com.liulishuo.okdownload.core.file.DownloadOutputStream.Factory {
        public boolean supportSeek() {
            return true;
        }

        public DownloadOutputStream create(Context context, File file, int i) throws FileNotFoundException {
            return new DownloadUriOutputStream(context, Uri.fromFile(file), i);
        }

        public DownloadOutputStream create(Context context, Uri uri, int i) throws FileNotFoundException {
            return new DownloadUriOutputStream(context, uri, i);
        }
    }

    public DownloadUriOutputStream(Context context, Uri uri, int i) throws FileNotFoundException {
        context = context.getContentResolver().openFileDescriptor(uri, "rw");
        if (context != null) {
            this.pdf = context;
            this.fos = new FileOutputStream(context.getFileDescriptor());
            this.channel = this.fos.getChannel();
            this.out = new BufferedOutputStream(this.fos, i);
            return;
        }
        i = new StringBuilder();
        i.append("result of ");
        i.append(uri);
        i.append(" is null!");
        throw new FileNotFoundException(i.toString());
    }

    DownloadUriOutputStream(@NonNull FileChannel fileChannel, @NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull FileOutputStream fileOutputStream, @NonNull BufferedOutputStream bufferedOutputStream) {
        this.channel = fileChannel;
        this.pdf = parcelFileDescriptor;
        this.fos = fileOutputStream;
        this.out = bufferedOutputStream;
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
    }

    public void close() throws IOException {
        this.out.close();
        this.fos.close();
        this.pdf.close();
    }

    public void flushAndSync() throws IOException {
        this.out.flush();
        this.pdf.getFileDescriptor().sync();
    }

    public void seek(long j) throws IOException {
        this.channel.position(j);
    }

    public void setLength(long j) {
        String str;
        StringBuilder stringBuilder;
        String str2 = ") on the sdk version(";
        String str3 = "It can't pre-allocate length(";
        String str4 = "DownloadUriOutputStream";
        if (VERSION.SDK_INT >= 21) {
            try {
                Os.posix_fallocate(this.pdf.getFileDescriptor(), 0, j);
                return;
            } catch (Throwable th) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(j);
                stringBuilder.append(str2);
                stringBuilder.append(VERSION.SDK_INT);
                stringBuilder.append(str);
                stringBuilder.append(th);
                Util.w(str4, stringBuilder.toString());
                return;
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str3);
        stringBuilder2.append(j);
        stringBuilder2.append(str2);
        stringBuilder2.append(VERSION.SDK_INT);
        stringBuilder2.append(")");
        Util.w(str4, stringBuilder2.toString());
    }
}
