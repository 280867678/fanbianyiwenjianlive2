package com.slzhibo.library.p115ui.view.widget.svga.entities;

import androidx.exifinterface.media.ExifInterface;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.fourthline.cling.support.messagebox.parser.MessageElement;
import org.seamless.xhtml.XHTMLElement;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0003"}, m104d2 = {"VALID_METHODS", "", "", "TomatoLiveLibrary_zmRelease"}, m103k = 2, m102mv = {1, 1, 13})
/* renamed from: com.slzhibo.library.ui.view.widget.svga.entities.SVGAPathEntityKt */
/* loaded from: classes6.dex */
public final class SVGAPathEntityKt {
    private static final Set<String> VALID_METHODS;

    static {
        Set<String> of;
        of = SetsKt__SetsKt.setOf((Object[]) new String[]{"M", "L", "H", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "C", ExifInterface.LATITUDE_SOUTH, "Q", "R", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Z", MessageElement.XPATH_PREFIX, "l", XHTMLElement.XPATH_PREFIX, "v", "c", "s", "q", "r", "a", CompressorStreamFactory.f4554Z});
        VALID_METHODS = of;
    }
}
