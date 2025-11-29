package p477jc.glide.provider;

import android.support.annotation.AbstractC0208af;
import java.util.ArrayList;
import java.util.List;
import p477jc.glide.load.ImageHeaderParser;

/* renamed from: jc.glide.provider.ImageHeaderParserRegistry */
/* loaded from: classes.dex */
public final class ImageHeaderParserRegistry {
    private final List<ImageHeaderParser> parsers = new ArrayList();

    @AbstractC0208af
    public synchronized List<ImageHeaderParser> getParsers() {
        return this.parsers;
    }

    public synchronized void add(@AbstractC0208af ImageHeaderParser imageHeaderParser) {
        this.parsers.add(imageHeaderParser);
    }
}
