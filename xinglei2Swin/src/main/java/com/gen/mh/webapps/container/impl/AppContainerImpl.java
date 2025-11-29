package com.gen.mh.webapps.container.impl;

import android.animation.LayoutTransition;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener;
import com.alipay.sdk.sys.a;
import com.facebook.common.util.UriUtil;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.build.Builder;
import com.gen.mh.webapps.build.PagePanelBuilder;
import com.gen.mh.webapps.build.Panel;
import com.gen.mh.webapps.build.tabbar.TabBar;
import com.gen.mh.webapps.build.tabbar.TabBarImpl;
import com.gen.mh.webapps.container.BaseContainerFragment;
import com.gen.mh.webapps.listener.AppController;
import com.gen.mh.webapps.listener.ITabBarOperation;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.listener.ImageCallBack;
import com.gen.mh.webapps.listener.PageLoadFinishListener;
import com.gen.mh.webapps.listener.WebAppCallBack;
import com.gen.mh.webapps.modules.Page;
import com.gen.mh.webapps.pugins.WebAppPlugin;
import com.gen.mh.webapps.server.runtime.V8BaseRuntime;
import com.gen.mh.webapps.server.worker.AppRuntime;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.webEngine.WebEngine;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import io.reactivex.annotations.SchedulerSupport;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

public class AppContainerImpl extends BaseContainerFragment {
    static int pageID = 696593;
    AppController appController = new AppController() {
        public void setData(String str) {
            AppContainerImpl.this.webFragmentController.getHandler().post(new -$$Lambda$AppContainerImpl$1$UO0ziQqyzLHvBO22yMoNoQvv560(AppContainerImpl.this.appRuntime.getCurrentWebEngine(), str));
        }

        static /* synthetic */ void lambda$setData$0(WebEngine webEngine, String str) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("javascript:Bridge._$setData(");
            stringBuilder.append(str);
            stringBuilder.append(")");
            webEngine.loadUrl(stringBuilder.toString());
        }

        public void setComponentData(String str, String str2) {
            WebEngine currentWebEngine = AppContainerImpl.this.appRuntime.getCurrentWebEngine();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            AppContainerImpl.this.webFragmentController.getHandler().post(new -$$Lambda$AppContainerImpl$1$iBj0QiaVbQxZf7t9BSVS_3b3aM8(currentWebEngine, str, str2, countDownLatch));
            try {
                countDownLatch.await();
            } catch (String str3) {
                str3.printStackTrace();
            }
        }

        static /* synthetic */ void lambda$setComponentData$1(WebEngine webEngine, String str, String str2, CountDownLatch countDownLatch) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("javascript:Bridge._setData('");
            stringBuilder.append(str);
            stringBuilder.append("','");
            stringBuilder.append(str2);
            stringBuilder.append("')");
            webEngine.loadUrl(stringBuilder.toString());
            countDownLatch.countDown();
        }

        public void handlePageData(String str, Object obj) {
            Map hashMap = new HashMap();
            hashMap.put("_title", "");
            hashMap.put("data", obj);
            obj = new StringBuilder();
            obj.append("p_");
            int i = AppContainerImpl.pageID;
            AppContainerImpl.pageID = i + 1;
            obj.append(i);
            hashMap.put("pageID", obj.toString());
            hashMap.put("url", str);
            obj = new HashMap();
            StringBuilder stringBuilder = new StringBuilder();
            String str2 = "http://";
            stringBuilder.append(str2);
            stringBuilder.append(ResourcesLoader.WORK_HOST);
            stringBuilder.append("/_res_");
            String str3 = "/";
            stringBuilder.append(str3);
            obj.put("app", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(ResourcesLoader.WORK_HOST);
            stringBuilder.append("/_tmp_");
            stringBuilder.append(str3);
            obj.put("tmp", stringBuilder.toString());
            hashMap.put("urls", obj);
            obj = new HashMap();
            hashMap.put("contents", obj);
            Map hashMap2 = new HashMap();
            hashMap.put("usingComponents", hashMap2);
            V8BaseRuntime v8BaseRuntime = AppContainerImpl.this.appRuntime;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(AppContainerImpl.this.webFragmentController.getDefaultsPath());
            stringBuilder2.append("/app.css");
            hashMap.put("baseStyle", v8BaseRuntime.loadDataFromPath(stringBuilder2.toString()));
            File file = new File(AppContainerImpl.this.webFragmentController.getWorkPath());
            boolean z = false;
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    String name = file2.getName();
                    if (AppContainerImpl.this.styleEnd.contains(name.substring(name.lastIndexOf(".") + 1))) {
                        hashMap.put(TtmlNode.TAG_STYLE, AppContainerImpl.this.appRuntime.compileCss(file2.getAbsolutePath(), null, false));
                        break;
                    }
                }
            }
            AppContainerImpl.this.loadContents(str, obj, hashMap2, false);
            str = AppContainerImpl.this;
            obj = str.navigationBarParams;
            if (str.appRuntime.getPageStack().size() == 1) {
                z = true;
            }
            obj.put("isHome", Boolean.valueOf(z));
            AppContainerImpl.this.appRuntime.render(hashMap);
        }

        public void renderPage(Map<String, String> map) {
            Fragment fragment = AppContainerImpl.this;
            fragment.pagePanelBuilder = new PagePanelBuilder(fragment.getContext());
            AppContainerImpl appContainerImpl = AppContainerImpl.this;
            Builder buildSwipeRefreshView = appContainerImpl.pagePanelBuilder.buildSwipeRefreshView(appContainerImpl.enablePullDownRefresh);
            AppContainerImpl appContainerImpl2 = AppContainerImpl.this;
            Panel build = buildSwipeRefreshView.buildNavigationBar(appContainerImpl2.isDefaultNavigationBar, appContainerImpl2.navigationBarParams).buildTabBar(AppContainerImpl.this.tabBarParams).addWidth(AppContainerImpl.this.width).build();
            if (AppContainerImpl.this.isDefaultNavigationBar) {
                build.getNavigationBar().setBackClickListener(new -$$Lambda$AppContainerImpl$1$x-GDHZzKJJ1VZskdFzfaYLYZZqE(this));
            }
            AppContainerImpl.this.appRuntime.addWebPanel(build);
            WebEngine webView = build.getWebView();
            if (webView != null) {
                AppContainerImpl appContainerImpl3 = AppContainerImpl.this;
                if (appContainerImpl3.rootLayout != null) {
                    webView.addJavascriptInterface(new AppContainerImpl$EventBridge(appContainerImpl3), "_event");
                    build.getRefreshView().setOnRefreshListener(new OnRefreshListener() {
                        public void onRefresh() {
                            AppContainerImpl.this.appRuntime.onRefresh();
                        }
                    });
                    webView.loadDataWithBaseURL((String) map.get("baseUrl"), (String) map.get("data"), (String) map.get("mimeType"), (String) map.get("encoding"), (String) map.get("historyUrl"));
                    webView.setPageLoadFinishCallBack(new PageLoadFinishListener() {
                        public void onLoadPageError(RuntimeException runtimeException) {
                        }

                        public void onLoadPageFinish(String str) {
                            AppContainerImpl.this.webFragmentController.loadComplete(1);
                        }
                    });
                }
            }
            AppContainerImpl.this.rootLayout.addView(build.getPanelView());
            boolean z = true;
            if (AppContainerImpl.this.appRuntime.getPageStack().size() != 1) {
                z = false;
            }
            build.animIn(z, new AppContainerImpl$1$3(this));
        }

        public /* synthetic */ void lambda$renderPage$2$AppContainerImpl$1(View view) {
            AppContainerImpl.this.pagePop();
        }

        public void onCallBack(String str, String str2, Object obj) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            AppContainerImpl.this.webFragmentController.getHandler().post(new -$$Lambda$AppContainerImpl$1$Jld38WK7uCHTVl46zLEYeJJr7Ko(AppContainerImpl.this.appRuntime.getCurrentWebEngine(), String.format("javascript:Bridge.%s('%s',%s)", new Object[]{str, str2, obj}), countDownLatch));
            try {
                countDownLatch.await();
            } catch (String str3) {
                str3.printStackTrace();
            }
        }

        static /* synthetic */ void lambda$onCallBack$3(WebEngine webEngine, String str, CountDownLatch countDownLatch) {
            webEngine.loadUrl(str);
            countDownLatch.countDown();
        }

        public void checkTabBar(String str) {
            AppContainerImpl appContainerImpl = AppContainerImpl.this;
            appContainerImpl.isShowTabBar = false;
            Map map = appContainerImpl.tabBarParams;
            if (map != null && map.size() > 0) {
                String str2 = "list";
                if (AppContainerImpl.this.tabBarParams.get(str2) != null) {
                    for (Map map2 : (List) AppContainerImpl.this.tabBarParams.get(str2)) {
                        if (str.contains(map2.get("pagePath").toString())) {
                            AppContainerImpl.this.isShowTabBar = true;
                        }
                    }
                }
            }
            str = AppContainerImpl.this;
            if (str.tabLayout != null && str.tabBar == null) {
                str.tabBar = new TabBarImpl();
                AppContainerImpl.this.tabBar.setOperation(new ITabBarOperation() {
                    public void loadIcon(String str, ImageCallBack<Drawable> imageCallBack) {
                        AppContainerImpl.this.webFragmentController.loadImage(str, imageCallBack);
                    }

                    public void onClick(int i, String str) {
                        AppContainerImpl.this.pagePop();
                        AppContainerImpl.this.webAppCallBack.navigateTo(str);
                    }
                });
                str = AppContainerImpl.this;
                map = str.tabBarParams;
                if (map != null) {
                    str.tabBar.init(str.tabLayout, map);
                }
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void showTabBar(boolean r3, boolean r4) {
            /*
            r2 = this;
            if (r3 == 0) goto L_0x000d;
        L_0x0002:
            r0 = com.gen.mh.webapps.container.impl.AppContainerImpl.this;
            r0 = r0.tabLayout;
            r0 = r0.getVisibility();
            if (r0 != 0) goto L_0x000d;
        L_0x000c:
            return;
        L_0x000d:
            r0 = 8;
            if (r3 != 0) goto L_0x001c;
        L_0x0011:
            r1 = com.gen.mh.webapps.container.impl.AppContainerImpl.this;
            r1 = r1.tabLayout;
            r1 = r1.getVisibility();
            if (r1 != r0) goto L_0x001c;
        L_0x001b:
            return;
        L_0x001c:
            r1 = 0;
            if (r4 == 0) goto L_0x0055;
        L_0x001f:
            r4 = 2;
            r0 = "translationY";
            if (r3 == 0) goto L_0x003c;
        L_0x0024:
            r3 = com.gen.mh.webapps.container.impl.AppContainerImpl.this;
            r3 = r3.tabLayout;
            r4 = new float[r4];
            r4 = {1131413504, 0};
            r3 = android.animation.ObjectAnimator.ofFloat(r3, r0, r4);
            r3.start();
            r3 = com.gen.mh.webapps.container.impl.AppContainerImpl.this;
            r3 = r3.tabLayout;
            r3.setVisibility(r1);
            goto L_0x005f;
        L_0x003c:
            r3 = com.gen.mh.webapps.container.impl.AppContainerImpl.this;
            r3 = r3.tabLayout;
            r4 = new float[r4];
            r4 = {0, 1131413504};
            r3 = android.animation.ObjectAnimator.ofFloat(r3, r0, r4);
            r4 = new com.gen.mh.webapps.container.impl.AppContainerImpl$1$5;
            r4.<init>(r2);
            r3.addListener(r4);
            r3.start();
            goto L_0x005f;
        L_0x0055:
            r4 = com.gen.mh.webapps.container.impl.AppContainerImpl.this;
            r4 = r4.tabLayout;
            if (r3 == 0) goto L_0x005c;
        L_0x005b:
            r0 = 0;
        L_0x005c:
            r4.setVisibility(r0);
        L_0x005f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.container.impl.AppContainerImpl.1.showTabBar(boolean, boolean):void");
        }

        public void showTabBarRedDot(boolean z, int i) {
            TabBar tabBar = AppContainerImpl.this.tabBar;
            if (tabBar != null) {
                tabBar.showTabBarRedDot(z, i);
            }
        }

        public void setTabBarBadge(boolean z, int i, String str) {
            TabBar tabBar = AppContainerImpl.this.tabBar;
            if (tabBar != null) {
                tabBar.setTabBarBadge(z, i, str);
            }
        }

        public void selectComponent(String str) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("selectComponent_");
            stringBuilder.append(new Date().getTime());
            String stringBuilder2 = stringBuilder.toString();
            AppContainerImpl.this.webFragmentController.getHandler().post(new -$$Lambda$AppContainerImpl$1$9gWvlLLwVSK7aFAK_x9gtMih_CE(AppContainerImpl.this.appRuntime.getCurrentWebEngine(), str, stringBuilder2));
        }

        static /* synthetic */ void lambda$selectComponent$4(WebEngine webEngine, String str, String str2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("javascript:Bridge._$invoke('selectComponent','");
            stringBuilder.append(str);
            stringBuilder.append("','");
            stringBuilder.append(str2);
            stringBuilder.append("')");
            webEngine.loadUrl(stringBuilder.toString());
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
    List<String> styleEnd = Arrays.asList(new String[]{"css", "wxss", "acss"});
    TabBar tabBar;
    Map tabBarParams;
    LinearLayout tabLayout;
    List<String> templateEnd = Arrays.asList(new String[]{"wxml", "axml", "swan"});
    WebAppCallBack webAppCallBack = new WebAppCallBack() {
        public void navigateTo(String str) {
            if (AppContainerImpl.this.appRuntime != null) {
                Map hashMap = new HashMap();
                if (str.contains("?")) {
                    str = str.split("[?]");
                    String str2 = str[0];
                    if (str.length > 1 && str[1] != null) {
                        str = str[1].split(a.b);
                        if (str.length > 0) {
                            for (String str3 : str) {
                                Object obj = "=";
                                if (str3.contains(obj)) {
                                    String[] split = str3.split(obj);
                                    hashMap.put(split[0], split[1]);
                                }
                            }
                        }
                    }
                    str = str2;
                }
                if (str.startsWith("/")) {
                    AppContainerImpl.this.appRuntime.loadPage(str, hashMap);
                    return;
                }
                try {
                    String replace = new File(new File(((Page) AppContainerImpl.this.appRuntime.getPageStack().peek()).getCurrentPath()).getParent(), str).getCanonicalPath().replace(new File(AppContainerImpl.this.webFragmentController.getWorkPath()).getCanonicalPath(), "");
                    Logger.e("navigateTo", replace);
                    str = replace;
                } catch (IOException e) {
                    e.printStackTrace();
                }
                AppContainerImpl.this.appRuntime.loadPage(str, hashMap);
            }
        }

        public void onRefresh(boolean z) {
            AppContainerImpl.this.appRuntime.getCurrentRefresh().setRefreshing(z);
        }

        public void scroll(int i, int i2) {
            AppContainerImpl.this.appRuntime.getCurrentWebEngine().provideView().scrollBy(0, i);
        }

        public void navigateBack(int i) {
            if (i >= AppContainerImpl.this.appRuntime.getPageStack().size()) {
                i = AppContainerImpl.this.appRuntime.getPageStack().size() - 1;
            }
            while (i > 0) {
                AppContainerImpl.this.pagePop();
                i--;
            }
        }

        public void emit(String str, List<String> list) {
            AppContainerImpl.this.appRuntime.emit(str, list);
        }

        public void reLaunch(String str) {
            AppContainerImpl.this.webFragmentController.getHandler().post(new -$$Lambda$AppContainerImpl$2$bxJGFBNghr6eva-iK_gmHow7IX0(this, str));
        }

        public /* synthetic */ void lambda$reLaunch$0$AppContainerImpl$2(String str) {
            AppContainerImpl.this.pagePopAll(false);
            navigateTo(str);
        }

        public void redirectTo(String str) {
            AppContainerImpl.this.pagePop(false);
            navigateTo(str);
        }
    };
    int width;

    public void initializerPlugins() {
        super.initializerPlugins();
        registerPlugin(new WebAppPlugin(this.webAppCallBack));
    }

    public void initWorkUnity() {
        Logger.e("initWorkUnity");
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (this.appRuntime == null) {
            IWebFragmentController iWebFragmentController = this.webFragmentController;
            this.appRuntime = new AppRuntime(iWebFragmentController, iWebFragmentController.getHandler(), this.appController);
        }
        this.webFragmentController.initializerPlugins();
        this.webFragmentController.initializerUnitObject();
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.rootLayout == null) {
            this.linearLayout = new LinearLayout(viewGroup.getContext());
            this.linearLayout.setLayoutParams(new LayoutParams(-1, -1, 1.0f));
            this.linearLayout.setOrientation(1);
            this.rootLayout = new FrameLayout(viewGroup.getContext());
            this.rootLayout.setLayoutParams(new LayoutParams(-1, -1, 1.0f));
            layoutInflater = new LayoutTransition();
            this.width = Utils.displaymetrics(getActivity()).widthPixels;
            this.linearLayout.addView(this.rootLayout);
            this.tabLayout = new LinearLayout(getContext());
            this.tabLayout.setLayoutParams(new LayoutParams(-1, (int) Utils.d2p(viewGroup.getContext(), 60)));
            this.tabLayout.setVisibility(8);
            this.linearLayout.addView(this.tabLayout);
        }
        return this.linearLayout;
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view = this.pages;
        if (view != null) {
            this.appRuntime.setPageList(view);
        }
        if (this.startUrl != null) {
            view = new StringBuilder();
            view.append("onViewCreated");
            view.append(this.startUrl);
            Logger.i("AppFragment", view.toString());
            this.appRuntime.start(this.startUrl);
        }
    }

    public AppController getAppController() {
        return this.appController;
    }

    public void start(String str, String str2) {
        this.startUrl = str;
        str = this.appRuntime;
        if (str != null) {
            str.start(this.startUrl);
        }
    }

    private void loadContents(String str, Map<String, Object> map, Map<String, Object> map2, boolean z) throws RuntimeException {
        File loadFileFromUrl;
        String str2 = "/";
        int i = 0;
        if (str.startsWith("http")) {
            loadFileFromUrl = this.appRuntime.loadFileFromUrl(str.substring(0, str.lastIndexOf(str2)));
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.webFragmentController.getWorkPath());
            stringBuilder.append(str.substring(0, str.lastIndexOf(str2)));
            loadFileFromUrl = new File(stringBuilder.toString());
        }
        if (loadFileFromUrl.exists() && loadFileFromUrl.isDirectory()) {
            String loadDataFromPath;
            File[] listFiles = loadFileFromUrl.listFiles();
            int length = listFiles.length;
            File file = null;
            File file2 = null;
            File file3 = file2;
            while (i < length) {
                File file4 = listFiles[i];
                String endStr = getEndStr(file4.getName());
                if (this.templateEnd.contains(endStr)) {
                    file = file4;
                } else if (this.styleEnd.contains(endStr)) {
                    file2 = file4;
                } else if (endStr.contains("json")) {
                    file3 = file4;
                }
                i++;
            }
            if (!map.containsKey(str)) {
                Map hashMap = new HashMap();
                Map hashMap2 = new HashMap();
                String str3 = "type";
                hashMap2.put(str3, getEndStr(file.getName()));
                loadDataFromPath = this.appRuntime.loadDataFromPath(file.getPath());
                String str4 = UriUtil.LOCAL_CONTENT_SCHEME;
                hashMap2.put(str4, loadDataFromPath);
                hashMap.put("template", hashMap2);
                hashMap2 = new HashMap();
                if (file2 != null) {
                    hashMap2.put(str3, getEndStr(file2.getName()));
                    hashMap2.put(str4, this.appRuntime.compileCss(file2.getPath(), str, z));
                    hashMap.put(TtmlNode.TAG_STYLE, hashMap2);
                }
                map.put(str, hashMap);
            }
            if (file3 != null && file3.exists() != null) {
                Map map3 = (Map) new Gson().fromJson(this.appRuntime.loadDataFromPath(file3.getPath()), Map.class);
                z = "navigationBarTitleText";
                if (map3.get(z) != null) {
                    this.navigationBarParams.put(z, map3.get(z).toString());
                }
                z = "usingComponents";
                if (map3.get(z) != null) {
                    map3 = (Map) map3.get(z);
                    for (String str5 : map3.keySet()) {
                        loadDataFromPath = (String) map3.get(str5);
                        try {
                            Map hashMap3 = new HashMap();
                            if (!loadDataFromPath.startsWith(str2)) {
                                loadDataFromPath = new File(loadFileFromUrl.getAbsolutePath(), loadDataFromPath).getCanonicalPath().replace(new File(this.webFragmentController.getWorkPath()).getCanonicalPath(), "");
                            }
                            hashMap3.put("path", loadDataFromPath);
                            Map hashMap4 = new HashMap();
                            hashMap3.put(z, hashMap4);
                            map2.put(str5, hashMap3);
                            loadContents(loadDataFromPath, map, hashMap4, true);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        Logger.e("nothing happen");
        throw new RuntimeException("target file not exist");
    }

    public void onBackPressed() {
        super.onBackPressed();
        if (this.appRuntime.getPageStack().size() > 1) {
            pagePop();
        } else {
            this.webFragmentController.close();
        }
    }

    private void pagePopAll(boolean z) {
        z = this.appRuntime.getPageStack().size();
        for (boolean z2 = false; z2 < z; z2++) {
            pagePop(false);
        }
    }

    private void pagePop() {
        pagePop(true);
    }

    private void pagePop(boolean z) {
        if (z) {
            boolean z2 = true;
            if (!this.rootLayout.getChildCount()) {
                z2 = false;
            }
            z = ((Page) this.appRuntime.getPageStack().peek()).getPanel();
            this.appRuntime.pop(false);
            z.animOut(z2, new AppContainerImpl$3(this, z));
            return;
        }
        z = ((Page) this.appRuntime.getPageStack().peek()).getPanel();
        this.appRuntime.pop(false);
        this.rootLayout.removeView(z.getPanelView());
        z.release();
    }

    public Hashtable<String, Plugin> getPlugins() {
        AppRuntime appRuntime = this.appRuntime;
        if (appRuntime != null) {
            return appRuntime.getPlugins();
        }
        return super.getPlugins();
    }

    public String getEndStr(String str) {
        return str.substring(str.lastIndexOf(".") + 1);
    }

    public void processConfigs(Map map) {
        super.processConfigs(map);
        String str = "window";
        if (map.get(str) != null) {
            Map map2 = (Map) map.get(str);
            String str2 = "enablePullDownRefresh";
            boolean z = true;
            boolean z2 = map2.get(str2) != null && ((Boolean) map2.get(str2)).booleanValue();
            this.enablePullDownRefresh = z2;
            str2 = "navigationStyle";
            if (map2.get(str2) != null) {
                if (map2.get(str2).equals(SchedulerSupport.CUSTOM)) {
                    z = false;
                }
            }
            this.isDefaultNavigationBar = z;
            if (this.isDefaultNavigationBar) {
                this.navigationBarParams = map2;
            }
        }
        str = "tabBar";
        if (map.get(str) != null) {
            this.tabBarParams = (Map) map.get(str);
            TabBar tabBar = this.tabBar;
            if (tabBar != null) {
                tabBar.init(this.rootLayout, this.tabBarParams);
            }
        }
        this.pages = (List) map.get("pages");
        map = this.appRuntime;
        if (map != null) {
            map.setPageList(this.pages);
        }
    }

    void navigate(Map map) {
        String str = "data";
        if (map.get(str) != null) {
            map = (Map) new Gson().fromJson(map.get(str).toString(), Map.class);
            if ("self".equals(map.get("target").toString())) {
                if ("navigate".equals(map.get("open-type").toString())) {
                    this.webAppCallBack.navigateTo(map.get("url").toString());
                }
            }
        }
    }

    public void registerPlugin(Plugin plugin) {
        plugin.webViewFragment = this.webFragmentController;
        Object obj = this.appRuntime;
        plugin.executor = obj;
        obj.getPlugins().put(plugin.getName(), plugin);
    }

    public void release() {
        AppRuntime appRuntime = this.appRuntime;
        if (appRuntime != null) {
            appRuntime.release();
        }
        PagePanelBuilder pagePanelBuilder = this.pagePanelBuilder;
        if (pagePanelBuilder != null) {
            pagePanelBuilder.release();
            this.pagePanelBuilder = null;
        }
        LinearLayout linearLayout = this.linearLayout;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.linearLayout = null;
        }
        linearLayout = this.tabLayout;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.tabLayout = null;
        }
        FrameLayout frameLayout = this.rootLayout;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.rootLayout = null;
        }
        TabBar tabBar = this.tabBar;
        if (tabBar != null) {
            tabBar.release();
        }
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
