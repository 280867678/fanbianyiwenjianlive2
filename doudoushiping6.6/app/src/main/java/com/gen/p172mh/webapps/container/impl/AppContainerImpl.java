package com.gen.p172mh.webapps.container.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.NotificationCompat;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.alipay.sdk.p086g.C2773a;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.build.AbstractC5719c;
import com.gen.p172mh.webapps.build.C5718b;
import com.gen.p172mh.webapps.build.tabbar.AbstractC5720a;
import com.gen.p172mh.webapps.build.tabbar.C5721b;
import com.gen.p172mh.webapps.container.BaseContainerFragment;
import com.gen.p172mh.webapps.container.impl.AppContainerImpl;
import com.gen.p172mh.webapps.listener.AppController;
import com.gen.p172mh.webapps.listener.ITabBarOperation;
import com.gen.p172mh.webapps.listener.ImageCallBack;
import com.gen.p172mh.webapps.listener.PageLoadFinishListener;
import com.gen.p172mh.webapps.listener.WebAppCallBack;
import com.gen.p172mh.webapps.pugins.C5771j;
import com.gen.p172mh.webapps.server.worker.AppRuntime;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.gen.p172mh.webapps.utils.Utils;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import io.fabric.sdk.android.services.settings.C17720u;
import io.reactivex.annotations.AbstractC17760g;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import javax.xml.transform.OutputKeys;

/* renamed from: com.gen.mh.webapps.container.impl.AppContainerImpl */
/* loaded from: classes4.dex */
public class AppContainerImpl extends BaseContainerFragment {

    /* renamed from: r */
    static int f16722r = 696593;

    /* renamed from: i */
    AppRuntime f16724i;

    /* renamed from: j */
    String f16725j;

    /* renamed from: k */
    FrameLayout f16726k;

    /* renamed from: l */
    List<String> f16727l;

    /* renamed from: o */
    C5718b f16730o;

    /* renamed from: q */
    boolean f16732q;

    /* renamed from: t */
    Map f16734t;

    /* renamed from: u */
    LinearLayout f16735u;

    /* renamed from: v */
    LinearLayout f16736v;

    /* renamed from: x */
    int f16738x;

    /* renamed from: y */
    AbstractC5720a f16739y;

    /* renamed from: m */
    List<String> f16728m = Arrays.asList("wxml", "axml", "swan");

    /* renamed from: n */
    List<String> f16729n = Arrays.asList("css", "wxss", "acss");

    /* renamed from: p */
    Map f16731p = new HashMap();

    /* renamed from: s */
    boolean f16733s = false;

    /* renamed from: w */
    boolean f16737w = false;

    /* renamed from: z */
    AppController f16740z = new C57281();

    /* renamed from: A */
    WebAppCallBack f16723A = new C57342();

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: j */
    public void mo51544j() {
        super.mo51544j();
        mo51564a(new C5771j(this.f16723A));
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: o */
    public void mo51540o() {
        Logger.m51443e("initWorkUnity");
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (this.f16724i == null) {
            this.f16724i = new AppRuntime(this.f16718e, this.f16718e.getHandler(), this.f16740z);
        }
        this.f16718e.initializerPlugins();
        this.f16718e.initializerUnitObject();
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        if (this.f16726k == null) {
            this.f16735u = new LinearLayout(viewGroup.getContext());
            this.f16735u.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            this.f16735u.setOrientation(1);
            this.f16726k = new FrameLayout(viewGroup.getContext());
            this.f16726k.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            new LayoutTransition();
            this.f16738x = Utils.displaymetrics(getActivity()).widthPixels;
            this.f16735u.addView(this.f16726k);
            this.f16736v = new LinearLayout(getContext());
            this.f16736v.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Utils.d2p(viewGroup.getContext(), 60)));
            this.f16736v.setVisibility(8);
            this.f16735u.addView(this.f16736v);
        }
        return this.f16735u;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onViewCreated(@AbstractC0208af View view, @AbstractC0209ag Bundle bundle) {
        super.onViewCreated(view, bundle);
        List<String> list = this.f16727l;
        if (list != null) {
            this.f16724i.setPageList(list);
        }
        if (this.f16725j != null) {
            Logger.m51440i("AppFragment", "onViewCreated" + this.f16725j);
            this.f16724i.start(this.f16725j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapps.container.impl.AppContainerImpl$1 */
    /* loaded from: classes4.dex */
    public class C57281 implements AppController {
        C57281() {
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void setData(final String str) {
            final WebEngine currentWebEngine = AppContainerImpl.this.f16724i.getCurrentWebEngine();
            AppContainerImpl.this.f16718e.getHandler().post(new Runnable() { // from class: com.gen.mh.webapps.container.impl.-$$Lambda$AppContainerImpl$1$U6JOqeWzzWITN51durCBanngHEc
                @Override // java.lang.Runnable
                public final void run() {
                    AppContainerImpl.C57281.m51536a(WebEngine.this, str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m51536a(WebEngine webEngine, String str) {
            webEngine.loadUrl("javascript:Bridge._$setData(" + str + ")");
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void setComponentData(final String str, final String str2) {
            final WebEngine currentWebEngine = AppContainerImpl.this.f16724i.getCurrentWebEngine();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            AppContainerImpl.this.f16718e.getHandler().post(new Runnable() { // from class: com.gen.mh.webapps.container.impl.-$$Lambda$AppContainerImpl$1$AHO0xpoBnLHCP_QsPbDfO1_X10Y
                @Override // java.lang.Runnable
                public final void run() {
                    AppContainerImpl.C57281.m51534a(WebEngine.this, str, str2, countDownLatch);
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m51534a(WebEngine webEngine, String str, String str2, CountDownLatch countDownLatch) {
            webEngine.loadUrl("javascript:Bridge._setData('" + str + "','" + str2 + "')");
            countDownLatch.countDown();
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void handlePageData(String str, Object obj) {
            HashMap hashMap = new HashMap();
            hashMap.put("_title", "");
            hashMap.put("data", obj);
            StringBuilder sb = new StringBuilder();
            sb.append("p_");
            int i = AppContainerImpl.f16722r;
            AppContainerImpl.f16722r = i + 1;
            sb.append(i);
            hashMap.put("pageID", sb.toString());
            hashMap.put("url", str);
            HashMap hashMap2 = new HashMap();
            hashMap2.put(C17720u.f56329b, "http://" + ResourcesLoader.WORK_HOST + "/_res_/");
            hashMap2.put("tmp", "http://" + ResourcesLoader.WORK_HOST + "/_tmp_/");
            hashMap.put("urls", hashMap2);
            HashMap hashMap3 = new HashMap();
            hashMap.put("contents", hashMap3);
            HashMap hashMap4 = new HashMap();
            hashMap.put("usingComponents", hashMap4);
            AppRuntime appRuntime = AppContainerImpl.this.f16724i;
            hashMap.put("baseStyle", appRuntime.loadDataFromPath(AppContainerImpl.this.f16718e.getDefaultsPath() + "/app.css"));
            File file = new File(AppContainerImpl.this.f16718e.getWorkPath());
            boolean z = false;
            if (file.exists() && file.isDirectory()) {
                File[] listFiles = file.listFiles();
                int length = listFiles.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    File file2 = listFiles[i2];
                    String name = file2.getName();
                    if (AppContainerImpl.this.f16729n.contains(name.substring(name.lastIndexOf(".") + 1))) {
                        hashMap.put(C6639b.f21512h, AppContainerImpl.this.f16724i.compileCss(file2.getAbsolutePath(), null, false));
                        break;
                    }
                    i2++;
                }
            }
            AppContainerImpl.this.m51559a(str, hashMap3, hashMap4, false);
            Map map = AppContainerImpl.this.f16731p;
            if (AppContainerImpl.this.f16724i.getPageStack().size() == 1) {
                z = true;
            }
            map.put("isHome", Boolean.valueOf(z));
            AppContainerImpl.this.f16724i.render(hashMap);
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void renderPage(Map<String, String> map) {
            AppContainerImpl appContainerImpl = AppContainerImpl.this;
            appContainerImpl.f16730o = new C5718b(appContainerImpl.getContext());
            AbstractC5719c a = AppContainerImpl.this.f16730o.m51601a(AppContainerImpl.this.f16732q).mo51600a(AppContainerImpl.this.f16733s, AppContainerImpl.this.f16731p).mo51602a(AppContainerImpl.this.f16734t).mo51603a(AppContainerImpl.this.f16738x).mo51604a();
            if (AppContainerImpl.this.f16733s) {
                a.mo51598a().setBackClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapps.container.impl.-$$Lambda$AppContainerImpl$1$2oQpz4Hy_LgtGru72vQsXbvQyPA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AppContainerImpl.C57281.this.m51537a(view);
                    }
                });
            }
            AppContainerImpl.this.f16724i.addWebPanel(a);
            WebEngine c = a.mo51591c();
            if (!(c == null || AppContainerImpl.this.f16726k == null)) {
                c.addJavascriptInterface(new C5736a(), "_event");
                a.mo51593b().setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.gen.mh.webapps.container.impl.AppContainerImpl.1.1
                    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
                    public void onRefresh() {
                        AppContainerImpl.this.f16724i.onRefresh();
                    }
                });
                c.loadDataWithBaseURL(map.get("baseUrl"), map.get("data"), map.get("mimeType"), map.get(OutputKeys.ENCODING), map.get("historyUrl"));
                c.setPageLoadFinishCallBack(new PageLoadFinishListener() { // from class: com.gen.mh.webapps.container.impl.AppContainerImpl.1.2
                    @Override // com.gen.p172mh.webapps.listener.PageLoadFinishListener
                    public void onLoadPageError(RuntimeException runtimeException) {
                    }

                    @Override // com.gen.p172mh.webapps.listener.PageLoadFinishListener
                    public void onLoadPageFinish(String str) {
                        AppContainerImpl.this.f16718e.loadComplete(1);
                    }
                });
            }
            AppContainerImpl.this.f16726k.addView(a.mo51590e());
            boolean z = true;
            if (AppContainerImpl.this.f16724i.getPageStack().size() != 1) {
                z = false;
            }
            a.mo51594a(z, new AnimatorListenerAdapter() { // from class: com.gen.mh.webapps.container.impl.AppContainerImpl.1.3
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator, boolean z2) {
                    AppContainerImpl.this.f16736v.setVisibility(AppContainerImpl.this.f16737w ? 0 : 8);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m51537a(View view) {
            AppContainerImpl.this.m51538r();
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void onCallBack(String str, String str2, Object obj) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final WebEngine currentWebEngine = AppContainerImpl.this.f16724i.getCurrentWebEngine();
            final String format = String.format("javascript:Bridge.%s('%s',%s)", str, str2, obj);
            AppContainerImpl.this.f16718e.getHandler().post(new Runnable() { // from class: com.gen.mh.webapps.container.impl.-$$Lambda$AppContainerImpl$1$-VoA-O1QcIFBLSwYA5eSON0xmpE
                @Override // java.lang.Runnable
                public final void run() {
                    AppContainerImpl.C57281.m51533a(WebEngine.this, format, countDownLatch);
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m51533a(WebEngine webEngine, String str, CountDownLatch countDownLatch) {
            webEngine.loadUrl(str);
            countDownLatch.countDown();
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void checkTabBar(String str) {
            AppContainerImpl appContainerImpl = AppContainerImpl.this;
            appContainerImpl.f16737w = false;
            if (!(appContainerImpl.f16734t == null || AppContainerImpl.this.f16734t.size() <= 0 || AppContainerImpl.this.f16734t.get("list") == null)) {
                for (Map map : (List) AppContainerImpl.this.f16734t.get("list")) {
                    if (str.contains(map.get("pagePath").toString())) {
                        AppContainerImpl.this.f16737w = true;
                    }
                }
            }
            if (AppContainerImpl.this.f16736v != null && AppContainerImpl.this.f16739y == null) {
                AppContainerImpl.this.f16739y = new C5721b();
                AppContainerImpl.this.f16739y.mo51584a(new ITabBarOperation() { // from class: com.gen.mh.webapps.container.impl.AppContainerImpl.1.4
                    @Override // com.gen.p172mh.webapps.listener.ITabBarOperation
                    public void loadIcon(String str2, ImageCallBack<Drawable> imageCallBack) {
                        AppContainerImpl.this.f16718e.loadImage(str2, imageCallBack);
                    }

                    @Override // com.gen.p172mh.webapps.listener.ITabBarOperation
                    public void onClick(int i, String str2) {
                        AppContainerImpl.this.m51538r();
                        AppContainerImpl.this.f16723A.navigateTo(str2);
                    }
                });
                if (AppContainerImpl.this.f16734t != null) {
                    AppContainerImpl.this.f16739y.mo51585a(AppContainerImpl.this.f16736v, AppContainerImpl.this.f16734t);
                }
            }
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void showTabBar(boolean z, boolean z2) {
            if (!z || AppContainerImpl.this.f16736v.getVisibility() != 0) {
                int i = 8;
                if (!z && AppContainerImpl.this.f16736v.getVisibility() == 8) {
                    return;
                }
                if (!z2) {
                    LinearLayout linearLayout = AppContainerImpl.this.f16736v;
                    if (z) {
                        i = 0;
                    }
                    linearLayout.setVisibility(i);
                } else if (z) {
                    ObjectAnimator.ofFloat(AppContainerImpl.this.f16736v, "translationY", 240.0f, 0.0f).start();
                    AppContainerImpl.this.f16736v.setVisibility(0);
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(AppContainerImpl.this.f16736v, "translationY", 0.0f, 240.0f);
                    ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.gen.mh.webapps.container.impl.AppContainerImpl.1.5
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator, boolean z3) {
                            AppContainerImpl.this.f16736v.setVisibility(8);
                        }
                    });
                    ofFloat.start();
                }
            }
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void showTabBarRedDot(boolean z, int i) {
            if (AppContainerImpl.this.f16739y != null) {
                AppContainerImpl.this.f16739y.mo51583a(z, i);
            }
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void setTabBarBadge(boolean z, int i, String str) {
            if (AppContainerImpl.this.f16739y != null) {
                AppContainerImpl.this.f16739y.mo51582a(z, i, str);
            }
        }

        @Override // com.gen.p172mh.webapps.listener.AppController
        public void selectComponent(final String str) {
            final String str2 = "selectComponent_" + new Date().getTime();
            final WebEngine currentWebEngine = AppContainerImpl.this.f16724i.getCurrentWebEngine();
            AppContainerImpl.this.f16718e.getHandler().post(new Runnable() { // from class: com.gen.mh.webapps.container.impl.-$$Lambda$AppContainerImpl$1$T2UPzFj-tp38GdsLs8-XDA9ENTw
                @Override // java.lang.Runnable
                public final void run() {
                    AppContainerImpl.C57281.m51535a(WebEngine.this, str, str2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m51535a(WebEngine webEngine, String str, String str2) {
            webEngine.loadUrl("javascript:Bridge._$invoke('selectComponent','" + str + "','" + str2 + "')");
        }
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: q */
    public AppController mo51539q() {
        return this.f16740z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapps.container.impl.AppContainerImpl$2 */
    /* loaded from: classes4.dex */
    public class C57342 implements WebAppCallBack {
        C57342() {
        }

        @Override // com.gen.p172mh.webapps.listener.WebAppCallBack
        public void navigateTo(String str) {
            if (AppContainerImpl.this.f16724i != null) {
                HashMap hashMap = new HashMap();
                if (str.contains("?")) {
                    String[] split = str.split("[?]");
                    String str2 = split[0];
                    if (split.length > 1 && split[1] != null) {
                        String[] split2 = split[1].split(C2773a.f5664b);
                        if (split2.length > 0) {
                            for (String str3 : split2) {
                                if (str3.contains("=")) {
                                    String[] split3 = str3.split("=");
                                    hashMap.put(split3[0], split3[1]);
                                }
                            }
                        }
                    }
                    str = str2;
                }
                if (!str.startsWith("/")) {
                    try {
                        String replace = new File(new File(AppContainerImpl.this.f16724i.getPageStack().peek().m51517a()).getParent(), str).getCanonicalPath().replace(new File(AppContainerImpl.this.f16718e.getWorkPath()).getCanonicalPath(), "");
                        Logger.m51442e("navigateTo", replace);
                        str = replace;
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    AppContainerImpl.this.f16724i.loadPage(str, hashMap);
                    return;
                }
                AppContainerImpl.this.f16724i.loadPage(str, hashMap);
            }
        }

        @Override // com.gen.p172mh.webapps.listener.WebAppCallBack
        public void onRefresh(boolean z) {
            AppContainerImpl.this.f16724i.getCurrentRefresh().setRefreshing(z);
        }

        @Override // com.gen.p172mh.webapps.listener.WebAppCallBack
        public void scroll(int i, int i2) {
            AppContainerImpl.this.f16724i.getCurrentWebEngine().provideView().scrollBy(0, i);
        }

        @Override // com.gen.p172mh.webapps.listener.WebAppCallBack
        public void navigateBack(int i) {
            if (i >= AppContainerImpl.this.f16724i.getPageStack().size()) {
                i = AppContainerImpl.this.f16724i.getPageStack().size() - 1;
            }
            while (i > 0) {
                AppContainerImpl.this.m51538r();
                i--;
            }
        }

        @Override // com.gen.p172mh.webapps.listener.WebAppCallBack
        public void emit(String str, List<String> list) {
            AppContainerImpl.this.f16724i.emit(str, list);
        }

        @Override // com.gen.p172mh.webapps.listener.WebAppCallBack
        public void reLaunch(final String str) {
            AppContainerImpl.this.f16718e.getHandler().post(new Runnable() { // from class: com.gen.mh.webapps.container.impl.-$$Lambda$AppContainerImpl$2$mFCL-QkZJMzfqNs3lxpvlkbX_XI
                @Override // java.lang.Runnable
                public final void run() {
                    AppContainerImpl.C57342.this.m51532a(str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m51532a(String str) {
            AppContainerImpl.this.m51557a(false);
            navigateTo(str);
        }

        @Override // com.gen.p172mh.webapps.listener.WebAppCallBack
        public void redirectTo(String str) {
            AppContainerImpl.this.m51553b(false);
            navigateTo(str);
        }
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51527a(String str, String str2) {
        this.f16725j = str;
        AppRuntime appRuntime = this.f16724i;
        if (appRuntime != null) {
            appRuntime.start(this.f16725j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m51559a(String str, Map<String, Object> map, Map<String, Object> map2, boolean z) throws RuntimeException {
        File file;
        File[] listFiles;
        if (str.startsWith("http")) {
            file = this.f16724i.loadFileFromUrl(str.substring(0, str.lastIndexOf("/")));
        } else {
            file = new File(this.f16718e.getWorkPath() + str.substring(0, str.lastIndexOf("/")));
        }
        if (!file.exists() || !file.isDirectory()) {
            Logger.m51443e("nothing happen");
            throw new RuntimeException("target file not exist");
        }
        File file2 = null;
        File file3 = null;
        File file4 = null;
        for (File file5 : file.listFiles()) {
            String a = m51560a(file5.getName());
            if (this.f16728m.contains(a)) {
                file2 = file5;
            } else if (this.f16729n.contains(a)) {
                file3 = file5;
            } else if (a.contains("json")) {
                file4 = file5;
            }
        }
        if (!map.containsKey(str)) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("type", m51560a(file2.getName()));
            hashMap2.put(C16398a.f51310e, this.f16724i.loadDataFromPath(file2.getPath()));
            hashMap.put("template", hashMap2);
            HashMap hashMap3 = new HashMap();
            if (file3 != null) {
                hashMap3.put("type", m51560a(file3.getName()));
                hashMap3.put(C16398a.f51310e, this.f16724i.compileCss(file3.getPath(), str, z));
                hashMap.put(C6639b.f21512h, hashMap3);
            }
            map.put(str, hashMap);
        }
        if (file4 != null && file4.exists()) {
            Map map3 = (Map) new Gson().fromJson(this.f16724i.loadDataFromPath(file4.getPath()), (Class<Object>) Map.class);
            if (map3.get("navigationBarTitleText") != null) {
                this.f16731p.put("navigationBarTitleText", map3.get("navigationBarTitleText").toString());
            }
            if (map3.get("usingComponents") != null) {
                Map map4 = (Map) map3.get("usingComponents");
                for (String str2 : map4.keySet()) {
                    String str3 = (String) map4.get(str2);
                    try {
                        HashMap hashMap4 = new HashMap();
                        if (!str3.startsWith("/")) {
                            str3 = new File(file.getAbsolutePath(), str3).getCanonicalPath().replace(new File(this.f16718e.getWorkPath()).getCanonicalPath(), "");
                        }
                        hashMap4.put("path", str3);
                        HashMap hashMap5 = new HashMap();
                        hashMap4.put("usingComponents", hashMap5);
                        map2.put(str2, hashMap4);
                        m51559a(str3, map, hashMap5, true);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: k */
    public void mo51542k() {
        super.mo51542k();
        if (this.f16724i.getPageStack().size() > 1) {
            m51538r();
        } else {
            this.f16718e.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m51557a(boolean z) {
        int size = this.f16724i.getPageStack().size();
        for (int i = 0; i < size; i++) {
            m51553b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m51538r() {
        m51553b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m51553b(boolean z) {
        if (z) {
            boolean z2 = true;
            if (this.f16726k.getChildCount() != 1) {
                z2 = false;
            }
            final AbstractC5719c d = this.f16724i.getPageStack().peek().m51511d();
            this.f16724i.pop(false);
            d.mo51592b(z2, new AnimatorListenerAdapter() { // from class: com.gen.mh.webapps.container.impl.AppContainerImpl.3
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator, boolean z3) {
                    AppContainerImpl.this.f16726k.removeView(d.mo51590e());
                    d.mo51589f();
                    if (AppContainerImpl.this.f16734t != null && AppContainerImpl.this.f16736v != null) {
                        AppContainerImpl.this.f16740z.checkTabBar(AppContainerImpl.this.f16724i.getPageStack().peek().m51517a());
                        if (AppContainerImpl.this.f16737w) {
                            AppContainerImpl.this.f16736v.setVisibility(0);
                        }
                    }
                }
            });
            return;
        }
        AbstractC5719c d2 = this.f16724i.getPageStack().peek().m51511d();
        this.f16724i.pop(false);
        this.f16726k.removeView(d2.mo51590e());
        d2.mo51589f();
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: f */
    public Hashtable<String, Plugin> mo51549f() {
        AppRuntime appRuntime = this.f16724i;
        if (appRuntime != null) {
            return appRuntime.getPlugins();
        }
        return super.mo51549f();
    }

    /* renamed from: a */
    public String m51560a(String str) {
        return str.substring(str.lastIndexOf(".") + 1);
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51558a(Map map) {
        super.mo51558a(map);
        if (map.get("window") != null) {
            Map map2 = (Map) map.get("window");
            boolean z = true;
            this.f16732q = map2.get("enablePullDownRefresh") != null && ((Boolean) map2.get("enablePullDownRefresh")).booleanValue();
            if (map2.get("navigationStyle") != null && map2.get("navigationStyle").equals(AbstractC17760g.f56393b)) {
                z = false;
            }
            this.f16733s = z;
            if (this.f16733s) {
                this.f16731p = map2;
            }
        }
        if (map.get("tabBar") != null) {
            this.f16734t = (Map) map.get("tabBar");
            AbstractC5720a aVar = this.f16739y;
            if (aVar != null) {
                aVar.mo51585a(this.f16726k, this.f16734t);
            }
        }
        this.f16727l = (List) map.get("pages");
        AppRuntime appRuntime = this.f16724i;
        if (appRuntime != null) {
            appRuntime.setPageList(this.f16727l);
        }
    }

    /* renamed from: b */
    void m51554b(Map map) {
        if (map.get("data") != null) {
            Map map2 = (Map) new Gson().fromJson(map.get("data").toString(), (Class<Object>) Map.class);
            if ("self".equals(map2.get("target").toString()) && "navigate".equals(map2.get("open-type").toString())) {
                this.f16723A.navigateTo(map2.get("url").toString());
            }
        }
    }

    @Override // com.gen.p172mh.webapps.container.BaseContainerFragment, com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51564a(Plugin plugin) {
        plugin.webViewFragment = this.f16718e;
        AppRuntime appRuntime = this.f16724i;
        plugin.executor = appRuntime;
        appRuntime.getPlugins().put(plugin.getName(), plugin);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: p */
    public void mo51520p() {
        AppRuntime appRuntime = this.f16724i;
        if (appRuntime != null) {
            appRuntime.release();
        }
        C5718b bVar = this.f16730o;
        if (bVar != null) {
            bVar.m51599b();
            this.f16730o = null;
        }
        LinearLayout linearLayout = this.f16735u;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.f16735u = null;
        }
        LinearLayout linearLayout2 = this.f16736v;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
            this.f16736v = null;
        }
        FrameLayout frameLayout = this.f16726k;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.f16726k = null;
        }
        AbstractC5720a aVar = this.f16739y;
        if (aVar != null) {
            aVar.mo51588a();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: com.gen.mh.webapps.container.impl.AppContainerImpl$a */
    /* loaded from: classes4.dex */
    public class C5736a {
        public C5736a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
            if (r0 == 1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
            if (r0 == 2) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
            m51529b(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
            m51531a(r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
            return;
         */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void _dispatchMessage(java.lang.String r6, java.lang.String r7) {
            /*
                r5 = this;
                java.lang.String r0 = "type"
                com.gen.p172mh.webapps.utils.Logger.m51440i(r0, r6)
                java.lang.String r0 = "_dispatchMessage"
                com.gen.p172mh.webapps.utils.Logger.m51440i(r0, r7)
                com.gen.mh.webapps.container.impl.AppContainerImpl r0 = com.gen.p172mh.webapps.container.impl.AppContainerImpl.this
                com.gen.mh.webapps.server.worker.AppRuntime r0 = r0.f16724i
                if (r0 != 0) goto L16
                java.lang.String r6 = "runtime init error"
                com.gen.p172mh.webapps.utils.Logger.m51443e(r6)
                return
            L16:
                r0 = -1
                int r1 = r6.hashCode()     // Catch: java.lang.Exception -> L71
                r2 = -1183693704(0xffffffffb9724478, float:-2.3104425E-4)
                r3 = 2
                r4 = 1
                if (r1 == r2) goto L41
                r2 = 3446944(0x3498a0, float:4.830197E-39)
                if (r1 == r2) goto L37
                r2 = 106934957(0x65fb2ad, float:4.207291E-35)
                if (r1 == r2) goto L2d
                goto L4a
            L2d:
                java.lang.String r1 = "print"
                boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L71
                if (r6 == 0) goto L4a
                r0 = 2
                goto L4a
            L37:
                java.lang.String r1 = "post"
                boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L71
                if (r6 == 0) goto L4a
                r0 = 0
                goto L4a
            L41:
                java.lang.String r1 = "invoke"
                boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L71
                if (r6 == 0) goto L4a
                r0 = 1
            L4a:
                if (r0 == 0) goto L59
                if (r0 == r4) goto L55
                if (r0 == r3) goto L51
                goto L75
            L51:
                r5.m51529b(r7)     // Catch: java.lang.Exception -> L71
                goto L75
            L55:
                r5.m51531a(r7)     // Catch: java.lang.Exception -> L71
                goto L75
            L59:
                com.google.gson.Gson r6 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L71
                r6.<init>()     // Catch: java.lang.Exception -> L71
                com.gen.mh.webapps.container.impl.AppContainerImpl$a$1 r0 = new com.gen.mh.webapps.container.impl.AppContainerImpl$a$1     // Catch: java.lang.Exception -> L71
                r0.<init>()     // Catch: java.lang.Exception -> L71
                java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L71
                java.lang.Object r6 = r6.fromJson(r7, r0)     // Catch: java.lang.Exception -> L71
                java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Exception -> L71
                r5.m51530a(r6)     // Catch: java.lang.Exception -> L71
                goto L75
            L71:
                r6 = move-exception
                r6.printStackTrace()
            L75:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.gen.p172mh.webapps.container.impl.AppContainerImpl.C5736a._dispatchMessage(java.lang.String, java.lang.String):void");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        public void m51530a(Map map) {
            char c;
            String obj = map.get("type").toString();
            switch (obj.hashCode()) {
                case -1821010580:
                    if (obj.equals("create-component")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -934978833:
                    if (obj.equals("ready2")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3045982:
                    if (obj.equals(NotificationCompat.CATEGORY_CALL)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 2102494577:
                    if (obj.equals("navigate")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                AppContainerImpl.this.f16724i.onPageReady();
            } else if (c == 1) {
                AppContainerImpl.this.f16724i.call(map);
            } else if (c == 2) {
                AppContainerImpl.this.f16724i.createComponent(map);
            } else if (c == 3) {
                AppContainerImpl.this.m51554b(map);
            }
        }

        /* renamed from: a */
        public void m51531a(String str) {
            Logger.m51440i("invokeMessage", str);
        }

        /* renamed from: b */
        public void m51529b(String str) {
            Logger.m51440i("printMessage", str);
        }
    }
}
