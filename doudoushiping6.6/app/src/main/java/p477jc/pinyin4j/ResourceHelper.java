package p477jc.pinyin4j;

import java.io.BufferedInputStream;

/* renamed from: jc.pinyin4j.ResourceHelper */
/* loaded from: classes.dex */
class ResourceHelper {
    ResourceHelper() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static BufferedInputStream getResourceInputStream(String str) {
        return new BufferedInputStream(ResourceHelper.class.getResourceAsStream(str));
    }
}
