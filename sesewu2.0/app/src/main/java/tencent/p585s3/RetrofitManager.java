package tencent.p585s3;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import tencent.p081bu.Retrofit;
import tencent.p332jt.OkHttpClient;
import tencent.p492p3.RetrofitSource;
import tencent.p624tb.RetrofitClient;
import tencent.p673ut.HttpLoggingInterceptor;

/* renamed from: tencent.s3.b */
/* loaded from: classes.dex */
public class RetrofitManager {

    /* renamed from: a */
    public static RetrofitManager f20108a;

    /* renamed from: b */
    public static Context f20109b;

    /* renamed from: c */
    public static Map<RetrofitSource, Retrofit> f20110c = new HashMap();

    /* compiled from: RetrofitManager.java */
    /* renamed from: tencent.s3.b$a */
    /* loaded from: classes.dex */
    public class C5254a implements HttpLoggingInterceptor.AbstractC5688b {
        @Override // tencent.p673ut.HttpLoggingInterceptor.AbstractC5688b
        /* renamed from: a */
        public void mo2985a(String str) {
        }
    }

    static {
        new HashMap();
        new HashMap();
        IMovieFactory aVar = new IMovieFactory();
        new HttpLoggingInterceptor(new C5254a()).m2986d(HttpLoggingInterceptor.EnumC5687a.BODY);
        OkHttpClient a0Var = RetrofitClient.f20599b;
        Map<RetrofitSource, Retrofit> map = f20110c;
        RetrofitSource eVar = RetrofitSource.BAIDU_API;
        Retrofit.C1167b bVar = new Retrofit.C1167b();
        bVar.m9605a("https://sp0.baidu.com/");
        bVar.m9603c(a0Var);
        bVar.f6255d.add(aVar);
        map.put(eVar, bVar.m9604b());
        Map<RetrofitSource, Retrofit> map2 = f20110c;
        RetrofitSource eVar2 = RetrofitSource.Nan_Gua_API;
        Retrofit.C1167b bVar2 = new Retrofit.C1167b();
        bVar2.m9605a("https://nnggapp1.com");
        bVar2.m9603c(a0Var);
        bVar2.f6255d.add(aVar);
        map2.put(eVar2, bVar2.m9604b());
        Map<RetrofitSource, Retrofit> map3 = f20110c;
        RetrofitSource eVar3 = RetrofitSource.Xing_Fu_Bao_API;
        Retrofit.C1167b bVar3 = new Retrofit.C1167b();
        bVar3.m9605a("http://127.0.0.1");
        bVar3.m9603c(a0Var);
        bVar3.f6255d.add(aVar);
        map3.put(eVar3, bVar3.m9604b());
        Map<RetrofitSource, Retrofit> map4 = f20110c;
        RetrofitSource eVar4 = RetrofitSource.HgApi;
        Retrofit.C1167b bVar4 = new Retrofit.C1167b();
        bVar4.m9605a("http://127.0.0.1");
        bVar4.m9603c(a0Var);
        bVar4.f6255d.add(aVar);
        map4.put(eVar4, bVar4.m9604b());
        Map<RetrofitSource, Retrofit> map5 = f20110c;
        RetrofitSource eVar5 = RetrofitSource.KHApi;
        Retrofit.C1167b bVar5 = new Retrofit.C1167b();
        bVar5.m9605a("http://127.0.0.1");
        bVar5.m9603c(a0Var);
        bVar5.f6255d.add(aVar);
        map5.put(eVar5, bVar5.m9604b());
        Map<RetrofitSource, Retrofit> map6 = f20110c;
        RetrofitSource eVar6 = RetrofitSource.MaoMiNovelApi;
        Retrofit.C1167b bVar6 = new Retrofit.C1167b();
        bVar6.m9605a("http://127.0.0.1");
        bVar6.m9603c(a0Var);
        bVar6.f6255d.add(aVar);
        map6.put(eVar6, bVar6.m9604b());
        Map<RetrofitSource, Retrofit> map7 = f20110c;
        RetrofitSource eVar7 = RetrofitSource.MaoMiCartoonApi;
        Retrofit.C1167b bVar7 = new Retrofit.C1167b();
        bVar7.m9605a("http://127.0.0.1");
        bVar7.m9603c(a0Var);
        bVar7.f6255d.add(aVar);
        map7.put(eVar7, bVar7.m9604b());
        Map<RetrofitSource, Retrofit> map8 = f20110c;
        RetrofitSource eVar8 = RetrofitSource.MuMuApi;
        Retrofit.C1167b bVar8 = new Retrofit.C1167b();
        bVar8.m9605a("http://119.28.65.192:8090");
        bVar8.m9603c(a0Var);
        bVar8.f6255d.add(aVar);
        map8.put(eVar8, bVar8.m9604b());
        Map<RetrofitSource, Retrofit> map9 = f20110c;
        RetrofitSource eVar9 = RetrofitSource.AVF;
        Retrofit.C1167b bVar9 = new Retrofit.C1167b();
        bVar9.m9605a("http://127.0.0.1");
        bVar9.m9603c(a0Var);
        bVar9.f6255d.add(aVar);
        map9.put(eVar9, bVar9.m9604b());
        Map<RetrofitSource, Retrofit> map10 = f20110c;
        RetrofitSource eVar10 = RetrofitSource.QiYouApi;
        Retrofit.C1167b bVar10 = new Retrofit.C1167b();
        bVar10.m9605a("http://127.0.0.1");
        bVar10.m9603c(a0Var);
        bVar10.f6255d.add(aVar);
        map10.put(eVar10, bVar10.m9604b());
        Map<RetrofitSource, Retrofit> map11 = f20110c;
        RetrofitSource eVar11 = RetrofitSource.YouShouApi;
        Retrofit.C1167b bVar11 = new Retrofit.C1167b();
        bVar11.m9605a("http://127.0.0.1");
        bVar11.m9603c(a0Var);
        bVar11.f6255d.add(aVar);
        map11.put(eVar11, bVar11.m9604b());
        Map<RetrofitSource, Retrofit> map12 = f20110c;
        RetrofitSource eVar12 = RetrofitSource.XiongMaoShiPin;
        Retrofit.C1167b bVar12 = new Retrofit.C1167b();
        bVar12.m9605a("http://127.0.0.1");
        bVar12.m9603c(a0Var);
        bVar12.f6255d.add(aVar);
        map12.put(eVar12, bVar12.m9604b());
    }

    public RetrofitManager(Context context) {
        if (f20109b == null) {
            f20109b = context.getApplicationContext();
        }
    }
}
