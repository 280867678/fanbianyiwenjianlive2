package tencent.p630th;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.lutube.LTMainActivity;
import com.qq.ssw.v2.nidongde.lutube.api.model.FuLaoMenuResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTDomain;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTHostsResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTMenu;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTMenuResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw6.R;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p049at.C0969e;
import tencent.p063bc.AppApiService;
import tencent.p127dc.C1535j;
import tencent.p127dc.C1551r;
import tencent.p127dc.C1565y;
import tencent.p143ds.SingleFromCallable;
import tencent.p159ec.InMemoryRepo;
import tencent.p191fc.BaseFragment;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p455ns.C3562i;
import tencent.p455ns.Tuples;
import tencent.p455ns.Unit;
import tencent.p486os.C4211b;
import tencent.p537qh.LTApi;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p627te.Channel;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p762xp.SPRepo;
import tencent.p764xr.C6840a;
import tencent.p768y0.ActivityC6903p;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.th.t */
/* loaded from: classes.dex */
public final class LTLaunchFragment extends BaseFragment {

    /* renamed from: i0 */
    public static final /* synthetic */ int f20782i0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f20783f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public int f20784g0;

    /* renamed from: h0 */
    public final OkHttpClient f20785h0;

    public LTLaunchFragment() {
        OkHttpClient.C2775b bVar = new OkHttpClient.C2775b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.m7673c(5L, timeUnit);
        bVar.m7672d(5L, timeUnit);
        bVar.m7670f(5L, timeUnit);
        bVar.f12077w = true;
        bVar.m7674b(null);
        this.f20785h0 = new OkHttpClient(bVar);
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        if (LSJUtil.m6734z(this.f20784g0)) {
            return;
        }
        if (LSJUtil.m6737w()) {
            ((ConstraintLayout) m3311c1(R.id.root)).setBackgroundResource(R.drawable.fulao_launch);
        } else {
            ((ConstraintLayout) m3311c1(R.id.root)).setBackgroundResource(R.drawable.nana_launch);
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.th.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                Pair pair;
                LTLaunchFragment tVar = LTLaunchFragment.this;
                int i = LTLaunchFragment.f20782i0;
                C5964j.m2153e(tVar, "this$0");
                Request.C2780a aVar = new Request.C2780a();
                LutubeHandler bVar = LutubeHandler.f23749a;
                if (LSJUtil.m6765A(LutubeHandler.f23750b)) {
                    str = C1551r.f7692a;
                    C5964j.m2154d(str, "{\n                AppCon…ig.HOST_URL\n            }");
                } else if (LSJUtil.m6736x(LutubeHandler.f23750b)) {
                    str = C1535j.f7610a;
                    C5964j.m2154d(str, "{\n                AppCon…ig.HOST_URL\n            }");
                } else {
                    str = C1565y.f7785c;
                    C5964j.m2154d(str, "{\n                AppCon…ig.HOST_URL\n            }");
                }
                aVar.m7657f(str);
                C2793i0 b = ((RealCall) tVar.f20785h0.mo7644a(aVar.m7662a())).m7667b();
                AbstractC2797k0 k0Var = b.f12177g;
                C5964j.m2155c(k0Var);
                String W = k0Var.m7634W();
                if (LSJUtil.m6765A(LutubeHandler.f23750b)) {
                    pair = new Pair("1Q1x0n1X3z6cIOLjNzfHoaf4CbprF322mi/ez3mky9c=", "htIGUbYr+iIm8G6nygxlIg==");
                } else if (LSJUtil.m6736x(LutubeHandler.f23750b)) {
                    pair = new Pair("nmApNwff9C569lnYpy9zi76KGG5evLfR+m+2gMixKzo=", "39+1jNW7m4BLBRBz7xDxHA==");
                } else {
                    pair = new Pair("udDpJgBubk2FzzOHUrWO1S9EK6JBCtNf1g0yDPLtJvA=", "iyKbymliChVXbf3k81mgYA==");
                }
                byte[] decode = Base64.decode((String) pair.first, 0);
                byte[] decode2 = Base64.decode((String) pair.second, 0);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(2, new SecretKeySpec(decode, "AES"), new IvParameterSpec(decode2));
                String str2 = new String(cipher.doFinal(Base64.decode(W, 2)));
                String substring = str2.substring(32, str2.length() - 32);
                b.close();
                C5964j.m2154d(substring, "decryptContent");
                return (LTHostsResponse) GsonUtil.m2231a(substring, LTHostsResponse.class);
            }
        }).m3712c(new AbstractC5961d() { // from class: tencent.th.b
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                String str;
                LTLaunchFragment tVar = LTLaunchFragment.this;
                LTHostsResponse lTHostsResponse = (LTHostsResponse) obj;
                int i = LTLaunchFragment.f20782i0;
                C5964j.m2153e(tVar, "this$0");
                C5964j.m2153e(lTHostsResponse, "it");
                String c = tVar.m3310d1("api", RxJavaPlugins.m7677n(lTHostsResponse.getApi())).m6700c();
                String c2 = tVar.m3310d1("img", RxJavaPlugins.m7677n(lTHostsResponse.getImg())).m6700c();
                if (LSJUtil.m6763C()) {
                    str = tVar.m3310d1("stream", RxJavaPlugins.m7677n(lTHostsResponse.getStream())).m6700c();
                } else {
                    List<LTDomain> stream = lTHostsResponse.getStream();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : stream) {
                        LTDomain lTDomain = (LTDomain) obj2;
                        boolean z = false;
                        if (lTDomain.getMode() != null && C0969e.m9850b(lTDomain.getMode(), "novip", false, 2)) {
                            z = true;
                        }
                        if (z) {
                            arrayList.add(obj2);
                        }
                    }
                    str = tVar.m3310d1("stream", arrayList).m6700c();
                }
                return new C3562i(c, c2, str);
            }
        }).m3712c(C5491l.f20774a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.th.i
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                String str;
                String str2;
                final LTLaunchFragment tVar = LTLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = LTLaunchFragment.f20782i0;
                C5964j.m2153e(tVar, "this$0");
                Objects.requireNonNull(LTApi.f18183a);
                if (LTApi.C4641a.f18185b == null) {
                    tVar.m3308f1();
                    return;
                }
                LutubeHandler bVar = LutubeHandler.f23749a;
                if (LSJUtil.m6737w()) {
                    str = C5964j.m2149i(LutubeHandler.f23751c, "/v1/appinfo");
                } else {
                    if (LSJUtil.m6735y()) {
                        StringBuilder T = outline.m3646T("client_version=");
                        T.append((Object) C1551r.f7696e);
                        T.append("&token=");
                        str2 = T.toString();
                    } else {
                        str2 = C5964j.m2149i("client_version=", C1565y.f7784b);
                    }
                    str = outline.m3652N(new StringBuilder(), LutubeHandler.f23751c, "/v1/appinfo2?", str2);
                }
                CompositeDisposable aVar = tVar.f9200e0;
                LTApi rVar = LTApi.C4641a.f18185b;
                C5964j.m2155c(rVar);
                aVar.mo1729c(rVar.m4521m(str).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.th.m
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj2) {
                        String str3;
                        String str4;
                        String str5;
                        final LTLaunchFragment tVar2 = LTLaunchFragment.this;
                        AbstractC2797k0 k0Var = (AbstractC2797k0) obj2;
                        int i2 = LTLaunchFragment.f20782i0;
                        C5964j.m2153e(tVar2, "this$0");
                        if (LSJUtil.m6735y()) {
                            Objects.requireNonNull(SPRepo.m1193e());
                            str3 = SPRepo.f25592c.f6189a.getString("sp_lt_token", "");
                            C5964j.m2154d(str3, "{\n                SPRepo…chLTToken()\n            }");
                        } else if (LSJUtil.m6737w()) {
                            Objects.requireNonNull(SPRepo.m1193e());
                            str3 = SPRepo.f25592c.f6189a.getString("sp_fu_lao_token_v2", "");
                            C5964j.m2154d(str3, "{\n                SPRepo…uLaoToken()\n            }");
                        } else {
                            Objects.requireNonNull(SPRepo.m1193e());
                            str3 = SPRepo.f25592c.f6189a.getString("sp_nana_token", "");
                            C5964j.m2154d(str3, "{\n                SPRepo…NaNaToken()\n            }");
                        }
                        if (str3.length() == 0) {
                            Objects.requireNonNull(LTApi.f18183a);
                            if (LTApi.C4641a.f18185b == null) {
                                tVar2.m3308f1();
                                return;
                            }
                            LutubeHandler bVar2 = LutubeHandler.f23749a;
                            int i3 = tVar2.f20784g0;
                            String uuid = UUID.randomUUID().toString();
                            C5964j.m2154d(uuid, "randomUUID().toString()");
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                byte[] digest = messageDigest.digest(("jav" + uuid + "jav").getBytes(StandardCharsets.UTF_8));
                                str4 = String.format("%0" + (digest.length * 2) + 'x', new BigInteger(1, digest));
                            } catch (Exception unused) {
                                str4 = null;
                            }
                            String str6 = Build.SERIAL;
                            C5964j.m2154d(str6, "SERIAL");
                            if (C0969e.m9851a(str6, IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN, true)) {
                                str6 = uuid;
                            }
                            String str7 = Build.MANUFACTURER;
                            String str8 = Build.MODEL;
                            String i4 = str7 != null ? C5964j.m2149i("", str7) : "";
                            if (str8 != null) {
                                i4 = C5964j.m2149i(i4, str8);
                            }
                            Map<String, String> h = C4211b.m5263h(new Tuples("device_id", uuid), new Tuples("model", i4), new Tuples("universal_id", str6), new Tuples("platform", "Android"), new Tuples("key", str4), new Tuples("path", "v1/register/token"), new Tuples("method", "POST"), new Tuples("timestamp", String.valueOf(System.currentTimeMillis() / 1000)));
                            if (LSJUtil.m6737w()) {
                                h.remove("method");
                            }
                            if (LSJUtil.m6734z(i3)) {
                                h.put("token", "");
                            }
                            String j = bVar2.m1776j(h);
                            CompositeDisposable aVar2 = tVar2.f9200e0;
                            Objects.requireNonNull(LTApi.f18183a);
                            LTApi rVar2 = LTApi.C4641a.f18185b;
                            C5964j.m2155c(rVar2);
                            LutubeHandler bVar3 = LutubeHandler.f23749a;
                            if (LSJUtil.m6737w()) {
                                str5 = C5964j.m2149i(LutubeHandler.f23751c, "/v1/register/token");
                            } else {
                                str5 = bVar3.m1779g();
                            }
                            aVar2.mo1729c(rVar2.m4528f(str5, j).m3723h(C5485f.f20768a).m3723h(C5480a.f20763a).m3723h(new AbstractC5961d() { // from class: tencent.th.c
                                @Override // tencent.p702vr.AbstractC5961d
                                public final Object apply(Object obj3) {
                                    String str9;
                                    LTLaunchFragment tVar3 = LTLaunchFragment.this;
                                    int i5 = LTLaunchFragment.f20782i0;
                                    C5964j.m2153e(tVar3, "this$0");
                                    C5964j.m2153e((Unit) obj3, "it");
                                    LutubeHandler bVar4 = LutubeHandler.f23749a;
                                    Map<String, String> h2 = C4211b.m5263h(new Tuples("path", "v1/user/init"), new Tuples("method", "POST"), new Tuples("install", "nana"), new Tuples("source", ""), new Tuples("token", bVar4.m1778h()), new Tuples("timestamp", String.valueOf(System.currentTimeMillis() / 1000)));
                                    if (LSJUtil.m6735y()) {
                                        h2.remove("install");
                                    }
                                    String j2 = bVar4.m1776j(h2);
                                    if (LSJUtil.m6763C() || LSJUtil.m6735y()) {
                                        Objects.requireNonNull(LTApi.f18183a);
                                        LTApi rVar3 = LTApi.C4641a.f18185b;
                                        C5964j.m2155c(rVar3);
                                        rVar3.m4517q(bVar4.m1779g(), j2).m3724g();
                                    }
                                    Map<String, String> h3 = C4211b.m5263h(new Tuples("path", "v1/user/info"), new Tuples("method", "POST"), new Tuples("token", bVar4.m1778h()), new Tuples("timestamp", String.valueOf(System.currentTimeMillis() / 1000)));
                                    if (LSJUtil.m6737w()) {
                                        h3.remove("method");
                                    }
                                    String j3 = bVar4.m1776j(h3);
                                    Objects.requireNonNull(LTApi.f18183a);
                                    LTApi rVar4 = LTApi.C4641a.f18185b;
                                    C5964j.m2155c(rVar4);
                                    if (LSJUtil.m6737w()) {
                                        str9 = C5964j.m2149i(LutubeHandler.f23751c, "/v1/user/info");
                                    } else {
                                        str9 = bVar4.m1779g();
                                    }
                                    rVar4.m4531c(str9, j3).m3724g();
                                    return Unit.f15028a;
                                }
                            }).m3723h(new AbstractC5961d() { // from class: tencent.th.k
                                @Override // tencent.p702vr.AbstractC5961d
                                public final Object apply(Object obj3) {
                                    LTLaunchFragment tVar3 = LTLaunchFragment.this;
                                    int i5 = LTLaunchFragment.f20782i0;
                                    C5964j.m2153e(tVar3, "this$0");
                                    C5964j.m2153e((Unit) obj3, "it");
                                    return tVar3.m3309e1();
                                }
                            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.th.r
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj3) {
                                    LTLaunchFragment tVar3 = LTLaunchFragment.this;
                                    List<Channel> list = (List) obj3;
                                    int i5 = LTLaunchFragment.f20782i0;
                                    C5964j.m2153e(tVar3, "this$0");
                                    if (list.isEmpty()) {
                                        tVar3.m3308f1();
                                        return;
                                    }
                                    C5964j.m2154d(list, "it");
                                    tVar3.m3307g1(list);
                                }
                            }, new AbstractC5960c() { // from class: tencent.th.p
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj3) {
                                    LTLaunchFragment tVar3 = LTLaunchFragment.this;
                                    Throwable th = (Throwable) obj3;
                                    int i5 = LTLaunchFragment.f20782i0;
                                    C5964j.m2153e(tVar3, "this$0");
                                    tVar3.m3308f1();
                                }
                            }, C6840a.f25595b, C6840a.f25596c));
                            return;
                        }
                        LutubeHandler.f23749a.m1774l(str3);
                        AppApiService.C1054a aVar3 = AppApiService.f6004a;
                        SingleFromCallable bVar4 = new SingleFromCallable(new Callable() { // from class: tencent.th.h
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                LTLaunchFragment tVar3 = LTLaunchFragment.this;
                                int i5 = LTLaunchFragment.f20782i0;
                                C5964j.m2153e(tVar3, "this$0");
                                return tVar3.m3309e1();
                            }
                        });
                        C5964j.m2154d(bVar4, "fromCallable {\n         …teChannel()\n            }");
                        aVar3.m9673a(bVar4).m3709f(new AbstractC5960c() { // from class: tencent.th.d
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj3) {
                                LTLaunchFragment tVar3 = LTLaunchFragment.this;
                                List<Channel> list = (List) obj3;
                                int i5 = LTLaunchFragment.f20782i0;
                                C5964j.m2153e(tVar3, "this$0");
                                if (list.isEmpty()) {
                                    tVar3.m3308f1();
                                    return;
                                }
                                C5964j.m2154d(list, "it");
                                tVar3.m3307g1(list);
                            }
                        }, new AbstractC5960c() { // from class: tencent.th.q
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj3) {
                                LTLaunchFragment tVar3 = LTLaunchFragment.this;
                                Throwable th = (Throwable) obj3;
                                int i5 = LTLaunchFragment.f20782i0;
                                C5964j.m2153e(tVar3, "this$0");
                                tVar3.m3308f1();
                            }
                        });
                    }
                }, new AbstractC5960c() { // from class: tencent.th.e
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj2) {
                        LTLaunchFragment tVar2 = LTLaunchFragment.this;
                        int i2 = LTLaunchFragment.f20782i0;
                        C5964j.m2153e(tVar2, "this$0");
                        ((Throwable) obj2).printStackTrace();
                        tVar2.m3308f1();
                    }
                }, C6840a.f25595b, C6840a.f25596c));
            }
        }, new AbstractC5960c() { // from class: tencent.th.n
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                LTLaunchFragment tVar = LTLaunchFragment.this;
                int i = LTLaunchFragment.f20782i0;
                C5964j.m2153e(tVar, "this$0");
                ((Throwable) obj).printStackTrace();
                tVar.m3308f1();
            }
        }));
    }

    /* renamed from: c1 */
    public View m3311c1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20783f0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d1 */
    public final Tuples<String, Boolean> m3310d1(String str, List<LTDomain> list) {
        for (LTDomain lTDomain : list) {
            String url = lTDomain.getUrl();
            Request.C2780a aVar = new Request.C2780a();
            aVar.m7657f(C5964j.m2149i(url, "/speed.html"));
            aVar.m7661b("User-Agent", InMemoryRepo.m8890a().f8449a);
            boolean z = false;
            try {
                C2793i0 b = ((RealCall) this.f20785h0.mo7644a(aVar.m7662a())).m7667b();
                int i = b.f12173c;
                if (i == 200 || i == 302) {
                    z = true;
                }
                b.close();
            } catch (Exception unused) {
            }
            Tuples<String, Boolean> fVar = new Tuples<>(url, Boolean.valueOf(z));
            if (fVar.m6699d().booleanValue()) {
                return fVar;
            }
        }
        throw new IllegalArgumentException(C5964j.m2149i(str, " test failed"));
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: e1 */
    public final List<Channel> m3309e1() {
        final ArrayList arrayList = new ArrayList();
        if (LSJUtil.m6737w()) {
            Objects.requireNonNull(LTApi.f18183a);
            LTApi rVar = LTApi.C4641a.f18185b;
            C5964j.m2155c(rVar);
            rVar.m4522l(LutubeHandler.f23749a.m1785a()).m3723h(new AbstractC5961d() { // from class: tencent.th.g
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    List<LTMenu> list;
                    List list2 = arrayList;
                    LTResponse lTResponse = (LTResponse) obj;
                    int i = LTLaunchFragment.f20782i0;
                    C5964j.m2153e(list2, "$menus");
                    C5964j.m2153e(lTResponse, "it");
                    if (LSJUtil.m6738v()) {
                        list = ((FuLaoMenuResponse) lTResponse.getResponse()).getMenus().getCover();
                    } else {
                        list = ((FuLaoMenuResponse) lTResponse.getResponse()).getMenus().getUncover();
                    }
                    for (LTMenu lTMenu : list) {
                        String menu_name = lTMenu.getMenu_name();
                        String valueOf = !C5964j.m2157a(lTMenu.getMenu_name(), "热门") ? String.valueOf(lTMenu.getMenu_id()) : C1551r.f7700i;
                        C5964j.m2154d(valueOf, "if (it.menu_name != \"热门\"…onfig.LT_PAIHANG_TAB_PATH");
                        list2.add(new Channel(menu_name, valueOf));
                    }
                    return Unit.f15028a;
                }
            }).m3724g();
        } else {
            Objects.requireNonNull(LTApi.f18183a);
            LTApi rVar2 = LTApi.C4641a.f18185b;
            C5964j.m2155c(rVar2);
            LutubeHandler bVar = LutubeHandler.f23749a;
            rVar2.m4525i(bVar.m1779g(), bVar.m1785a()).m3723h(new AbstractC5961d() { // from class: tencent.th.j
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    List<LTMenu> list;
                    List list2 = arrayList;
                    LTResponse lTResponse = (LTResponse) obj;
                    int i = LTLaunchFragment.f20782i0;
                    C5964j.m2153e(list2, "$menus");
                    C5964j.m2153e(lTResponse, "it");
                    if (LSJUtil.m6738v()) {
                        list = ((LTMenuResponse) lTResponse.getResponse()).getMenus().getLong();
                    } else {
                        list = ((LTMenuResponse) lTResponse.getResponse()).getMenus().getShort();
                    }
                    for (LTMenu lTMenu : list) {
                        String menu_name = lTMenu.getMenu_name();
                        String valueOf = !C5964j.m2157a(lTMenu.getMenu_name(), "排行") ? String.valueOf(lTMenu.getMenu_id()) : C1551r.f7700i;
                        C5964j.m2154d(valueOf, "if (it.menu_name != \"排行\"…onfig.LT_PAIHANG_TAB_PATH");
                        list2.add(new Channel(menu_name, valueOf));
                    }
                    return Unit.f15028a;
                }
            }).m3724g();
        }
        return arrayList;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f20784g0 = m948L0().getInt("key_activity_param_platform");
    }

    /* renamed from: f1 */
    public final void m3308f1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    /* renamed from: g1 */
    public final void m3307g1(List<Channel> list) {
        ActivityC6903p K0 = m950K0();
        C5964j.m2154d(K0, "requireActivity()");
        int i = this.f20784g0;
        C5964j.m2153e(K0, "activity");
        C5964j.m2153e(list, "channels");
        Intent intent = new Intent(K0, LTMainActivity.class);
        intent.putExtra("key_activity_param_platform", i);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        for (Channel aVar : list) {
            arrayList.add(aVar);
        }
        intent.putParcelableArrayListExtra("key_activity_param_1", arrayList);
        m926W0(intent);
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20783f0.clear();
    }
}
