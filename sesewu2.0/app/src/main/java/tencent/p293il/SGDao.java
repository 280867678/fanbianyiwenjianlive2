package tencent.p293il;

import java.util.List;
import tencent.p324jl.QKSort;
import tencent.p324jl.QKVideo;
import tencent.p324jl.SGSort;
import tencent.p324jl.SGVideo;
import tencent.p324jl.XRKSort;
import tencent.p324jl.XRKVideo;
import tencent.p324jl.YTBSort;
import tencent.p324jl.YTBVideo;
import tencent.p578rr.Single;

/* renamed from: tencent.il.a */
/* loaded from: classes.dex */
public interface SGDao {
    /* renamed from: a */
    Single<List<YTBSort>> mo8104a();

    /* renamed from: b */
    Single<List<YTBVideo>> mo8103b(String str, int i, int i2);

    /* renamed from: c */
    Single<List<XRKVideo>> mo8102c(String str, int i, int i2);

    /* renamed from: d */
    Single<List<QKVideo>> mo8101d(String str, int i, int i2);

    /* renamed from: e */
    Single<List<SGSort>> mo8100e();

    /* renamed from: f */
    Single<List<QKSort>> mo8099f();

    /* renamed from: g */
    Single<List<XRKSort>> mo8098g();

    /* renamed from: h */
    Single<List<SGVideo>> mo8097h(String str, int i, int i2);
}
