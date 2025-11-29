package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okio.BufferedSource;

/* loaded from: classes3.dex */
public interface PushObserver {

    /* renamed from: a */
    public static final PushObserver f42060a = new PushObserver() { // from class: okhttp3.internal.http2.PushObserver.1
        @Override // okhttp3.internal.http2.PushObserver
        /* renamed from: a */
        public void mo2666a(int i, ErrorCode errorCode) {
        }

        @Override // okhttp3.internal.http2.PushObserver
        /* renamed from: a */
        public boolean mo2668a(int i, List<Header> list) {
            return true;
        }

        @Override // okhttp3.internal.http2.PushObserver
        /* renamed from: a */
        public boolean mo2667a(int i, List<Header> list, boolean z) {
            return true;
        }

        @Override // okhttp3.internal.http2.PushObserver
        /* renamed from: a */
        public boolean mo2665a(int i, BufferedSource bufferedSource, int i2, boolean z) throws IOException {
            bufferedSource.skip(i2);
            return true;
        }
    };

    /* renamed from: a */
    void mo2666a(int i, ErrorCode errorCode);

    /* renamed from: a */
    boolean mo2668a(int i, List<Header> list);

    /* renamed from: a */
    boolean mo2667a(int i, List<Header> list, boolean z);

    /* renamed from: a */
    boolean mo2665a(int i, BufferedSource bufferedSource, int i2, boolean z) throws IOException;
}
