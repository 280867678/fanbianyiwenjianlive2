package co.tinode.tinodesdk.basic.advancedluban;

import android.graphics.Bitmap;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class LubanBuilder {
    File cacheDir;
    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
    int gear = 3;
    int maxHeight;
    int maxSize;
    int maxWidth;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LubanBuilder(File file) {
        this.cacheDir = file;
    }
}
