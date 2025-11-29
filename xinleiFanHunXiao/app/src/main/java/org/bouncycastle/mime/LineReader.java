package org.bouncycastle.mime;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.Strings;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class LineReader {
    private int lastC = -1;
    private final InputStream src;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LineReader(InputStream inputStream) {
        this.src = inputStream;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0014 -> B:9:0x001a). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String readLine() throws IOException {
        int read;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = this.lastC;
        if (i != -1) {
            if (i == 13) {
                return "";
            }
            this.lastC = -1;
            if (i >= 0 || i == 13 || i == 10) {
                if (i == 13 && (read = this.src.read()) != 10 && read >= 0) {
                    this.lastC = read;
                }
                if (i >= 0) {
                    return null;
                }
                return Strings.fromUTF8ByteArray(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(i);
        }
        i = this.src.read();
        if (i >= 0) {
        }
        if (i == 13) {
            this.lastC = read;
        }
        if (i >= 0) {
        }
    }
}
