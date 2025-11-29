package p054c.p055a.p060e;

import java.io.IOException;
import java.util.List;
import p462d.BufferedSource;

/* renamed from: c.a.e.m */
/* loaded from: classes.dex */
public interface PushObserver {

    /* renamed from: a */
    public static final PushObserver f4754a = new PushObserver() { // from class: c.a.e.m.1
        @Override // p054c.p055a.p060e.PushObserver
        /* renamed from: a */
        public void mo21265a(int i, ErrorCode bVar) {
        }

        @Override // p054c.p055a.p060e.PushObserver
        /* renamed from: a */
        public boolean mo21263a(int i, List<Header> list) {
            return true;
        }

        @Override // p054c.p055a.p060e.PushObserver
        /* renamed from: a */
        public boolean mo21262a(int i, List<Header> list, boolean z) {
            return true;
        }

        @Override // p054c.p055a.p060e.PushObserver
        /* renamed from: a */
        public boolean mo21264a(int i, BufferedSource eVar, int i2, boolean z) throws IOException {
            eVar.mo213i(i2);
            return true;
        }
    };

    /* renamed from: a */
    void mo21265a(int i, ErrorCode bVar);

    /* renamed from: a */
    boolean mo21264a(int i, BufferedSource eVar, int i2, boolean z) throws IOException;

    /* renamed from: a */
    boolean mo21263a(int i, List<Header> list);

    /* renamed from: a */
    boolean mo21262a(int i, List<Header> list, boolean z);
}
