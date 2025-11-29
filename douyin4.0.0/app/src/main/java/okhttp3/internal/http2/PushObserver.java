package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okio.BufferedSource;

/* renamed from: okhttp3.internal.http2.j */
/* loaded from: classes2.dex */
public interface PushObserver {

    /* renamed from: a */
    public static final PushObserver f37130a = new PushObserver() { // from class: okhttp3.internal.http2.j.1
        @Override // okhttp3.internal.http2.PushObserver
        /* renamed from: a */
        public void mo1252a(int i, ErrorCode errorCode) {
        }

        @Override // okhttp3.internal.http2.PushObserver
        /* renamed from: a */
        public boolean mo1254a(int i, List<Header> list) {
            return true;
        }

        @Override // okhttp3.internal.http2.PushObserver
        /* renamed from: a */
        public boolean mo1253a(int i, List<Header> list, boolean z) {
            return true;
        }

        @Override // okhttp3.internal.http2.PushObserver
        /* renamed from: a */
        public boolean mo1251a(int i, BufferedSource eVar, int i2, boolean z) throws IOException {
            eVar.mo645i(i2);
            return true;
        }
    };

    /* renamed from: a */
    void mo1252a(int i, ErrorCode errorCode);

    /* renamed from: a */
    boolean mo1254a(int i, List<Header> list);

    /* renamed from: a */
    boolean mo1253a(int i, List<Header> list, boolean z);

    /* renamed from: a */
    boolean mo1251a(int i, BufferedSource eVar, int i2, boolean z) throws IOException;
}
