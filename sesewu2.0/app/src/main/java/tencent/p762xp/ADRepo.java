package tencent.p762xp;

import com.qq.ssw.v2.api.model.ADModel;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p654ua.TypeToken;
import tencent.p686vb.GsonUtil;
import tencent.p703vs.C5964j;

/* renamed from: tencent.xp.a */
/* loaded from: classes.dex */
public final class ADRepo {

    /* renamed from: a */
    public static final ADRepo f25573a = null;

    /* renamed from: b */
    public static final Type f25574b;

    /* renamed from: c */
    public static final SPRepo f25575c = SPRepo.m1193e();

    /* compiled from: ADRepo.kt */
    /* renamed from: tencent.xp.a$a */
    /* loaded from: classes.dex */
    public static final class C6838a extends TypeToken<List<? extends ADModel>> {
    }

    static {
        Type type = new C6838a().getType();
        C5964j.m2154d(type, "object : TypeToken<List<ADModel>>() {}.type");
        f25574b = type;
    }

    /* renamed from: a */
    public static final List<ADModel> m1216a() {
        Objects.requireNonNull(f25575c);
        return (List) GsonUtil.m2230b(SPRepo.f25592c.f6189a.getString("sp_banner_ad", ""), f25574b);
    }

    /* renamed from: b */
    public static final void m1215b(List<ADModel> list) {
        SPRepo fVar = f25575c;
        String c = list == null ? "" : GsonUtil.m2229c(list);
        Objects.requireNonNull(fVar);
        SharedPreferencesUtil dVar = SPRepo.f25592c;
        dVar.f6190b.putString("sp_banner_ad", c);
        dVar.f6190b.apply();
    }

    /* renamed from: c */
    public static final void m1214c(ADModel aDModel) {
        SPRepo fVar = f25575c;
        String c = aDModel == null ? "" : GsonUtil.m2229c(aDModel);
        Objects.requireNonNull(fVar);
        SharedPreferencesUtil dVar = SPRepo.f25592c;
        dVar.f6190b.putString("sp_pop_ad", c);
        dVar.f6190b.apply();
    }
}
