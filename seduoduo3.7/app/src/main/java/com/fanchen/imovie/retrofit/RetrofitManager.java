package com.fanchen.imovie.retrofit;

import android.content.Context;
import android.net.Proxy;
import android.text.TextUtils;
import android.util.Log;
import com.fanchen.imovie.annotation.RetrofitSource;
import com.fanchen.imovie.annotation.RetrofitType;
import com.fanchen.imovie.retrofit.callback.RefreshCallback;
import com.fanchen.imovie.retrofit.callback.RetrofitCallback;
import com.fanchen.imovie.util.ActiveUtil;
import com.fanchen.imovie.util.NetworkUtil;
import com.hex.wanshiwu.http.RetrofitClient;
import java.lang.ref.SoftReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

/* loaded from: classes.dex */
public class RetrofitManager {

    /* renamed from: a */
    public static final String f12836a = "RetrofitManager";

    /* renamed from: b */
    public static String f12837b = "";

    /* renamed from: c */
    public static RetrofitManager f12838c;

    /* renamed from: d */
    public static Context f12839d;

    /* renamed from: e */
    public static Map<String, Object> f12840e = new HashMap();

    /* renamed from: f */
    public static Map<String, Integer> f12841f = new HashMap();

    /* renamed from: g */
    public static Map<RetrofitSource, Retrofit> f12842g = new HashMap();

    static {
        IMovieFactory a = IMovieFactory.m31549a();
        new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.fanchen.imovie.retrofit.RetrofitManager.1
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            /* renamed from: a */
            public void mo2567a(String str) {
            }
        }).m2569a(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient okHttpClient = RetrofitClient.f28656a;
        f12842g.put(RetrofitSource.BAIDU_API, new Retrofit.Builder().m156a("https://sp0.baidu.com/").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Xiangjiao_API, new Retrofit.Builder().m156a("http://ios.bxguwen.com/").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Zhibo_API, new Retrofit.Builder().m156a("http://l.lzpeng.com").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.CM_API, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.HongXingAPI, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Caomei_API, new Retrofit.Builder().m156a("http://cnadmin.caomeisp666.com").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.bale_API, new Retrofit.Builder().m156a("https://api.blbe2.xyz").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Se_Bo_API, new Retrofit.Builder().m156a("https://sebo23.com").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Wo_Wo_She_Qu_API, new Retrofit.Builder().m156a("http://api.xmdsyey.com").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Yu_Mi_API, new Retrofit.Builder().m156a("https://lzxlin67vhqpi5cpgg2i.infrobo.com").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Xiao_Zhu_Shi_Pin_API, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Qiu_Kui_Shi_Pin_API, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Ai_Qu, new Retrofit.Builder().m156a("http://az730099xj222.com").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Nan_Gua_API, new Retrofit.Builder().m156a("https://nnggapp1.com").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Cang_Ji_Ge, new Retrofit.Builder().m156a("https://xn--cyso0sy60a5odlrz.xyz").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.YA_BO_YU_LE_API, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Mei_Meng_API, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.LutubeApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.Xing_Fu_Bao_API, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.MaoMiApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.HgApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.KHApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.MaoMiNovelApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.MaoMiCartoonApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.MuMuApi, new Retrofit.Builder().m156a("http://119.28.65.192:8090").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.TaiYangAPI, new Retrofit.Builder().m156a("http://lvdunongye.com").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.LouFengApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.FGApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.SGApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.MTApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.ZYDApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.TomApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.YaoJingApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.LSJApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.MDApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.KSApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.SMTApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.YTApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.WQSQApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.NingMengApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.AVF, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.ShanQueApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.QiYouApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.YouShouApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.RiYeApi, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.XiongMaoShiPin, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
        f12842g.put(RetrofitSource.TianMeiFake, new Retrofit.Builder().m156a("http://127.0.0.1").m153a(okHttpClient).m151a(a).m157a());
    }

    public RetrofitManager(Context context) {
        if (f12839d == null) {
            f12839d = context.getApplicationContext();
        }
    }

    /* renamed from: a */
    public static RetrofitManager m31547a(Context context) {
        if (f12838c == null) {
            synchronized (RetrofitManager.class) {
                if (f12838c == null) {
                    f12838c = new RetrofitManager(context);
                }
            }
        }
        return f12838c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class EnqueueCallback<T> implements Callback<T> {

        /* renamed from: a */
        public SoftReference<RetrofitCallback<T>> f12843a;

        /* renamed from: b */
        public int f12844b;

        /* renamed from: c */
        public boolean f12845c;

        public EnqueueCallback(RetrofitCallback<T> retrofitCallback, boolean z, int i) {
            this.f12843a = new SoftReference<>(retrofitCallback);
            this.f12844b = i;
            this.f12845c = z;
        }

        @Override // retrofit2.Callback
        /* renamed from: a */
        public void mo125a(Call<T> call, Response<T> response) {
            RetrofitCallback<T> retrofitCallback = this.f12843a.get();
            if (retrofitCallback != null && ActiveUtil.m31536a(retrofitCallback)) {
                retrofitCallback.mo10687a(this.f12844b, response.m174a());
                if (this.f12845c) {
                    ((RefreshCallback) retrofitCallback).mo10689a(this.f12844b);
                }
            }
        }

        @Override // retrofit2.Callback
        /* renamed from: a */
        public void mo126a(Call<T> call, Throwable th) {
            RetrofitCallback<T> retrofitCallback = this.f12843a.get();
            if (retrofitCallback != null && ActiveUtil.m31536a(retrofitCallback) && this.f12845c) {
                RefreshCallback refreshCallback = (RefreshCallback) retrofitCallback;
                refreshCallback.mo10686a(this.f12844b, "请求网络数据失败");
                refreshCallback.mo10689a(this.f12844b);
            }
        }
    }

    /* renamed from: a */
    public final Method m31542a(String str, Object obj, Object... objArr) {
        Class<?>[] clsArr;
        Method method = null;
        if (objArr != null) {
            clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                Class<?> cls = objArr[i].getClass();
                if (cls.getName().contains("$")) {
                    clsArr[i] = cls.getSuperclass();
                } else {
                    clsArr[i] = cls;
                }
            }
        } else {
            clsArr = null;
        }
        try {
            method = obj.getClass().getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
        if (method != null) {
            return method;
        }
        throw new RuntimeException("NoSuchMethodException");
    }

    /* renamed from: a */
    public final Object m31546a(Class<?> cls) throws RuntimeException {
        RetrofitType retrofitType = (RetrofitType) cls.getAnnotation(RetrofitType.class);
        if (retrofitType != null) {
            RetrofitSource value = retrofitType.value();
            Retrofit retrofit = f12842g.get(value);
            if (retrofit != null) {
                return retrofit.m167a(cls);
            }
            throw new RuntimeException("can not find retrofit by key " + value);
        }
        throw new RuntimeException("this class not annotations flag");
    }

    /* renamed from: a */
    public final Integer m31544a(Class<?> cls, String str) {
        Integer num = f12841f.get(cls.getName() + "@" + str);
        return num == null ? Integer.valueOf(f12841f.size()) : num;
    }

    /* renamed from: a */
    public <T> void m31543a(String str, RetrofitCallback<T> retrofitCallback, String str2, Object... objArr) {
        if (!TextUtils.isEmpty(str)) {
            Class<?> cls = null;
            try {
                cls = Class.forName(str);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            Class<?> cls2 = cls;
            if (cls2 != null) {
                m31545a(cls2, retrofitCallback, str2, m31544a(cls2, str2).intValue(), objArr);
            }
        }
    }

    /* renamed from: a */
    public <T> void m31545a(Class<?> cls, RetrofitCallback<T> retrofitCallback, String str, int i, Object... objArr) {
        if (cls != null && retrofitCallback != null && !TextUtils.isEmpty(str)) {
            boolean z = false;
            if (retrofitCallback instanceof RefreshCallback) {
                z = true;
            }
            try {
                String simpleName = cls.getSimpleName();
                Object obj = f12840e.get(simpleName);
                if (obj == null) {
                    obj = m31546a(cls);
                    f12840e.put(simpleName, obj);
                }
                Method a = m31542a(str, obj, objArr);
                if (a != null) {
                    String defaultHost = Proxy.getDefaultHost();
                    int defaultPort = Proxy.getDefaultPort();
                    if (TextUtils.isEmpty(defaultHost) || ((!defaultHost.startsWith("127") && !defaultHost.startsWith("192") && !defaultHost.startsWith("127")) || defaultPort == -1)) {
                        Call call = (Call) a.invoke(obj, objArr);
                        if (NetworkUtil.m31513a(f12839d)) {
                            if (z && ActiveUtil.m31536a(retrofitCallback)) {
                                ((RefreshCallback) retrofitCallback).mo10685b(i);
                            }
                            call.mo232a(new EnqueueCallback(retrofitCallback, z, i));
                        } else if (z && ActiveUtil.m31536a(retrofitCallback)) {
                            ((RefreshCallback) retrofitCallback).mo10686a(i, "当前网络不可用");
                            ((RefreshCallback) retrofitCallback).mo10689a(i);
                        }
                    } else if (z && ActiveUtil.m31536a(retrofitCallback)) {
                        ((RefreshCallback) retrofitCallback).mo10686a(i, "服务器崩溃--");
                        ((RefreshCallback) retrofitCallback).mo10689a(i);
                    }
                } else {
                    throw new RuntimeException("can not find Method name " + str);
                }
            } catch (Throwable th) {
                Log.e(f12836a, "Retrofit enqueue error", th);
                if (z && ActiveUtil.m31536a(retrofitCallback)) {
                    RefreshCallback refreshCallback = (RefreshCallback) retrofitCallback;
                    refreshCallback.mo10686a(i, "请求网络数据出错");
                    refreshCallback.mo10689a(i);
                }
            }
        }
    }
}
