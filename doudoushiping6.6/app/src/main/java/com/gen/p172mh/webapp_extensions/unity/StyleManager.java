package com.gen.p172mh.webapp_extensions.unity;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.text.InputFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alipay.sdk.widget.C2812j;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapp_extensions.unity.StyleManager;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.constants.C8903d;
import com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.unity.StyleManager */
/* loaded from: classes4.dex */
public class StyleManager extends Unity {
    ImageView backImageView;
    int color;
    Context context;
    int lastSelectIndex;
    LinearLayout rootToolBar;
    int selectedColor;
    SwipeRefreshLayout swipeRefreshLayout;
    LinearLayout tabLayout;
    TextView titleView;
    RelativeLayout toolBarLayout;
    Unity.Method showTabBar = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$vZSkiuq6yciYkoQScRIX_O70XKU
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$1$StyleManager(methodCallback, objArr);
        }
    };
    Unity.Method hideTabBar = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$ln-cnpu60c9XbP-OyQ2ApWgqV_M
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$3$StyleManager(methodCallback, objArr);
        }
    };
    Unity.Method showTabBarRedDot = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$KEa0OFb6qBi1o_WP_TCzwQjnapc
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$5$StyleManager(methodCallback, objArr);
        }
    };
    Unity.Method hideTabBarRedDot = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$HwHC_6iDVKczDP6S7qIY2E69ARU
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$7$StyleManager(methodCallback, objArr);
        }
    };
    Unity.Method setTabBarBadge = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$Q8oFPGUpa_Erjc-VP5LIEJs8xaI
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$9$StyleManager(methodCallback, objArr);
        }
    };
    Unity.Method setBackButtonHidden = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.1
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final boolean booleanValue = ((Boolean) ((List) objArr[0]).get(0)).booleanValue();
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.backImageView.setVisibility(booleanValue ? 8 : 0);
                    }
                }
            });
            methodCallback.run(C16398a.f51290X);
        }
    };
    Unity.Method setupView = new C54145();
    Unity.Method setNavigationBarHidden = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.6
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final boolean booleanValue = ((Boolean) ((List) objArr[0]).get(0)).booleanValue();
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.6.1
                @Override // java.lang.Runnable
                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.rootToolBar.setVisibility(booleanValue ? 8 : 0);
                    }
                }
            });
            methodCallback.run(C16398a.f51290X);
        }
    };
    Unity.Method setNavigationBgColor = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.7
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final String str = (String) ((List) objArr[0]).get(0);
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.7.1
                @Override // java.lang.Runnable
                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.rootToolBar.setBackgroundColor(Utils.colorFromCSS(str));
                    }
                }
            });
            methodCallback.run(C16398a.f51290X);
        }
    };
    Unity.Method setNavigationTextColor = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.8
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final int colorFromCSS = Utils.colorFromCSS((String) ((List) objArr[0]).get(0));
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.8.1
                @Override // java.lang.Runnable
                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.titleView.setTextColor(colorFromCSS);
                        StyleManager.this.backImageView.setImageDrawable(Utils.tintDrawable(ContextCompat.getDrawable(StyleManager.this.context, C5201R.C5203drawable.video_back), ColorStateList.valueOf(colorFromCSS)));
                    }
                }
            });
            methodCallback.run(C16398a.f51290X);
        }
    };
    Unity.Method setTitle = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.9
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final String str = (String) ((List) objArr[0]).get(0);
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.9.1
                @Override // java.lang.Runnable
                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.titleView.setText(str);
                    }
                }
            });
            methodCallback.run(C16398a.f51290X);
        }
    };
    Unity.Method setBackgroundColor = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.10
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final int colorFromCSS = Utils.colorFromCSS((String) ((List) objArr[0]).get(0));
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.10.1
                @Override // java.lang.Runnable
                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.getWebViewFragment().getWebParentContainer().setBackgroundColor(colorFromCSS);
                    }
                }
            });
            methodCallback.run(C16398a.f51290X);
        }
    };
    Unity.Method setupTabBar = new C540211();
    Unity.Method enablePullRefresh = new C540612();
    Unity.Method startPullDownRefresh = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.2
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.swipeRefreshLayout != null) {
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        StyleManager.this.swipeRefreshLayout.setEnabled(true);
                        StyleManager.this.swipeRefreshLayout.setRefreshing(true);
                        StyleManager.this.event(C2812j.f5818l, null, C16398a.f51290X);
                    }
                });
            }
            methodCallback.run(null);
        }
    };
    Unity.Method stopPullDownRefresh = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.3
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.swipeRefreshLayout != null) {
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        StyleManager.this.swipeRefreshLayout.setRefreshing(false);
                    }
                });
            }
            methodCallback.run(null);
        }
    };
    Unity.Method processConfig = new C54134();

    public StyleManager() {
        registerMethod("setBackButtonHidden", this.setBackButtonHidden);
        registerMethod("setupView", this.setupView);
        registerMethod("setNavigationBarHidden", this.setNavigationBarHidden);
        registerMethod("setNavigationBgColor", this.setNavigationBgColor);
        registerMethod("setNavigationTextColor", this.setNavigationTextColor);
        registerMethod(C2812j.f5810d, this.setTitle);
        registerMethod("setBackgroundColor", this.setBackgroundColor);
        registerMethod("setupTabBar", this.setupTabBar);
        registerMethod("enablePullRefresh", this.enablePullRefresh);
        registerMethod("startPullDownRefresh", this.startPullDownRefresh);
        registerMethod("stopPullDownRefresh", this.stopPullDownRefresh);
        registerMethod("processConfig", this.processConfig);
        registerMethod("showTabBar", this.showTabBar);
        registerMethod("hideTabBar", this.hideTabBar);
        registerMethod("showTabBarRedDot", this.showTabBarRedDot);
        registerMethod("hideTabBarRedDot", this.hideTabBarRedDot);
        registerMethod("setTabBarBadge", this.setTabBarBadge);
    }

    public /* synthetic */ void lambda$new$1$StyleManager(Unity.MethodCallback methodCallback, Object[] objArr) {
        final boolean booleanValue = ((Boolean) ((Map) ((List) objArr[0]).get(0)).get("animation")).booleanValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$zsDBRrHq1nBkOeGjdg1aUFEEdmY
                @Override // java.lang.Runnable
                public final void run() {
                    StyleManager.this.lambda$null$0$StyleManager(booleanValue);
                }
            });
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        methodCallback.run(hashMap);
    }

    public /* synthetic */ void lambda$null$0$StyleManager(boolean z) {
        getWebViewFragment().getAppController().showTabBar(true, z);
    }

    public /* synthetic */ void lambda$new$3$StyleManager(Unity.MethodCallback methodCallback, Object[] objArr) {
        final boolean booleanValue = ((Boolean) ((Map) ((List) objArr[0]).get(0)).get("animation")).booleanValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$dupVgGFa963nJyGuy72Esil9Gd4
                @Override // java.lang.Runnable
                public final void run() {
                    StyleManager.this.lambda$null$2$StyleManager(booleanValue);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$2$StyleManager(boolean z) {
        getWebViewFragment().getAppController().showTabBar(false, z);
    }

    public /* synthetic */ void lambda$new$5$StyleManager(Unity.MethodCallback methodCallback, Object[] objArr) {
        final int intValue = ((Number) ((Map) ((List) objArr[0]).get(0)).get(C8903d.f28972f)).intValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$skdIWG7iUmQnTpDhySx_dOyLWlg
                @Override // java.lang.Runnable
                public final void run() {
                    StyleManager.this.lambda$null$4$StyleManager(intValue);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$4$StyleManager(int i) {
        getWebViewFragment().getAppController().showTabBarRedDot(true, i);
    }

    public /* synthetic */ void lambda$new$7$StyleManager(Unity.MethodCallback methodCallback, Object[] objArr) {
        final int intValue = ((Number) ((Map) ((List) objArr[0]).get(0)).get(C8903d.f28972f)).intValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$NlQlacP8yHU_ma_uGF18PcEd3MA
                @Override // java.lang.Runnable
                public final void run() {
                    StyleManager.this.lambda$null$6$StyleManager(intValue);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$6$StyleManager(int i) {
        getWebViewFragment().getAppController().showTabBarRedDot(false, i);
    }

    public /* synthetic */ void lambda$new$9$StyleManager(Unity.MethodCallback methodCallback, Object[] objArr) {
        final int intValue = ((Number) ((Map) ((List) objArr[0]).get(0)).get(C8903d.f28972f)).intValue();
        final String str = (String) ((Map) ((List) objArr[0]).get(0)).get("text");
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$W55oba1_MbXO-etLFhQF5axMq4M
                @Override // java.lang.Runnable
                public final void run() {
                    StyleManager.this.lambda$null$8$StyleManager(intValue, str);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$8$StyleManager(int i, String str) {
        getWebViewFragment().getAppController().setTabBarBadge(true, i, str);
    }

    @Override // com.gen.p172mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        this.context = getWebViewFragment().getContext();
    }

    /* renamed from: com.gen.mh.webapp_extensions.unity.StyleManager$5 */
    /* loaded from: classes4.dex */
    class C54145 implements Unity.Method {
        C54145() {
        }

        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.context != null) {
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        StyleManager.this.rootToolBar = new LinearLayout(StyleManager.this.context);
                        StyleManager.this.rootToolBar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                        StyleManager.this.rootToolBar.setOrientation(1);
                        StyleManager.this.rootToolBar.setPadding(0, Utils.getStatusBarHeight(StyleManager.this.context), 0, 0);
                        StyleManager.this.toolBarLayout = new RelativeLayout(StyleManager.this.context);
                        StyleManager.this.rootToolBar.addView(StyleManager.this.toolBarLayout);
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                        StyleManager.this.backImageView = new ImageView(StyleManager.this.context);
                        StyleManager.this.backImageView.setVisibility(8);
                        int d2p = (int) Utils.d2p(StyleManager.this.context, 12);
                        StyleManager.this.backImageView.setPadding(d2p, 0, d2p, 0);
                        StyleManager.this.backImageView.setImageResource(C5201R.C5203drawable.video_back);
                        layoutParams.addRule(15);
                        StyleManager.this.backImageView.setLayoutParams(layoutParams);
                        StyleManager.this.toolBarLayout.addView(StyleManager.this.backImageView);
                        StyleManager.this.backImageView.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.5.1.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                Logger.m51440i("onBackClick", StyleManager.this.getId());
                                StyleManager.this.event("backclick", null, new Object[0]);
                            }
                        });
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                        StyleManager.this.titleView = new TextView(StyleManager.this.context);
                        StyleManager.this.titleView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(12)});
                        StyleManager.this.titleView.setTextSize(16.0f);
                        layoutParams2.addRule(13);
                        layoutParams2.addRule(15);
                        StyleManager.this.titleView.setLayoutParams(layoutParams2);
                        StyleManager.this.toolBarLayout.addView(StyleManager.this.titleView);
                        StyleManager.this.toolBarLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Utils.d2p(StyleManager.this.context, 48)));
                        StyleManager.this.getWebViewFragment().getWebParentContainer().addView(StyleManager.this.rootToolBar, 0);
                    }
                });
                methodCallback.run(C16398a.f51290X);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.unity.StyleManager$11 */
    /* loaded from: classes4.dex */
    public class C540211 implements Unity.Method {
        C540211() {
        }

        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.context != null) {
                Map map = (Map) ((List) objArr[0]).get(0);
                StyleManager.this.color = Utils.colorFromCSS(map.get(C6639b.f21530z).toString());
                StyleManager.this.selectedColor = Utils.colorFromCSS(map.get("selectedColor").toString());
                final int colorFromCSS = Utils.colorFromCSS(map.get(C6639b.f21525u).toString());
                final List list = (List) map.get("list");
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        StyleManager.this.tabLayout = new LinearLayout(StyleManager.this.context);
                        StyleManager.this.tabLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Utils.d2p(StyleManager.this.context, 65)));
                        StyleManager.this.tabLayout.setPadding(0, (int) Utils.d2p(StyleManager.this.context, 5), 0, (int) Utils.d2p(StyleManager.this.context, 5));
                        StyleManager.this.tabLayout.setBackgroundColor(colorFromCSS);
                        for (final int i = 0; i < list.size(); i++) {
                            Map map2 = (Map) list.get(i);
                            LinearLayout linearLayout = new LinearLayout(StyleManager.this.context);
                            linearLayout.setGravity(17);
                            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                            linearLayout.setOrientation(1);
                            final TextView textView = new TextView(StyleManager.this.context);
                            textView.setText(map2.get("text").toString());
                            textView.setTextColor(StyleManager.this.color);
                            textView.setTextSize(12.0f);
                            textView.setGravity(17);
                            linearLayout.addView(textView);
                            final ImageView imageView = new ImageView(StyleManager.this.context);
                            imageView.setLayoutParams(new LinearLayout.LayoutParams((int) Utils.d2p(StyleManager.this.context, 25), (int) Utils.d2p(StyleManager.this.context, 25)));
                            Logger.m51441i(ResourcesLoader.WORK_HOST + File.separator + map2.get("iconPath").toString());
                            StyleManager.this.lastSelectIndex = 0;
                            ImageEngine imageEngine = SelectionSpec.getInstance().imageEngine;
                            Context context = imageView.getContext();
                            imageEngine.load(context, imageView, "http://" + ResourcesLoader.WORK_HOST + File.separator + map2.get("iconPath").toString(), new CommonCallBack<Drawable>() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.11.1.1
                                /* renamed from: a */
                                public void onResult(Drawable drawable) {
                                    if (i == 0) {
                                        imageView.setImageDrawable(Utils.tintDrawable(drawable, ColorStateList.valueOf(StyleManager.this.selectedColor)));
                                        textView.setTextColor(StyleManager.this.selectedColor);
                                        return;
                                    }
                                    imageView.setImageDrawable(Utils.tintDrawable(drawable, ColorStateList.valueOf(StyleManager.this.color)));
                                    textView.setTextColor(StyleManager.this.color);
                                }

                                @Override // com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack
                                public void onFailure(Exception exc) {
                                    exc.printStackTrace();
                                }
                            });
                            linearLayout.addView(imageView, 0);
                            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.11.1.2
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (StyleManager.this.checkCanClick(i)) {
                                        if (StyleManager.this.setTabBarSelectPosition(StyleManager.this.lastSelectIndex, i)) {
                                            StyleManager.this.event("tabchange", null, Integer.valueOf(i));
                                        }
                                        StyleManager.this.lastSelectIndex = i;
                                        return;
                                    }
                                    Logger.m51437w("drawable  初始化 尚未完成 点击选中染色失败");
                                }
                            });
                            StyleManager.this.tabLayout.addView(linearLayout);
                        }
                        StyleManager.this.getWebViewFragment().getWebParentContainer().addView(StyleManager.this.tabLayout);
                    }
                });
                methodCallback.run(C16398a.f51290X);
            }
        }
    }

    /* renamed from: com.gen.mh.webapp_extensions.unity.StyleManager$12 */
    /* loaded from: classes4.dex */
    class C540612 implements Unity.Method {
        C540612() {
        }

        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.context != null) {
                final boolean booleanValue = ((Boolean) ((List) objArr[0]).get(0)).booleanValue();
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (booleanValue) {
                            if (StyleManager.this.swipeRefreshLayout == null) {
                                StyleManager.this.getWebViewFragment().getWebParentContainer().removeView(StyleManager.this.getWebViewFragment().provideView());
                                StyleManager.this.swipeRefreshLayout = new SwipeRefreshLayout(StyleManager.this.context);
                                StyleManager.this.swipeRefreshLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                                StyleManager.this.getWebViewFragment().getWebParentContainer().addView(StyleManager.this.swipeRefreshLayout, 1);
                                StyleManager.this.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.gen.mh.webapp_extensions.unity.StyleManager.12.1.1
                                    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
                                    public void onRefresh() {
                                        StyleManager.this.event(C2812j.f5818l, null, C16398a.f51290X);
                                    }
                                });
                            }
                            StyleManager.this.swipeRefreshLayout.setEnabled(true);
                        } else if (StyleManager.this.swipeRefreshLayout != null) {
                            StyleManager.this.swipeRefreshLayout.setEnabled(false);
                        }
                    }
                });
                methodCallback.run(C16398a.f51290X);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.unity.StyleManager$4 */
    /* loaded from: classes4.dex */
    public class C54134 implements Unity.Method {
        C54134() {
        }

        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Object obj = ((List) objArr[0]).get(0);
            if (obj instanceof Map) {
                final Map map = (Map) obj;
                if (map.containsKey("navigationBarTitleText") && StyleManager.this.rootToolBar != null) {
                    StyleManager.this.titleView.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$4$eC2xzdBt0FJyDG9h_5vFzQdLSMc
                        @Override // java.lang.Runnable
                        public final void run() {
                            StyleManager.C54134.this.m52119b(map);
                        }
                    });
                }
                if (map.containsKey("disableScroll") && StyleManager.this.swipeRefreshLayout != null) {
                    StyleManager.this.swipeRefreshLayout.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$StyleManager$4$q3DclgrCekw07_I82ZMMZoxkGhs
                        @Override // java.lang.Runnable
                        public final void run() {
                            StyleManager.C54134.this.m52120a(map);
                        }
                    });
                }
            }
            methodCallback.run(C16398a.f51290X);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m52119b(Map map) {
            StyleManager.this.titleView.setText(map.get("navigationBarTitleText").toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m52120a(Map map) {
            StyleManager.this.swipeRefreshLayout.setEnabled(((Boolean) map.get("disableScroll")).booleanValue());
        }
    }

    boolean checkCanClick(int i) {
        LinearLayout linearLayout;
        ImageView imageView;
        LinearLayout linearLayout2;
        ImageView imageView2;
        int i2 = this.lastSelectIndex;
        return (i2 == i || (linearLayout = (LinearLayout) this.tabLayout.getChildAt(i2)) == null || (imageView = (ImageView) linearLayout.getChildAt(0)) == null || imageView.getDrawable() == null || (linearLayout2 = (LinearLayout) this.tabLayout.getChildAt(i)) == null || (imageView2 = (ImageView) linearLayout2.getChildAt(0)) == null || imageView2.getDrawable() == null) ? false : true;
    }

    public boolean setTabBarSelectPosition(int i, int i2) {
        if (i == i2) {
            return false;
        }
        LinearLayout linearLayout = (LinearLayout) this.tabLayout.getChildAt(i);
        ImageView imageView = (ImageView) linearLayout.getChildAt(0);
        TextView textView = (TextView) linearLayout.getChildAt(1);
        if (!(this.color == 0 || this.selectedColor == 0)) {
            Utils.tintDrawable(imageView.getDrawable(), ColorStateList.valueOf(this.color));
            textView.setTextColor(this.color);
        }
        LinearLayout linearLayout2 = (LinearLayout) this.tabLayout.getChildAt(i2);
        ImageView imageView2 = (ImageView) linearLayout2.getChildAt(0);
        TextView textView2 = (TextView) linearLayout2.getChildAt(1);
        if (!(this.color == 0 || this.selectedColor == 0)) {
            Utils.tintDrawable(imageView2.getDrawable(), ColorStateList.valueOf(this.selectedColor));
            textView2.setTextColor(this.selectedColor);
        }
        return true;
    }

    @Override // com.gen.p172mh.webapps.unity.Unity
    public void unload() {
        super.unload();
    }
}
