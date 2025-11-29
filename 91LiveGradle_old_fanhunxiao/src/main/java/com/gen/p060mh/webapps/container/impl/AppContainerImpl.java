package com.gen.p060mh.webapps.container.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p002v4.app.NotificationCompat;
import android.support.p002v4.widget.SwipeRefreshLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.build.PagePanelBuilder;
import com.gen.p060mh.webapps.build.Panel;
import com.gen.p060mh.webapps.build.tabbar.TabBar;
import com.gen.p060mh.webapps.build.tabbar.TabBarImpl;
import com.gen.p060mh.webapps.container.BaseContainerFragment;
import com.gen.p060mh.webapps.container.impl.AppContainerImpl;
import com.gen.p060mh.webapps.listener.AppController;
import com.gen.p060mh.webapps.listener.ITabBarOperation;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.listener.ImageCallBack;
import com.gen.p060mh.webapps.listener.PageLoadFinishListener;
import com.gen.p060mh.webapps.listener.WebAppCallBack;
import com.gen.p060mh.webapps.pugins.WebAppPlugin;
import com.gen.p060mh.webapps.server.worker.AppRuntime;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.ResourcesLoader;
import com.gen.p060mh.webapps.utils.Utils;
import com.gen.p060mh.webapps.webEngine.WebEngine;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.one.tomato.entity.C2388Ad;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.gen.mh.webapps.container.impl.AppContainerImpl */
public class AppContainerImpl extends BaseContainerFragment {
    static int pageID = 696593;
    AppController appController = new AppController() {
        /* class com.gen.p060mh.webapps.container.impl.AppContainerImpl.C17781 */

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void setData(String str) {
            ((BaseContainerFragment) AppContainerImpl.this).webFragmentController.getHandler().post(new Runnable(str) {
                /* class com.gen.p060mh.webapps.container.impl.$$Lambda$AppContainerImpl$1$UO0ziQqyzLHvBO22yMoNoQvv560 */
                private final /* synthetic */ String f$1;

                {
                    this.f$1 = r2;
                }

                public final void run() {
                    WebEngine.this.loadUrl("javascript:Bridge._$setData(" + this.f$1 + ")");
                }
            });
        }

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void setComponentData(String str, String str2) {
            WebEngine currentWebEngine = AppContainerImpl.this.appRuntime.getCurrentWebEngine();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ((BaseContainerFragment) AppContainerImpl.this).webFragmentController.getHandler().post(new Runnable(str, str2, countDownLatch) {
                /* class com.gen.p060mh.webapps.container.impl.$$Lambda$AppContainerImpl$1$iBj0QiaVbQxZf7t9BSVS_3b3aM8 */
                private final /* synthetic */ String f$1;
                private final /* synthetic */ String f$2;
                private final /* synthetic */ CountDownLatch f$3;

                {
                    this.f$1 = r2;
                    this.f$2 = r3;
                    this.f$3 = r4;
                }

                public final void run() {
                    AppContainerImpl.C17781.lambda$setComponentData$1(WebEngine.this, this.f$1, this.f$2, this.f$3);
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        static /* synthetic */ void lambda$setComponentData$1(WebEngine webEngine, String str, String str2, CountDownLatch countDownLatch) {
            webEngine.loadUrl("javascript:Bridge._setData('" + str + "','" + str2 + "')");
            countDownLatch.countDown();
        }

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void handlePageData(String str, Object obj) {
            HashMap hashMap = new HashMap();
            hashMap.put("_title", "");
            hashMap.put("data", obj);
            StringBuilder sb = new StringBuilder();
            sb.append("p_");
            int i = AppContainerImpl.pageID;
            AppContainerImpl.pageID = i + 1;
            sb.append(i);
            hashMap.put("pageID", sb.toString());
            hashMap.put("url", str);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("app", "http://" + ResourcesLoader.WORK_HOST + "/_res_" + "/");
            hashMap2.put("tmp", "http://" + ResourcesLoader.WORK_HOST + "/_tmp_" + "/");
            hashMap.put("urls", hashMap2);
            HashMap hashMap3 = new HashMap();
            hashMap.put("contents", hashMap3);
            HashMap hashMap4 = new HashMap();
            hashMap.put("usingComponents", hashMap4);
            AppRuntime appRuntime = AppContainerImpl.this.appRuntime;
            hashMap.put("baseStyle", appRuntime.loadDataFromPath(((BaseContainerFragment) AppContainerImpl.this).webFragmentController.getDefaultsPath() + "/app.css"));
            File file = new File(((BaseContainerFragment) AppContainerImpl.this).webFragmentController.getWorkPath());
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
                    if (AppContainerImpl.this.styleEnd.contains(name.substring(name.lastIndexOf(".") + 1))) {
                        hashMap.put("style", AppContainerImpl.this.appRuntime.compileCss(file2.getAbsolutePath(), null, false));
                        break;
                    }
                    i2++;
                }
            }
            AppContainerImpl.this.loadContents(str, hashMap3, hashMap4, false);
            AppContainerImpl appContainerImpl = AppContainerImpl.this;
            Map map = appContainerImpl.navigationBarParams;
            if (appContainerImpl.appRuntime.getPageStack().size() == 1) {
                z = true;
            }
            map.put("isHome", Boolean.valueOf(z));
            AppContainerImpl.this.appRuntime.render(hashMap);
        }

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void renderPage(Map<String, String> map) {
            AppContainerImpl appContainerImpl = AppContainerImpl.this;
            appContainerImpl.pagePanelBuilder = new PagePanelBuilder(appContainerImpl.getContext());
            AppContainerImpl appContainerImpl2 = AppContainerImpl.this;
            PagePanelBuilder pagePanelBuilder = appContainerImpl2.pagePanelBuilder;
            pagePanelBuilder.buildSwipeRefreshView(appContainerImpl2.enablePullDownRefresh);
            AppContainerImpl appContainerImpl3 = AppContainerImpl.this;
            pagePanelBuilder.buildNavigationBar(appContainerImpl3.isDefaultNavigationBar, appContainerImpl3.navigationBarParams);
            pagePanelBuilder.buildTabBar(AppContainerImpl.this.tabBarParams);
            pagePanelBuilder.addWidth(AppContainerImpl.this.width);
            Panel build = pagePanelBuilder.build();
            if (AppContainerImpl.this.isDefaultNavigationBar) {
                build.getNavigationBar().setBackClickListener(new View.OnClickListener() {
                    /* class com.gen.p060mh.webapps.container.impl.$$Lambda$AppContainerImpl$1$xGDHZzKJJ1VZskdFzfaYLYZZqE */

                    public final void onClick(View view) {
                        AppContainerImpl.C17781.this.lambda$renderPage$2$AppContainerImpl$1(view);
                    }
                });
            }
            AppContainerImpl.this.appRuntime.addWebPanel(build);
            WebEngine webView = build.getWebView();
            if (webView != null) {
                AppContainerImpl appContainerImpl4 = AppContainerImpl.this;
                if (appContainerImpl4.rootLayout != null) {
                    webView.addJavascriptInterface(new EventBridge(), "_event");
                    build.getRefreshView().setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                        /* class com.gen.p060mh.webapps.container.impl.AppContainerImpl.C17781.C17791 */

                        @Override // android.support.p002v4.widget.SwipeRefreshLayout.OnRefreshListener
                        public void onRefresh() {
                            AppContainerImpl.this.appRuntime.onRefresh();
                        }
                    });
                    webView.loadDataWithBaseURL(map.get("baseUrl"), map.get("data"), map.get("mimeType"), map.get("encoding"), map.get("historyUrl"));
                    webView.setPageLoadFinishCallBack(new PageLoadFinishListener() {
                        /* class com.gen.p060mh.webapps.container.impl.AppContainerImpl.C17781.C17802 */

                        @Override // com.gen.p060mh.webapps.listener.PageLoadFinishListener
                        public void onLoadPageError(RuntimeException runtimeException) {
                        }

                        @Override // com.gen.p060mh.webapps.listener.PageLoadFinishListener
                        public void onLoadPageFinish(String str) {
                            ((BaseContainerFragment) AppContainerImpl.this).webFragmentController.loadComplete(1);
                        }
                    });
                }
            }
            AppContainerImpl.this.rootLayout.addView(build.getPanelView());
            boolean z = true;
            if (AppContainerImpl.this.appRuntime.getPageStack().size() != 1) {
                z = false;
            }
            build.animIn(z, new AnimatorListenerAdapter() {
                /* class com.gen.p060mh.webapps.container.impl.AppContainerImpl.C17781.C17813 */

                public void onAnimationEnd(Animator animator, boolean z) {
                    AppContainerImpl appContainerImpl = AppContainerImpl.this;
                    appContainerImpl.tabLayout.setVisibility(appContainerImpl.isShowTabBar ? 0 : 8);
                }
            });
        }

        public /* synthetic */ void lambda$renderPage$2$AppContainerImpl$1(View view) {
            AppContainerImpl.this.pagePop();
        }

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void onCallBack(String str, String str2, Object obj) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ((BaseContainerFragment) AppContainerImpl.this).webFragmentController.getHandler().post(new Runnable(String.format("javascript:Bridge.%s('%s',%s)", str, str2, obj), countDownLatch) {
                /* class com.gen.p060mh.webapps.container.impl.$$Lambda$AppContainerImpl$1$Jld38WK7uCHTVl46zLEYeJJr7Ko */
                private final /* synthetic */ String f$1;
                private final /* synthetic */ CountDownLatch f$2;

                {
                    this.f$1 = r2;
                    this.f$2 = r3;
                }

                public final void run() {
                    AppContainerImpl.C17781.lambda$onCallBack$3(WebEngine.this, this.f$1, this.f$2);
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        static /* synthetic */ void lambda$onCallBack$3(WebEngine webEngine, String str, CountDownLatch countDownLatch) {
            webEngine.loadUrl(str);
            countDownLatch.countDown();
        }

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void checkTabBar(String str) {
            AppContainerImpl appContainerImpl = AppContainerImpl.this;
            appContainerImpl.isShowTabBar = false;
            Map map = appContainerImpl.tabBarParams;
            if (!(map == null || map.size() <= 0 || AppContainerImpl.this.tabBarParams.get(C2388Ad.TYPE_LIST) == null)) {
                for (Map map2 : (List) AppContainerImpl.this.tabBarParams.get(C2388Ad.TYPE_LIST)) {
                    if (str.contains(map2.get("pagePath").toString())) {
                        AppContainerImpl.this.isShowTabBar = true;
                    }
                }
            }
            AppContainerImpl appContainerImpl2 = AppContainerImpl.this;
            if (appContainerImpl2.tabLayout != null && appContainerImpl2.tabBar == null) {
                appContainerImpl2.tabBar = new TabBarImpl();
                AppContainerImpl.this.tabBar.setOperation(new ITabBarOperation() {
                    /* class com.gen.p060mh.webapps.container.impl.AppContainerImpl.C17781.C17824 */

                    @Override // com.gen.p060mh.webapps.listener.ITabBarOperation
                    public void loadIcon(String str, ImageCallBack<Drawable> imageCallBack) {
                        ((BaseContainerFragment) AppContainerImpl.this).webFragmentController.loadImage(str, imageCallBack);
                    }

                    @Override // com.gen.p060mh.webapps.listener.ITabBarOperation
                    public void onClick(int i, String str) {
                        AppContainerImpl.this.pagePop();
                        AppContainerImpl.this.webAppCallBack.navigateTo(str);
                    }
                });
                AppContainerImpl appContainerImpl3 = AppContainerImpl.this;
                Map map3 = appContainerImpl3.tabBarParams;
                if (map3 != null) {
                    appContainerImpl3.tabBar.init(appContainerImpl3.tabLayout, map3);
                }
            }
        }

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void showTabBar(boolean z, boolean z2) {
            if (!z || AppContainerImpl.this.tabLayout.getVisibility() != 0) {
                int i = 8;
                if (!z && AppContainerImpl.this.tabLayout.getVisibility() == 8) {
                    return;
                }
                if (!z2) {
                    LinearLayout linearLayout = AppContainerImpl.this.tabLayout;
                    if (z) {
                        i = 0;
                    }
                    linearLayout.setVisibility(i);
                } else if (z) {
                    ObjectAnimator.ofFloat(AppContainerImpl.this.tabLayout, "translationY", 240.0f, 0.0f).start();
                    AppContainerImpl.this.tabLayout.setVisibility(0);
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(AppContainerImpl.this.tabLayout, "translationY", 0.0f, 240.0f);
                    ofFloat.addListener(new AnimatorListenerAdapter() {
                        /* class com.gen.p060mh.webapps.container.impl.AppContainerImpl.C17781.C17835 */

                        public void onAnimationEnd(Animator animator, boolean z) {
                            AppContainerImpl.this.tabLayout.setVisibility(8);
                        }
                    });
                    ofFloat.start();
                }
            }
        }

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void showTabBarRedDot(boolean z, int i) {
            TabBar tabBar = AppContainerImpl.this.tabBar;
            if (tabBar != null) {
                tabBar.showTabBarRedDot(z, i);
            }
        }

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void setTabBarBadge(boolean z, int i, String str) {
            TabBar tabBar = AppContainerImpl.this.tabBar;
            if (tabBar != null) {
                tabBar.setTabBarBadge(z, i, str);
            }
        }

        @Override // com.gen.p060mh.webapps.listener.AppController
        public void selectComponent(String str) {
            ((BaseContainerFragment) AppContainerImpl.this).webFragmentController.getHandler().post(new Runnable(str, "selectComponent_" + new Date().getTime()) {
                /* class com.gen.p060mh.webapps.container.impl.$$Lambda$AppContainerImpl$1$9gWvlLLwVSK7aFAK_x9gtMih_CE */
                private final /* synthetic */ String f$1;
                private final /* synthetic */ String f$2;

                {
                    this.f$1 = r2;
                    this.f$2 = r3;
                }

                public final void run() {
                    WebEngine.this.loadUrl("javascript:Bridge._$invoke('selectComponent','" + this.f$1 + "','" + this.f$2 + "')");
                }
            });
        }
    };
    AppRuntime appRuntime;
    boolean enablePullDownRefresh;
    boolean isDefaultNavigationBar = false;
    boolean isShowTabBar = false;
    LinearLayout linearLayout;
    Map navigationBarParams = new HashMap();
    PagePanelBuilder pagePanelBuilder;
    List<String> pages;
    FrameLayout rootLayout;
    String startUrl;
    List<String> styleEnd = Arrays.asList("css", "wxss", "acss");
    TabBar tabBar;
    Map tabBarParams;
    LinearLayout tabLayout;
    List<String> templateEnd = Arrays.asList("wxml", "axml", "swan");
    WebAppCallBack webAppCallBack = new WebAppCallBack() {
        /* class com.gen.p060mh.webapps.container.impl.AppContainerImpl.C17842 */

        @Override // com.gen.p060mh.webapps.listener.WebAppCallBack
        public void navigateTo(String str) {
            if (AppContainerImpl.this.appRuntime != null) {
                HashMap hashMap = new HashMap();
                if (str.contains("?")) {
                    String[] split = str.split("[?]");
                    String str2 = split[0];
                    if (split.length > 1 && split[1] != null) {
                        String[] split2 = split[1].split("&");
                        if (split2.length > 0) {
                            for (String str3 : split2) {
                                if (str3.contains(SimpleComparison.EQUAL_TO_OPERATION)) {
                                    String[] split3 = str3.split(SimpleComparison.EQUAL_TO_OPERATION);
                                    hashMap.put(split3[0], split3[1]);
                                }
                            }
                        }
                    }
                    str = str2;
                }
                if (!str.startsWith("/")) {
                    try {
                        String replace = new File(new File(AppContainerImpl.this.appRuntime.getPageStack().peek().getCurrentPath()).getParent(), str).getCanonicalPath().replace(new File(((BaseContainerFragment) AppContainerImpl.this).webFragmentController.getWorkPath()).getCanonicalPath(), "");
                        Logger.m1710e("navigateTo", replace);
                        str = replace;
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    AppContainerImpl.this.appRuntime.loadPage(str, hashMap);
                    return;
                }
                AppContainerImpl.this.appRuntime.loadPage(str, hashMap);
            }
        }

        @Override // com.gen.p060mh.webapps.listener.WebAppCallBack
        public void onRefresh(boolean z) {
            AppContainerImpl.this.appRuntime.getCurrentRefresh().setRefreshing(z);
        }

        @Override // com.gen.p060mh.webapps.listener.WebAppCallBack
        public void scroll(int i, int i2) {
            AppContainerImpl.this.appRuntime.getCurrentWebEngine().provideView().scrollBy(0, i);
        }

        @Override // com.gen.p060mh.webapps.listener.WebAppCallBack
        public void navigateBack(int i) {
            if (i >= AppContainerImpl.this.appRuntime.getPageStack().size()) {
                i = AppContainerImpl.this.appRuntime.getPageStack().size() - 1;
            }
            while (i > 0) {
                AppContainerImpl.this.pagePop();
                i--;
            }
        }

        @Override // com.gen.p060mh.webapps.listener.WebAppCallBack
        public void emit(String str, List<String> list) {
            AppContainerImpl.this.appRuntime.emit(str, list);
        }

        @Override // com.gen.p060mh.webapps.listener.WebAppCallBack
        public void reLaunch(String str) {
            ((BaseContainerFragment) AppContainerImpl.this).webFragmentController.getHandler().post(new Runnable(str) {
                /* class com.gen.p060mh.webapps.container.impl.$$Lambda$AppContainerImpl$2$bxJGFBNghr6evaiK_gmHow7IX0 */
                private final /* synthetic */ String f$1;

                {
                    this.f$1 = r2;
                }

                public final void run() {
                    AppContainerImpl.C17842.this.lambda$reLaunch$0$AppContainerImpl$2(this.f$1);
                }
            });
        }

        public /* synthetic */ void lambda$reLaunch$0$AppContainerImpl$2(String str) {
            AppContainerImpl.this.pagePopAll(false);
            navigateTo(str);
        }

        @Override // com.gen.p060mh.webapps.listener.WebAppCallBack
        public void redirectTo(String str) {
            AppContainerImpl.this.pagePop(false);
            navigateTo(str);
        }
    };
    int width;

    @Override // com.gen.p060mh.webapps.container.BaseContainerFragment, com.gen.p060mh.webapps.container.Container
    public void initializerPlugins() {
        super.initializerPlugins();
        registerPlugin(new WebAppPlugin(this.webAppCallBack));
    }

    @Override // com.gen.p060mh.webapps.container.BaseContainerFragment, com.gen.p060mh.webapps.container.Container
    public void initWorkUnity() {
        Logger.m1709e("initWorkUnity");
    }

    @Override // com.gen.p060mh.webapps.container.BaseContainerFragment, android.support.p002v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (this.appRuntime == null) {
            IWebFragmentController iWebFragmentController = this.webFragmentController;
            this.appRuntime = new AppRuntime(iWebFragmentController, iWebFragmentController.getHandler(), this.appController);
        }
        this.webFragmentController.initializerPlugins();
        this.webFragmentController.initializerUnitObject();
    }

    @Override // android.support.p002v4.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.rootLayout == null) {
            this.linearLayout = new LinearLayout(viewGroup.getContext());
            this.linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            this.linearLayout.setOrientation(1);
            this.rootLayout = new FrameLayout(viewGroup.getContext());
            this.rootLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            new LayoutTransition();
            this.width = Utils.displaymetrics(getActivity()).widthPixels;
            this.linearLayout.addView(this.rootLayout);
            this.tabLayout = new LinearLayout(getContext());
            this.tabLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Utils.d2p(viewGroup.getContext(), 60)));
            this.tabLayout.setVisibility(8);
            this.linearLayout.addView(this.tabLayout);
        }
        return this.linearLayout;
    }

    @Override // android.support.p002v4.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        List<String> list = this.pages;
        if (list != null) {
            this.appRuntime.setPageList(list);
        }
        if (this.startUrl != null) {
            Logger.m1712i("AppFragment", "onViewCreated" + this.startUrl);
            this.appRuntime.start(this.startUrl);
        }
    }

    @Override // com.gen.p060mh.webapps.container.BaseContainerFragment, com.gen.p060mh.webapps.container.Container
    public AppController getAppController() {
        return this.appController;
    }

    @Override // com.gen.p060mh.webapps.container.BaseContainerFragment, com.gen.p060mh.webapps.container.Container
    public void start(String str, String str2) {
        this.startUrl = str;
        AppRuntime appRuntime2 = this.appRuntime;
        if (appRuntime2 != null) {
            appRuntime2.start(this.startUrl);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void loadContents(String str, Map<String, Object> map, Map<String, Object> map2, boolean z) throws RuntimeException {
        File file;
        if (str.startsWith("http")) {
            file = this.appRuntime.loadFileFromUrl(str.substring(0, str.lastIndexOf("/")));
        } else {
            file = new File(this.webFragmentController.getWorkPath() + str.substring(0, str.lastIndexOf("/")));
        }
        if (!file.exists() || !file.isDirectory()) {
            Logger.m1709e("nothing happen");
            throw new RuntimeException("target file not exist");
        }
        File[] listFiles = file.listFiles();
        File file2 = null;
        File file3 = null;
        File file4 = null;
        for (File file5 : listFiles) {
            String endStr = getEndStr(file5.getName());
            if (this.templateEnd.contains(endStr)) {
                file2 = file5;
            } else if (this.styleEnd.contains(endStr)) {
                file3 = file5;
            } else if (endStr.contains("json")) {
                file4 = file5;
            }
        }
        if (!map.containsKey(str)) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("type", getEndStr(file2.getName()));
            hashMap2.put("content", this.appRuntime.loadDataFromPath(file2.getPath()));
            hashMap.put("template", hashMap2);
            HashMap hashMap3 = new HashMap();
            if (file3 != null) {
                hashMap3.put("type", getEndStr(file3.getName()));
                hashMap3.put("content", this.appRuntime.compileCss(file3.getPath(), str, z));
                hashMap.put("style", hashMap3);
            }
            map.put(str, hashMap);
        }
        if (file4 != null && file4.exists()) {
            Map map3 = (Map) new Gson().fromJson(this.appRuntime.loadDataFromPath(file4.getPath()), Map.class);
            if (map3.get("navigationBarTitleText") != null) {
                this.navigationBarParams.put("navigationBarTitleText", map3.get("navigationBarTitleText").toString());
            }
            if (map3.get("usingComponents") != null) {
                Map map4 = (Map) map3.get("usingComponents");
                for (String str2 : map4.keySet()) {
                    String str3 = (String) map4.get(str2);
                    try {
                        HashMap hashMap4 = new HashMap();
                        if (!str3.startsWith("/")) {
                            str3 = new File(file.getAbsolutePath(), str3).getCanonicalPath().replace(new File(this.webFragmentController.getWorkPath()).getCanonicalPath(), "");
                        }
                        hashMap4.put("path", str3);
                        HashMap hashMap5 = new HashMap();
                        hashMap4.put("usingComponents", hashMap5);
                        map2.put(str2, hashMap4);
                        loadContents(str3, map, hashMap5, true);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // com.gen.p060mh.webapps.container.BaseContainerFragment, com.gen.p060mh.webapps.container.Container
    public void onBackPressed() {
        super.onBackPressed();
        if (this.appRuntime.getPageStack().size() > 1) {
            pagePop();
        } else {
            this.webFragmentController.close();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void pagePopAll(boolean z) {
        int size = this.appRuntime.getPageStack().size();
        for (int i = 0; i < size; i++) {
            pagePop(false);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void pagePop() {
        pagePop(true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void pagePop(boolean z) {
        if (z) {
            boolean z2 = true;
            if (this.rootLayout.getChildCount() != 1) {
                z2 = false;
            }
            final Panel panel = this.appRuntime.getPageStack().peek().getPanel();
            this.appRuntime.pop(false);
            panel.animOut(z2, new AnimatorListenerAdapter() {
                /* class com.gen.p060mh.webapps.container.impl.AppContainerImpl.C17853 */

                public void onAnimationEnd(Animator animator, boolean z) {
                    AppContainerImpl.this.rootLayout.removeView(panel.getPanelView());
                    panel.release();
                    AppContainerImpl appContainerImpl = AppContainerImpl.this;
                    if (appContainerImpl.tabBarParams != null && appContainerImpl.tabLayout != null) {
                        appContainerImpl.appController.checkTabBar(appContainerImpl.appRuntime.getPageStack().peek().getCurrentPath());
                        AppContainerImpl appContainerImpl2 = AppContainerImpl.this;
                        if (appContainerImpl2.isShowTabBar) {
                            appContainerImpl2.tabLayout.setVisibility(0);
                        }
                    }
                }
            });
            return;
        }
        Panel panel2 = this.appRuntime.getPageStack().peek().getPanel();
        this.appRuntime.pop(false);
        this.rootLayout.removeView(panel2.getPanelView());
        panel2.release();
    }

    @Override // com.gen.p060mh.webapps.container.BaseContainerFragment, com.gen.p060mh.webapps.container.Container
    public Hashtable<String, Plugin> getPlugins() {
        AppRuntime appRuntime2 = this.appRuntime;
        if (appRuntime2 != null) {
            return appRuntime2.getPlugins();
        }
        return super.getPlugins();
    }

    public String getEndStr(String str) {
        return str.substring(str.lastIndexOf(".") + 1);
    }

    @Override // com.gen.p060mh.webapps.container.BaseContainerFragment, com.gen.p060mh.webapps.container.Container
    public void processConfigs(Map map) {
        super.processConfigs(map);
        if (map.get("window") != null) {
            Map map2 = (Map) map.get("window");
            boolean z = true;
            this.enablePullDownRefresh = map2.get("enablePullDownRefresh") != null && ((Boolean) map2.get("enablePullDownRefresh")).booleanValue();
            if (map2.get("navigationStyle") != null && map2.get("navigationStyle").equals("custom")) {
                z = false;
            }
            this.isDefaultNavigationBar = z;
            if (this.isDefaultNavigationBar) {
                this.navigationBarParams = map2;
            }
        }
        if (map.get("tabBar") != null) {
            this.tabBarParams = (Map) map.get("tabBar");
            TabBar tabBar2 = this.tabBar;
            if (tabBar2 != null) {
                tabBar2.init(this.rootLayout, this.tabBarParams);
            }
        }
        this.pages = (List) map.get("pages");
        AppRuntime appRuntime2 = this.appRuntime;
        if (appRuntime2 != null) {
            appRuntime2.setPageList(this.pages);
        }
    }

    /* access modifiers changed from: package-private */
    public void navigate(Map map) {
        if (map.get("data") != null) {
            Map map2 = (Map) new Gson().fromJson(map.get("data").toString(), Map.class);
            if ("self".equals(map2.get("target").toString()) && "navigate".equals(map2.get("open-type").toString())) {
                this.webAppCallBack.navigateTo(map2.get("url").toString());
            }
        }
    }

    @Override // com.gen.p060mh.webapps.container.BaseContainerFragment, com.gen.p060mh.webapps.container.Container
    public void registerPlugin(Plugin plugin) {
        plugin.webViewFragment = this.webFragmentController;
        AppRuntime appRuntime2 = this.appRuntime;
        plugin.executor = appRuntime2;
        appRuntime2.getPlugins().put(plugin.getName(), plugin);
    }

    @Override // com.gen.p060mh.webapps.container.Container
    public void release() {
        AppRuntime appRuntime2 = this.appRuntime;
        if (appRuntime2 != null) {
            appRuntime2.release();
        }
        PagePanelBuilder pagePanelBuilder2 = this.pagePanelBuilder;
        if (pagePanelBuilder2 != null) {
            pagePanelBuilder2.release();
            this.pagePanelBuilder = null;
        }
        LinearLayout linearLayout2 = this.linearLayout;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
            this.linearLayout = null;
        }
        LinearLayout linearLayout3 = this.tabLayout;
        if (linearLayout3 != null) {
            linearLayout3.removeAllViews();
            this.tabLayout = null;
        }
        FrameLayout frameLayout = this.rootLayout;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.rootLayout = null;
        }
        TabBar tabBar2 = this.tabBar;
        if (tabBar2 != null) {
            tabBar2.release();
        }
    }

    @Override // android.support.p002v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: com.gen.mh.webapps.container.impl.AppContainerImpl$EventBridge */
    public class EventBridge {
        public EventBridge() {
        }

        @JavascriptInterface
        public void _dispatchMessage(String str, String str2) {
            Logger.m1712i("type", str);
            Logger.m1712i("_dispatchMessage", str2);
            if (AppContainerImpl.this.appRuntime == null) {
                Logger.m1709e("runtime init error");
                return;
            }
            char c = 65535;
            try {
                int hashCode = str.hashCode();
                if (hashCode != -1183693704) {
                    if (hashCode != 3446944) {
                        if (hashCode == 106934957) {
                            if (str.equals("print")) {
                                c = 2;
                            }
                        }
                    } else if (str.equals("post")) {
                        c = 0;
                    }
                } else if (str.equals("invoke")) {
                    c = 1;
                }
                if (c == 0) {
                    postMessage((Map) new Gson().fromJson(str2, new TypeToken<HashMap<String, Object>>(this) {
                        /* class com.gen.p060mh.webapps.container.impl.AppContainerImpl.EventBridge.C17861 */
                    }.getType()));
                } else if (c == 1) {
                    invokeMessage(str2);
                } else if (c == 2) {
                    printMessage(str2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        public void postMessage(Map map) {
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
                AppContainerImpl.this.appRuntime.onPageReady();
            } else if (c == 1) {
                AppContainerImpl.this.appRuntime.call(map);
            } else if (c == 2) {
                AppContainerImpl.this.appRuntime.createComponent(map);
            } else if (c == 3) {
                AppContainerImpl.this.navigate(map);
            }
        }

        public void invokeMessage(String str) {
            Logger.m1712i("invokeMessage", str);
        }

        public void printMessage(String str) {
            Logger.m1712i("printMessage", str);
        }
    }
}
