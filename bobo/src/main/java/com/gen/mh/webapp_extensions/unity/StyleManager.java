package com.gen.mh.webapp_extensions.unity;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.support.v4.widget.SwipeRefreshLayout;
import android.text.InputFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapp_extensions.unity.StyleManager;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.Utils;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StyleManager extends Unity {
    ImageView backImageView;
    int color;
    Context context;
    Unity.Method enablePullRefresh = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass9 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.context != null) {
                final boolean booleanValue = ((Boolean) ((List) objArr[0]).get(0)).booleanValue();
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass9.AnonymousClass1 */

                    public void run() {
                        if (booleanValue) {
                            if (StyleManager.this.swipeRefreshLayout == null) {
                                StyleManager.this.getWebViewFragment().getWebParentContainer().removeView(StyleManager.this.getWebViewFragment().provideView());
                                StyleManager.this.swipeRefreshLayout = new SwipeRefreshLayout(StyleManager.this.context);
                                StyleManager.this.swipeRefreshLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                                StyleManager.this.getWebViewFragment().getWebParentContainer().addView(StyleManager.this.swipeRefreshLayout, 1);
                                StyleManager.this.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                                    /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass9.AnonymousClass1.AnonymousClass1 */

                                    @Override // android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                                    public void onRefresh() {
                                        StyleManager.this.event("refresh", null, "success");
                                    }
                                });
                            }
                            StyleManager.this.swipeRefreshLayout.setEnabled(true);
                        } else if (StyleManager.this.swipeRefreshLayout != null) {
                            StyleManager.this.swipeRefreshLayout.setEnabled(false);
                        }
                    }
                });
                methodCallback.run("success");
            }
        }
    };
    Unity.Method hideTabBar = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$lncnpu60c9XbPOyQ2ApWgqV_M */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$3$StyleManager(methodCallback, objArr);
        }
    };
    Unity.Method hideTabBarRedDot = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$HwHC_6iDVKczDP6S7qIY2E69ARU */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$7$StyleManager(methodCallback, objArr);
        }
    };
    int lastSelectIndex;
    Unity.Method processConfig = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass12 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Object obj = ((List) objArr[0]).get(0);
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map.containsKey("navigationBarTitleText") && StyleManager.this.rootToolBar != null) {
                    StyleManager.this.titleView.post(new Runnable(map) {
                        /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$12$QQTIyY3gbXV4yl_LjEPKalzbejQ */
                        private final /* synthetic */ Map f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            StyleManager.AnonymousClass12.this.lambda$call$0$StyleManager$12(this.f$1);
                        }
                    });
                }
                if (map.containsKey("disableScroll") && StyleManager.this.swipeRefreshLayout != null) {
                    StyleManager.this.swipeRefreshLayout.post(new Runnable(map) {
                        /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$12$yevNWAFydwK21EwtLllQy2WbCs */
                        private final /* synthetic */ Map f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            StyleManager.AnonymousClass12.this.lambda$call$1$StyleManager$12(this.f$1);
                        }
                    });
                }
            }
            methodCallback.run("success");
        }

        public /* synthetic */ void lambda$call$0$StyleManager$12(Map map) {
            StyleManager.this.titleView.setText(map.get("navigationBarTitleText").toString());
        }

        public /* synthetic */ void lambda$call$1$StyleManager$12(Map map) {
            StyleManager.this.swipeRefreshLayout.setEnabled(((Boolean) map.get("disableScroll")).booleanValue());
        }
    };
    LinearLayout rootToolBar;
    int selectedColor;
    Unity.Method setBackButtonHidden = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass1 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final boolean booleanValue = ((Boolean) ((List) objArr[0]).get(0)).booleanValue();
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass1.AnonymousClass1 */

                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.backImageView.setVisibility(booleanValue ? 8 : 0);
                    }
                }
            });
            methodCallback.run("success");
        }
    };
    Unity.Method setBackgroundColor = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass7 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final int colorFromCSS = Utils.colorFromCSS((String) ((List) objArr[0]).get(0));
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass7.AnonymousClass1 */

                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.getWebViewFragment().getWebParentContainer().setBackgroundColor(colorFromCSS);
                    }
                }
            });
            methodCallback.run("success");
        }
    };
    Unity.Method setNavigationBarHidden = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass3 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final boolean booleanValue = ((Boolean) ((List) objArr[0]).get(0)).booleanValue();
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass3.AnonymousClass1 */

                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.rootToolBar.setVisibility(booleanValue ? 8 : 0);
                    }
                }
            });
            methodCallback.run("success");
        }
    };
    Unity.Method setNavigationBgColor = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass4 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final String str = (String) ((List) objArr[0]).get(0);
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass4.AnonymousClass1 */

                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.rootToolBar.setBackgroundColor(Utils.colorFromCSS(str));
                    }
                }
            });
            methodCallback.run("success");
        }
    };
    Unity.Method setNavigationTextColor = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass5 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final int colorFromCSS = Utils.colorFromCSS((String) ((List) objArr[0]).get(0));
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass5.AnonymousClass1 */

                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.titleView.setTextColor(colorFromCSS);
                        StyleManager.this.backImageView.setImageDrawable(Utils.tintDrawable(ContextCompat.getDrawable(StyleManager.this.context, R.drawable.video_back), ColorStateList.valueOf(colorFromCSS)));
                    }
                }
            });
            methodCallback.run("success");
        }
    };
    Unity.Method setTabBarBadge = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$Q8oFPGUpa_ErjcVP5LIEJs8xaI */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$9$StyleManager(methodCallback, objArr);
        }
    };
    Unity.Method setTitle = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass6 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final String str = (String) ((List) objArr[0]).get(0);
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass6.AnonymousClass1 */

                public void run() {
                    if (StyleManager.this.rootToolBar != null) {
                        StyleManager.this.titleView.setText(str);
                    }
                }
            });
            methodCallback.run("success");
        }
    };
    Unity.Method setupTabBar = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass8 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.context != null) {
                Map map = (Map) ((List) objArr[0]).get(0);
                StyleManager.this.color = Utils.colorFromCSS(map.get("color").toString());
                StyleManager.this.selectedColor = Utils.colorFromCSS(map.get("selectedColor").toString());
                final int colorFromCSS = Utils.colorFromCSS(map.get("backgroundColor").toString());
                final List list = (List) map.get("list");
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass8.AnonymousClass1 */

                    public void run() {
                        StyleManager.this.tabLayout = new LinearLayout(StyleManager.this.context);
                        StyleManager.this.tabLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Utils.d2p(StyleManager.this.context, 65)));
                        StyleManager.this.tabLayout.setPadding(0, (int) Utils.d2p(StyleManager.this.context, 5), 0, (int) Utils.d2p(StyleManager.this.context, 5));
                        StyleManager.this.tabLayout.setBackgroundColor(colorFromCSS);
                        for (final int i = 0; i < list.size(); i++) {
                            Map map = (Map) list.get(i);
                            LinearLayout linearLayout = new LinearLayout(StyleManager.this.context);
                            linearLayout.setGravity(17);
                            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                            linearLayout.setOrientation(1);
                            final TextView textView = new TextView(StyleManager.this.context);
                            textView.setText(map.get("text").toString());
                            textView.setTextColor(StyleManager.this.color);
                            textView.setTextSize(12.0f);
                            textView.setGravity(17);
                            linearLayout.addView(textView);
                            final ImageView imageView = new ImageView(StyleManager.this.context);
                            imageView.setLayoutParams(new LinearLayout.LayoutParams((int) Utils.d2p(StyleManager.this.context, 25), (int) Utils.d2p(StyleManager.this.context, 25)));
                            Logger.i(ResourcesLoader.WORK_HOST + File.separator + map.get("iconPath").toString());
                            StyleManager.this.lastSelectIndex = 0;
                            ImageEngine imageEngine = SelectionSpec.getInstance().imageEngine;
                            Context context = imageView.getContext();
                            imageEngine.load(context, imageView, "http://" + ResourcesLoader.WORK_HOST + File.separator + map.get("iconPath").toString(), new CommonCallBack<Drawable>() {
                                /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass8.AnonymousClass1.AnonymousClass1 */

                                public void onResult(Drawable drawable) {
                                    if (i == 0) {
                                        imageView.setImageDrawable(Utils.tintDrawable(drawable, ColorStateList.valueOf(StyleManager.this.selectedColor)));
                                        textView.setTextColor(StyleManager.this.selectedColor);
                                        return;
                                    }
                                    imageView.setImageDrawable(Utils.tintDrawable(drawable, ColorStateList.valueOf(StyleManager.this.color)));
                                    textView.setTextColor(StyleManager.this.color);
                                }

                                @Override // com.mh.webappStart.android_plugin_impl.callback.CommonCallBack
                                public void onFailure(Exception exc) {
                                    exc.printStackTrace();
                                }
                            });
                            linearLayout.addView(imageView, 0);
                            linearLayout.setOnClickListener(new View.OnClickListener() {
                                /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass8.AnonymousClass1.AnonymousClass2 */

                                public void onClick(View view) {
                                    if (StyleManager.this.checkCanClick(i)) {
                                        if (StyleManager.this.setTabBarSelectPosition(StyleManager.this.lastSelectIndex, i)) {
                                            StyleManager.this.event("tabchange", null, Integer.valueOf(i));
                                        }
                                        StyleManager.this.lastSelectIndex = i;
                                        return;
                                    }
                                    Logger.w("drawable  初始化 尚未完成 点击选中染色失败");
                                }
                            });
                            StyleManager.this.tabLayout.addView(linearLayout);
                        }
                        StyleManager.this.getWebViewFragment().getWebParentContainer().addView(StyleManager.this.tabLayout);
                    }
                });
                methodCallback.run("success");
            }
        }
    };
    Unity.Method setupView = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass2 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.context != null) {
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass2.AnonymousClass1 */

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
                        StyleManager.this.backImageView.setImageResource(R.drawable.video_back);
                        layoutParams.addRule(15);
                        StyleManager.this.backImageView.setLayoutParams(layoutParams);
                        StyleManager.this.toolBarLayout.addView(StyleManager.this.backImageView);
                        StyleManager.this.backImageView.setOnClickListener(new View.OnClickListener() {
                            /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass2.AnonymousClass1.AnonymousClass1 */

                            public void onClick(View view) {
                                Logger.i("onBackClick", StyleManager.this.getId());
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
                methodCallback.run("success");
            }
        }
    };
    Unity.Method showTabBar = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$vZSkiuq6yciYkoQScRIX_O70XKU */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$1$StyleManager(methodCallback, objArr);
        }
    };
    Unity.Method showTabBarRedDot = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$KEa0OFb6qBi1o_WP_TCzwQjnapc */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public final void call(Unity.MethodCallback methodCallback, Object[] objArr) {
            StyleManager.this.lambda$new$5$StyleManager(methodCallback, objArr);
        }
    };
    Unity.Method startPullDownRefresh = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass10 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.swipeRefreshLayout != null) {
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass10.AnonymousClass1 */

                    public void run() {
                        StyleManager.this.swipeRefreshLayout.setEnabled(true);
                        StyleManager.this.swipeRefreshLayout.setRefreshing(true);
                        StyleManager.this.event("refresh", null, "success");
                    }
                });
            }
            methodCallback.run(null);
        }
    };
    Unity.Method stopPullDownRefresh = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass11 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.swipeRefreshLayout != null) {
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
                    /* class com.gen.mh.webapp_extensions.unity.StyleManager.AnonymousClass11.AnonymousClass1 */

                    public void run() {
                        StyleManager.this.swipeRefreshLayout.setRefreshing(false);
                    }
                });
            }
            methodCallback.run(null);
        }
    };
    SwipeRefreshLayout swipeRefreshLayout;
    LinearLayout tabLayout;
    TextView titleView;
    RelativeLayout toolBarLayout;

    public StyleManager() {
        registerMethod("setBackButtonHidden", this.setBackButtonHidden);
        registerMethod("setupView", this.setupView);
        registerMethod("setNavigationBarHidden", this.setNavigationBarHidden);
        registerMethod("setNavigationBgColor", this.setNavigationBgColor);
        registerMethod("setNavigationTextColor", this.setNavigationTextColor);
        registerMethod("setTitle", this.setTitle);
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
        boolean booleanValue = ((Boolean) ((Map) ((List) objArr[0]).get(0)).get("animation")).booleanValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable(booleanValue) {
                /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$zsDBRrHq1nBkOeGjdg1aUFEEdmY */
                private final /* synthetic */ boolean f$1;

                {
                    this.f$1 = r2;
                }

                public final void run() {
                    StyleManager.this.lambda$null$0$StyleManager(this.f$1);
                }
            });
        }
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        methodCallback.run(hashMap);
    }

    public /* synthetic */ void lambda$null$0$StyleManager(boolean z) {
        getWebViewFragment().getAppController().showTabBar(true, z);
    }

    public /* synthetic */ void lambda$new$3$StyleManager(Unity.MethodCallback methodCallback, Object[] objArr) {
        boolean booleanValue = ((Boolean) ((Map) ((List) objArr[0]).get(0)).get("animation")).booleanValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable(booleanValue) {
                /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$dupVgGFa963nJyGuy72Esil9Gd4 */
                private final /* synthetic */ boolean f$1;

                {
                    this.f$1 = r2;
                }

                public final void run() {
                    StyleManager.this.lambda$null$2$StyleManager(this.f$1);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$2$StyleManager(boolean z) {
        getWebViewFragment().getAppController().showTabBar(false, z);
    }

    public /* synthetic */ void lambda$new$5$StyleManager(Unity.MethodCallback methodCallback, Object[] objArr) {
        int intValue = ((Number) ((Map) ((List) objArr[0]).get(0)).get("index")).intValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable(intValue) {
                /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$skdIWG7iUmQnTpDhySx_dOyLWlg */
                private final /* synthetic */ int f$1;

                {
                    this.f$1 = r2;
                }

                public final void run() {
                    StyleManager.this.lambda$null$4$StyleManager(this.f$1);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$4$StyleManager(int i) {
        getWebViewFragment().getAppController().showTabBarRedDot(true, i);
    }

    public /* synthetic */ void lambda$new$7$StyleManager(Unity.MethodCallback methodCallback, Object[] objArr) {
        int intValue = ((Number) ((Map) ((List) objArr[0]).get(0)).get("index")).intValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable(intValue) {
                /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$NlQlacP8yHU_ma_uGF18PcEd3MA */
                private final /* synthetic */ int f$1;

                {
                    this.f$1 = r2;
                }

                public final void run() {
                    StyleManager.this.lambda$null$6$StyleManager(this.f$1);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$6$StyleManager(int i) {
        getWebViewFragment().getAppController().showTabBarRedDot(false, i);
    }

    public /* synthetic */ void lambda$new$9$StyleManager(Unity.MethodCallback methodCallback, Object[] objArr) {
        int intValue = ((Number) ((Map) ((List) objArr[0]).get(0)).get("index")).intValue();
        String str = (String) ((Map) ((List) objArr[0]).get(0)).get("text");
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new Runnable(intValue, str) {
                /* class com.gen.mh.webapp_extensions.unity.$$Lambda$StyleManager$W55oba1_MbXOetLFhQF5axMq4M */
                private final /* synthetic */ int f$1;
                private final /* synthetic */ String f$2;

                {
                    this.f$1 = r2;
                    this.f$2 = r3;
                }

                public final void run() {
                    StyleManager.this.lambda$null$8$StyleManager(this.f$1, this.f$2);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$8$StyleManager(int i, String str) {
        getWebViewFragment().getAppController().setTabBarBadge(true, i, str);
    }

    @Override // com.gen.mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        this.context = getWebViewFragment().getContext();
    }

    /* access modifiers changed from: package-private */
    public boolean checkCanClick(int i) {
        LinearLayout linearLayout;
        ImageView imageView;
        LinearLayout linearLayout2;
        ImageView imageView2;
        int i2 = this.lastSelectIndex;
        if (i2 == i || (linearLayout = (LinearLayout) this.tabLayout.getChildAt(i2)) == null || (imageView = (ImageView) linearLayout.getChildAt(0)) == null || imageView.getDrawable() == null || (linearLayout2 = (LinearLayout) this.tabLayout.getChildAt(i)) == null || (imageView2 = (ImageView) linearLayout2.getChildAt(0)) == null || imageView2.getDrawable() == null) {
            return false;
        }
        return true;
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

    @Override // com.gen.mh.webapps.unity.Unity
    public void unload() {
        super.unload();
    }
}
