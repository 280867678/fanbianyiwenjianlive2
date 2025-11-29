package e.j.a.a.o0;

import com.google.android.exoplayer2.Format;

/* compiled from: MetadataDecoderFactory.java */
/* loaded from: classes.dex */
public interface b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f9798a = new a();

    /* compiled from: MetadataDecoderFactory.java */
    /* loaded from: classes.dex */
    public static class a implements b {
        @Override // e.j.a.a.o0.b
        public boolean a(Format format) {
            String str = format.f2379h;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str);
        }

        @Override // e.j.a.a.o0.b
        public e.j.a.a.o0.a b(Format format) {
            char c2;
            String str = format.f2379h;
            int hashCode = str.hashCode();
            if (hashCode == -1248341703) {
                if (str.equals("application/id3")) {
                    c2 = 0;
                }
                c2 = 65535;
            } else if (hashCode != 1154383568) {
                if (hashCode == 1652648887 && str.equals("application/x-scte35")) {
                    c2 = 2;
                }
                c2 = 65535;
            } else {
                if (str.equals("application/x-emsg")) {
                    c2 = 1;
                }
                c2 = 65535;
            }
            if (c2 == 0) {
                return new e.j.a.a.o0.g.b();
            }
            if (c2 == 1) {
                return new e.j.a.a.o0.f.a();
            }
            if (c2 == 2) {
                return new e.j.a.a.o0.h.a();
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
        }
    }

    boolean a(Format format);

    e.j.a.a.o0.a b(Format format);
}
