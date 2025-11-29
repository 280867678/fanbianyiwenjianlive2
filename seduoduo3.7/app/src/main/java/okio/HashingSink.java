package okio;

import java.io.IOException;
import java.security.MessageDigest;
import javax.crypto.Mac;

/* loaded from: classes3.dex */
public final class HashingSink extends ForwardingSink {

    /* renamed from: b */
    public final MessageDigest f42204b;

    /* renamed from: c */
    public final Mac f42205c;

    @Override // okio.ForwardingSink, okio.Sink
    /* renamed from: b */
    public void mo2430b(Buffer buffer, long j) throws IOException {
        Util.m2416a(buffer.f42175c, 0L, j);
        Segment segment = buffer.f42174b;
        long j2 = 0;
        while (j2 < j) {
            int min = (int) Math.min(j - j2, segment.f42245c - segment.f42244b);
            MessageDigest messageDigest = this.f42204b;
            if (messageDigest != null) {
                messageDigest.update(segment.f42243a, segment.f42244b, min);
            } else {
                this.f42205c.update(segment.f42243a, segment.f42244b, min);
            }
            j2 += min;
            segment = segment.f42248f;
        }
        super.mo2430b(buffer, j);
    }
}
