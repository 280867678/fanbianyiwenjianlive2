package com.google.android.exoplayer2.metadata;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.n;

/* compiled from: MetadataDecoderFactory.java */
/* loaded from: classes.dex */
public interface b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f4961a = new a();

    /* compiled from: MetadataDecoderFactory.java */
    /* loaded from: classes.dex */
    static class a implements b {
        a() {
        }

        @Override // com.google.android.exoplayer2.metadata.b
        public boolean a(Format format) {
            String str = format.t0;
            return n.V.equals(str) || n.i0.equals(str) || n.g0.equals(str);
        }

        @Override // com.google.android.exoplayer2.metadata.b
        public com.google.android.exoplayer2.metadata.a b(Format format) {
            char c2;
            String str = format.t0;
            int hashCode = str.hashCode();
            if (hashCode == -1248341703) {
                if (str.equals(n.V)) {
                    c2 = 0;
                }
                c2 = 65535;
            } else if (hashCode != 1154383568) {
                if (hashCode == 1652648887 && str.equals(n.g0)) {
                    c2 = 2;
                }
                c2 = 65535;
            } else {
                if (str.equals(n.i0)) {
                    c2 = 1;
                }
                c2 = 65535;
            }
            if (c2 == 0) {
                return new com.google.android.exoplayer2.metadata.id3.a();
            }
            if (c2 == 1) {
                return new com.google.android.exoplayer2.metadata.emsg.a();
            }
            if (c2 == 2) {
                return new com.google.android.exoplayer2.metadata.scte35.a();
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
        }
    }

    boolean a(Format format);

    com.google.android.exoplayer2.metadata.a b(Format format);
}
