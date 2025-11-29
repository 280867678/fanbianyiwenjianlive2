package tencent.p787yj;

import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaRandUserResponse;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaUserInfo;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1514a0;
import tencent.p455ns.Unit;
import tencent.p694vj.PaPa51Api;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* compiled from: lambda */
/* renamed from: tencent.yj.i */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC7032i implements Callable {

    /* renamed from: a */
    public static final /* synthetic */ CallableC7032i f26561a = new CallableC7032i();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = PaPaLaunchFragment.f26568i0;
        String uuid = UUID.randomUUID().toString();
        C5964j.m2154d(uuid, "randomUUID().toString()");
        Objects.requireNonNull(PaPa51Api.f22663a);
        PaPa51Api iVar = PaPa51Api.C5905a.f22665b;
        C5964j.m2155c(iVar);
        String str = C1514a0.f7514d;
        C5964j.m2154d(str, "CHANNEL_APK");
        String str2 = C1514a0.f7515e;
        C5964j.m2154d(str2, "PLATFORM");
        String str3 = C1514a0.f7516f;
        C5964j.m2154d(str3, "VERSION");
        PaPaRandUserResponse paPaRandUserResponse = (PaPaRandUserResponse) iVar.m2198a(str, str2, str3, uuid).m3712c(C7037n.f26566a).m3713b();
        PaPa51Api iVar2 = PaPa51Api.C5905a.f22665b;
        C5964j.m2155c(iVar2);
        String u_name = paPaRandUserResponse.getU_name();
        int u_password = paPaRandUserResponse.getU_password();
        String str4 = C1514a0.f7514d;
        C5964j.m2154d(str4, "CHANNEL_APK");
        String str5 = C1514a0.f7515e;
        C5964j.m2154d(str5, "PLATFORM");
        String str6 = C1514a0.f7516f;
        C5964j.m2154d(str6, "VERSION");
        String str7 = C1514a0.f7514d;
        C5964j.m2154d(str7, "CHANNEL_APK");
        if (C5964j.m2157a(iVar2.m2190i(str4, str5, str6, u_name, u_password, str7, uuid).m3713b().getCode(), "000")) {
            PaPa51Api iVar3 = PaPa51Api.C5905a.f22665b;
            C5964j.m2155c(iVar3);
            String str8 = C1514a0.f7514d;
            C5964j.m2154d(str8, "CHANNEL_APK");
            String str9 = C1514a0.f7515e;
            C5964j.m2154d(str9, "PLATFORM");
            String str10 = C1514a0.f7516f;
            C5964j.m2154d(str10, "VERSION");
            SPRepo e = SPRepo.m1193e();
            String u_device_code = ((PaPaUserInfo) iVar3.m2194e(str8, str9, str10).m3712c(C7036m.f26565a).m3713b()).getU_device_code();
            Objects.requireNonNull(e);
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            dVar.f6190b.putString("sp_papa_device_id", u_device_code);
            dVar.f6190b.apply();
            return Unit.f15028a;
        }
        throw new RuntimeException("登录失败");
    }
}
