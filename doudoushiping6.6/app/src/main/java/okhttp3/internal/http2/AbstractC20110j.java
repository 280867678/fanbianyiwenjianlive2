package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okio.AbstractC20178e;

/* renamed from: okhttp3.internal.http2.j */
/* loaded from: classes.dex */
public interface AbstractC20110j {

    /* renamed from: a */
    public static final AbstractC20110j f62066a = new AbstractC20110j() { // from class: okhttp3.internal.http2.j.1
        @Override // okhttp3.internal.http2.AbstractC20110j
        /* renamed from: a */
        public void mo7959a(int i, ErrorCode errorCode) {
        }

        @Override // okhttp3.internal.http2.AbstractC20110j
        /* renamed from: a */
        public boolean mo7961a(int i, List<C20077a> list) {
            return true;
        }

        @Override // okhttp3.internal.http2.AbstractC20110j
        /* renamed from: a */
        public boolean mo7960a(int i, List<C20077a> list, boolean z) {
            return true;
        }

        @Override // okhttp3.internal.http2.AbstractC20110j
        /* renamed from: a */
        public boolean mo7958a(int i, AbstractC20178e eVar, int i2, boolean z) throws IOException {
            eVar.mo7338i(i2);
            return true;
        }
    };

    /* renamed from: a */
    void mo7959a(int i, ErrorCode errorCode);

    /* renamed from: a */
    boolean mo7961a(int i, List<C20077a> list);

    /* renamed from: a */
    boolean mo7960a(int i, List<C20077a> list, boolean z);

    /* renamed from: a */
    boolean mo7958a(int i, AbstractC20178e eVar, int i2, boolean z) throws IOException;
}
