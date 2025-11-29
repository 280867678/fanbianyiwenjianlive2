package p477jc.glide.load.data.mediastore;

import java.io.File;

/* renamed from: jc.glide.load.data.mediastore.FileService */
/* loaded from: classes.dex */
class FileService {
    public boolean exists(File file) {
        return file.exists();
    }

    public long length(File file) {
        return file.length();
    }

    public File get(String str) {
        return new File(str);
    }
}
