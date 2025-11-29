package okhttp3.internal.io;

import com.seven.movie.commonservice.api.ApiConstant;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;
import okio.Source;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0014"}, d2 = {"okhttp3/internal/io/FileSystem$Companion$SYSTEM$1", "Lokhttp3/internal/io/FileSystem;", "appendingSink", "Lokio/Sink;", "file", "Ljava/io/File;", "delete", "", "deleteContents", "directory", "exists", "", "rename", "from", "to", "sink", "size", "", "source", "Lokio/Source;", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class FileSystem$Companion$SYSTEM$1 implements FileSystem {
    FileSystem$Companion$SYSTEM$1() {
    }

    @NotNull
    public Source source(@NotNull File file) throws FileNotFoundException {
        Intrinsics.checkParameterIsNotNull(file, "file");
        return Okio.source(file);
    }

    @org.jetbrains.annotations.NotNull
    public okio.Sink sink(@org.jetbrains.annotations.NotNull java.io.File r5) throws java.io.FileNotFoundException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = "file";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0);
        r0 = 0;
        r1 = 1;
        r2 = 0;
        r5 = okio.Okio__JvmOkioKt.sink$default(r5, r2, r1, r0);	 Catch:{ FileNotFoundException -> 0x000d }
        goto L_0x0018;
    L_0x000d:
        r3 = r5.getParentFile();
        r3.mkdirs();
        r5 = okio.Okio__JvmOkioKt.sink$default(r5, r2, r1, r0);
    L_0x0018:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.io.FileSystem$Companion$SYSTEM$1.sink(java.io.File):okio.Sink");
    }

    @org.jetbrains.annotations.NotNull
    public okio.Sink appendingSink(@org.jetbrains.annotations.NotNull java.io.File r2) throws java.io.FileNotFoundException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = "file";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0);
        r2 = okio.Okio.appendingSink(r2);	 Catch:{ FileNotFoundException -> 0x000a }
        goto L_0x0015;
    L_0x000a:
        r0 = r2.getParentFile();
        r0.mkdirs();
        r2 = okio.Okio.appendingSink(r2);
    L_0x0015:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.io.FileSystem$Companion$SYSTEM$1.appendingSink(java.io.File):okio.Sink");
    }

    public void delete(@NotNull File file) throws IOException {
        Intrinsics.checkParameterIsNotNull(file, "file");
        if (!file.delete()) {
            if (file.exists()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("failed to delete ");
                stringBuilder.append(file);
                throw new IOException(stringBuilder.toString());
            }
        }
    }

    public boolean exists(@NotNull File file) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        return file.exists();
    }

    public long size(@NotNull File file) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        return file.length();
    }

    public void rename(@NotNull File file, @NotNull File file2) throws IOException {
        Intrinsics.checkParameterIsNotNull(file, ApiConstant.FROM);
        Intrinsics.checkParameterIsNotNull(file2, "to");
        delete(file2);
        if (!file.renameTo(file2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("failed to rename ");
            stringBuilder.append(file);
            stringBuilder.append(" to ");
            stringBuilder.append(file2);
            throw new IOException(stringBuilder.toString());
        }
    }

    public void deleteContents(@NotNull File file) throws IOException {
        Intrinsics.checkParameterIsNotNull(file, "directory");
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            file = listFiles.length;
            int i = 0;
            while (i < file) {
                File file2 = listFiles[i];
                Intrinsics.checkExpressionValueIsNotNull(file2, "file");
                if (file2.isDirectory()) {
                    deleteContents(file2);
                }
                if (file2.delete()) {
                    i++;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("failed to delete ");
                    stringBuilder.append(file2);
                    throw new IOException(stringBuilder.toString());
                }
            }
            return;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("not a readable directory: ");
        stringBuilder2.append(file);
        throw new IOException(stringBuilder2.toString());
    }
}
