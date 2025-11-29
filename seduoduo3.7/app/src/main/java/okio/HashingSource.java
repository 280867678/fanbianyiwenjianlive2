package okio;

import java.io.IOException;
import java.security.MessageDigest;
import javax.crypto.Mac;

/* loaded from: classes3.dex */
public final class HashingSource extends ForwardingSource {

    /* renamed from: b */
    public final MessageDigest f42206b;

    /* renamed from: c */
    public final Mac f42207c;

    @Override // okio.ForwardingSource, okio.Source
    /* renamed from: c */
    public long mo225c(Buffer buffer, long j) throws IOException {
        long c = super.mo225c(buffer, j);
        if (c != -1) {
            long j2 = buffer.f42175c;
            long j3 = j2 - c;
            Segment segment = buffer.f42174b;
            while (j2 > j3) {
                segment = segment.f42249g;
                j2 -= segment.f42245c - segment.f42244b;
            }
            while (j2 < buffer.f42175c) {
                int i = (int) ((segment.f42244b + j3) - j2);
                MessageDigest messageDigest = this.f42206b;
                if (messageDigest != null) {
                    messageDigest.update(segment.f42243a, i, segment.f42245c - i);
                } else {
                    this.f42207c.update(segment.f42243a, i, segment.f42245c - i);
                }
                j3 = (segment.f42245c - segment.f42244b) + j2;
                segment = segment.f42248f;
                j2 = j3;
            }
        }
        return c;
    }
}
