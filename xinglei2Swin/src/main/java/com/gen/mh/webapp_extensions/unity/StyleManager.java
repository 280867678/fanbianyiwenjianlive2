package com.gen.mh.webapp_extensions.unity;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alipay.sdk.widget.j;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Utils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StyleManager extends Unity {
    ImageView backImageView;
    int color;
    Context context;
    Method enablePullRefresh = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.context != null) {
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$9$1(this, ((Boolean) ((List) objArr[0]).get(0)).booleanValue()));
                methodCallback.run("success");
            }
        }
    };
    Method hideTabBar = new -$$Lambda$StyleManager$ln-cnpu60c9XbP-OyQ2ApWgqV_M();
    Method hideTabBarRedDot = new -$$Lambda$StyleManager$HwHC_6iDVKczDP6S7qIY2E69ARU();
    int lastSelectIndex;
    Method processConfig = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = ((List) objArr[0]).get(0);
            if (objArr instanceof Map) {
                Map map = (Map) objArr;
                if (map.containsKey("navigationBarTitleText")) {
                    StyleManager styleManager = StyleManager.this;
                    if (styleManager.rootToolBar != null) {
                        styleManager.titleView.post(new -$$Lambda$StyleManager$12$QQTIyY3gbXV4yl_LjEPKalzbejQ(this, map));
                    }
                }
                if (map.containsKey("disableScroll")) {
                    ViewGroup viewGroup = StyleManager.this.swipeRefreshLayout;
                    if (viewGroup != null) {
                        viewGroup.post(new -$$Lambda$StyleManager$12$yevNWAFydwK21E-wtLllQy2WbCs(this, map));
                    }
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
    Method setBackButtonHidden = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$1$1(this, ((Boolean) ((List) objArr[0]).get(0)).booleanValue()));
            methodCallback.run("success");
        }
    };
    Method setBackgroundColor = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$7$1(this, Utils.colorFromCSS((String) ((List) objArr[0]).get(0))));
            methodCallback.run("success");
        }
    };
    Method setNavigationBarHidden = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$3$1(this, ((Boolean) ((List) objArr[0]).get(0)).booleanValue()));
            methodCallback.run("success");
        }
    };
    Method setNavigationBgColor = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$4$1(this, (String) ((List) objArr[0]).get(0)));
            methodCallback.run("success");
        }
    };
    Method setNavigationTextColor = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$5$1(this, Utils.colorFromCSS((String) ((List) objArr[0]).get(0))));
            methodCallback.run("success");
        }
    };
    Method setTabBarBadge = new -$$Lambda$StyleManager$Q8oFPGUpa_Erjc-VP5LIEJs8xaI();
    Method setTitle = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$6$1(this, (String) ((List) objArr[0]).get(0)));
            methodCallback.run("success");
        }
    };
    Method setupTabBar = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            if (StyleManager.this.context != null) {
                Map map = (Map) ((List) objArr[0]).get(0);
                StyleManager.this.color = Utils.colorFromCSS(map.get(TtmlNode.ATTR_TTS_COLOR).toString());
                StyleManager.this.selectedColor = Utils.colorFromCSS(map.get("selectedColor").toString());
                StyleManager.this.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$8$1(this, Utils.colorFromCSS(map.get(TtmlNode.ATTR_TTS_BACKGROUND_COLOR).toString()), (List) map.get("list")));
                methodCallback.run("success");
            }
        }
    };
    Method setupView = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = StyleManager.this;
            if (objArr.context != null) {
                objArr.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$2$1(this));
                methodCallback.run("success");
            }
        }
    };
    Method showTabBar = new -$$Lambda$StyleManager$vZSkiuq6yciYkoQScRIX_O70XKU();
    Method showTabBarRedDot = new -$$Lambda$StyleManager$KEa0OFb6qBi1o_WP_TCzwQjnapc();
    Method startPullDownRefresh = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = StyleManager.this;
            if (objArr.swipeRefreshLayout != null) {
                objArr.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$10$1(this));
            }
            methodCallback.run(null);
        }
    };
    Method stopPullDownRefresh = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = StyleManager.this;
            if (objArr.swipeRefreshLayout != null) {
                objArr.getWebViewFragment().getActivity().runOnUiThread(new StyleManager$11$1(this));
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
        registerMethod(j.d, this.setTitle);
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

    public /* synthetic */ void lambda$new$1$StyleManager(MethodCallback methodCallback, Object[] objArr) {
        objArr = ((Boolean) ((Map) ((List) objArr[0]).get(0)).get("animation")).booleanValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new -$$Lambda$StyleManager$zsDBRrHq1nBkOeGjdg1aUFEEdmY(this, objArr));
        }
        objArr = new HashMap();
        objArr.put("success", Boolean.valueOf(true));
        methodCallback.run(objArr);
    }

    public /* synthetic */ void lambda$null$0$StyleManager(boolean z) {
        getWebViewFragment().getAppController().showTabBar(true, z);
    }

    public /* synthetic */ void lambda$new$3$StyleManager(MethodCallback methodCallback, Object[] objArr) {
        methodCallback = ((Boolean) ((Map) ((List) objArr[0]).get(0)).get("animation")).booleanValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new -$$Lambda$StyleManager$dupVgGFa963nJyGuy72Esil9Gd4(this, methodCallback));
        }
    }

    public /* synthetic */ void lambda$null$2$StyleManager(boolean z) {
        getWebViewFragment().getAppController().showTabBar(false, z);
    }

    public /* synthetic */ void lambda$new$5$StyleManager(MethodCallback methodCallback, Object[] objArr) {
        methodCallback = ((Number) ((Map) ((List) objArr[0]).get(0)).get("index")).intValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new -$$Lambda$StyleManager$skdIWG7iUmQnTpDhySx_dOyLWlg(this, methodCallback));
        }
    }

    public /* synthetic */ void lambda$null$4$StyleManager(int i) {
        getWebViewFragment().getAppController().showTabBarRedDot(true, i);
    }

    public /* synthetic */ void lambda$new$7$StyleManager(MethodCallback methodCallback, Object[] objArr) {
        methodCallback = ((Number) ((Map) ((List) objArr[0]).get(0)).get("index")).intValue();
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new -$$Lambda$StyleManager$NlQlacP8yHU_ma_uGF18PcEd3MA(this, methodCallback));
        }
    }

    public /* synthetic */ void lambda$null$6$StyleManager(int i) {
        getWebViewFragment().getAppController().showTabBarRedDot(false, i);
    }

    public /* synthetic */ void lambda$new$9$StyleManager(MethodCallback methodCallback, Object[] objArr) {
        int intValue = ((Number) ((Map) ((List) objArr[0]).get(0)).get("index")).intValue();
        String str = (String) ((Map) ((List) objArr[0]).get(0)).get("text");
        if (getWebViewFragment().getAppController() != null) {
            getWebViewFragment().getHandler().post(new -$$Lambda$StyleManager$W55oba1_MbXO-etLFhQF5axMq4M(this, intValue, str));
        }
    }

    public /* synthetic */ void lambda$null$8$StyleManager(int i, String str) {
        getWebViewFragment().getAppController().setTabBarBadge(true, i, str);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        this.context = getWebViewFragment().getContext();
    }

    boolean checkCanClick(int i) {
        int i2 = this.lastSelectIndex;
        if (i2 == i) {
            return false;
        }
        LinearLayout linearLayout = (LinearLayout) this.tabLayout.getChildAt(i2);
        if (linearLayout == null) {
            return false;
        }
        ImageView imageView = (ImageView) linearLayout.getChildAt(0);
        if (imageView == null || imageView.getDrawable() == null) {
            return false;
        }
        LinearLayout linearLayout2 = (LinearLayout) this.tabLayout.getChildAt(i);
        if (linearLayout2 == null) {
            return false;
        }
        ImageView imageView2 = (ImageView) linearLayout2.getChildAt(0);
        if (imageView2 == null || imageView2.getDrawable() == 0) {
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
        linearLayout = (LinearLayout) this.tabLayout.getChildAt(i2);
        ImageView imageView2 = (ImageView) linearLayout.getChildAt(0);
        textView = (TextView) linearLayout.getChildAt(1);
        if (!(this.color == 0 || this.selectedColor == 0)) {
            Utils.tintDrawable(imageView2.getDrawable(), ColorStateList.valueOf(this.selectedColor));
            textView.setTextColor(this.selectedColor);
        }
        return true;
    }

    public void unload() {
        super.unload();
    }
}
