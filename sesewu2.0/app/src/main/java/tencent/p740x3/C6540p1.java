package tencent.p740x3;

import android.util.Log;
import java.net.HttpURLConnection;
import tencent.p740x3.C6568r1;

/* renamed from: tencent.x3.p1 */
/* loaded from: classes.dex */
public final class C6540p1<RequestObjectType, ResponseObjectType> extends C6568r1 {

    /* renamed from: s */
    public AbstractC6542b<RequestObjectType, ResponseObjectType> f24528s;

    /* renamed from: t */
    public RequestObjectType f24529t;

    /* renamed from: u */
    public ResponseObjectType f24530u;

    /* renamed from: v */
    public AbstractC6380d2<RequestObjectType> f24531v;

    /* renamed from: w */
    public AbstractC6380d2<ResponseObjectType> f24532w;

    /* renamed from: tencent.x3.p1$a */
    /* loaded from: classes.dex */
    public class C6541a implements C6568r1.AbstractC6571c {
        public C6541a() {
        }
    }

    /* renamed from: tencent.x3.p1$b */
    /* loaded from: classes.dex */
    public interface AbstractC6542b<RequestObjectType, ResponseObjectType> {
    }

    @Override // tencent.p740x3.AbstractRunnableC6484l2
    /* renamed from: a */
    public final void mo1479a() {
        this.f24585j = new C6541a();
        try {
            try {
                if (this.f24580e != null && C6469j7.m1580a().f24354b.f24768k) {
                    C6568r1.EnumC6570b bVar = this.f24581f;
                    if (bVar == null || C6568r1.EnumC6570b.kUnknown.equals(bVar)) {
                        this.f24581f = C6568r1.EnumC6570b.kGet;
                    }
                    m1523d();
                }
            } catch (Exception e) {
                Log.getStackTraceString(e);
                HttpURLConnection httpURLConnection = this.f24586k;
                if (httpURLConnection != null) {
                    httpURLConnection.getReadTimeout();
                    this.f24586k.getConnectTimeout();
                }
            }
        } finally {
            this.f24593r.m1530a();
            m1525b();
        }
    }
}
