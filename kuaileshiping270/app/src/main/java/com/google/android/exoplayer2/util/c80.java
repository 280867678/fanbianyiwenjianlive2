package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* loaded from: classes6.dex */
public interface c80 {
    public static final c80 OooO00o = new OooO00o();

    /* loaded from: classes6.dex */
    public class OooO00o implements c80 {
        @Override // com.google.android.exoplayer2.util.c80
        public Source OooO00o(File file) throws FileNotFoundException {
            return Okio.source(file);
        }

        @Override // com.google.android.exoplayer2.util.c80
        public Sink OooO0O0(File file) throws FileNotFoundException {
            try {
                return Okio.sink(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return Okio.sink(file);
            }
        }

        @Override // com.google.android.exoplayer2.util.c80
        public void OooO0OO(File file) throws IOException {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        OooO0OO(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
                return;
            }
            throw new IOException("not a readable directory: " + file);
        }

        @Override // com.google.android.exoplayer2.util.c80
        public boolean OooO0Oo(File file) {
            return file.exists();
        }

        @Override // com.google.android.exoplayer2.util.c80
        public void OooO0o(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }

        @Override // com.google.android.exoplayer2.util.c80
        public void OooO0o0(File file, File file2) throws IOException {
            OooO0o(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }

        @Override // com.google.android.exoplayer2.util.c80
        public Sink OooO0oO(File file) throws FileNotFoundException {
            try {
                return Okio.appendingSink(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return Okio.appendingSink(file);
            }
        }

        @Override // com.google.android.exoplayer2.util.c80
        public long OooO0oo(File file) {
            return file.length();
        }
    }

    Source OooO00o(File file) throws FileNotFoundException;

    Sink OooO0O0(File file) throws FileNotFoundException;

    void OooO0OO(File file) throws IOException;

    boolean OooO0Oo(File file);

    void OooO0o(File file) throws IOException;

    void OooO0o0(File file, File file2) throws IOException;

    Sink OooO0oO(File file) throws FileNotFoundException;

    long OooO0oo(File file);
}
