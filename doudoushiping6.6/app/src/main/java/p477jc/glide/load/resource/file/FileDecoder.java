package p477jc.glide.load.resource.file;

import android.support.annotation.AbstractC0208af;
import java.io.File;
import p477jc.glide.load.Options;
import p477jc.glide.load.ResourceDecoder;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.resource.file.FileDecoder */
/* loaded from: classes.dex */
public class FileDecoder implements ResourceDecoder<File, File> {
    public boolean handles(@AbstractC0208af File file, @AbstractC0208af Options options) {
        return true;
    }

    public Resource<File> decode(@AbstractC0208af File file, int i, int i2, @AbstractC0208af Options options) {
        return new FileResource(file);
    }
}
