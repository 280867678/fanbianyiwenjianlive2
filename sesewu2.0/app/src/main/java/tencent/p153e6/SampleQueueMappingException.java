package tencent.p153e6;

import java.io.IOException;
import tencent.p583s1.outline;

/* renamed from: tencent.e6.s */
/* loaded from: classes.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(String str) {
        super(outline.m3603s(outline.m3657I(str, 60), "Unable to bind a sample queue to TrackGroup with mime type ", str, "."));
    }
}
