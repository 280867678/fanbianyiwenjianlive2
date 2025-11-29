package com.gen.mh.webapps.build.tabbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import com.gen.mh.webapps.listener.ITabBarOperation;
import com.gen.mh.webapps.listener.ImageCallBack;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.Utils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.List;
import java.util.Map;

public class TabBarImpl implements TabBar {
    int color;
    LinearLayout contentLayout;
    List<Map> dataList;
    int lastSelectIndex = 0;
    int selectedColor;
    ITabBarOperation tabBarOperation;
    LinearLayout tabLayout;

    public void release() {
    }

    public void init(ViewGroup viewGroup, Map map) {
        Context context = viewGroup.getContext();
        viewGroup.removeAllViews();
        this.color = Utils.colorFromCSS(map.get(TtmlNode.ATTR_TTS_COLOR).toString());
        this.selectedColor = Utils.colorFromCSS(map.get("selectedColor").toString());
        int colorFromCSS = Utils.colorFromCSS(map.get("borderStyle").toString());
        String str = TtmlNode.ATTR_TTS_BACKGROUND_COLOR;
        int colorFromCSS2 = map.containsKey(str) ? Utils.colorFromCSS(map.get(str).toString()) : -1;
        View view = new View(context);
        view.setLayoutParams(new LayoutParams(-1, (int) Utils.d2p(context, 1)));
        view.setBackgroundColor(colorFromCSS);
        this.tabLayout = new LinearLayout(context);
        this.tabLayout.setOrientation(1);
        this.tabLayout.setBackgroundColor(colorFromCSS2);
        this.tabLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Utils.d2p(context, 60)));
        this.tabLayout.addView(view);
        this.dataList = (List) map.get("list");
        this.contentLayout = new LinearLayout(context);
        colorFromCSS = 0;
        this.contentLayout.setOrientation(0);
        this.contentLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Utils.d2p(context, 59)));
        this.tabLayout.addView(this.contentLayout);
        while (colorFromCSS < this.dataList.size()) {
            map = (Map) this.dataList.get(colorFromCSS);
            View linearLayout = new LinearLayout(context);
            linearLayout.setGravity(17);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            linearLayout.setOrientation(1);
            view = new DotView(context);
            view.setText(map.get("text").toString());
            linearLayout.addView(view);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(ResourcesLoader.WORK_HOST);
            stringBuilder.append(File.separator);
            Object obj = "iconPath";
            stringBuilder.append(map.get(obj).toString());
            Logger.i(stringBuilder.toString());
            ITabBarOperation iTabBarOperation = this.tabBarOperation;
            if (iTabBarOperation != null) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("http://");
                stringBuilder2.append(ResourcesLoader.WORK_HOST);
                stringBuilder2.append(File.separator);
                if (colorFromCSS == 0) {
                    obj = "selectedIconPath";
                }
                stringBuilder2.append(map.get(obj).toString());
                iTabBarOperation.loadIcon(stringBuilder2.toString(), new ImageCallBack<Drawable>() {
                    public void onResult(Drawable drawable) {
                        if (colorFromCSS == 0) {
                            view.setTextColor(TabBarImpl.this.selectedColor);
                            view.setImageDrawable(drawable);
                            return;
                        }
                        view.setTextColor(TabBarImpl.this.color);
                        view.setImageDrawable(drawable);
                    }

                    public void onFailure(Exception exception) {
                        exception.printStackTrace();
                    }
                });
            }
            linearLayout.setOnClickListener(new TabBarImpl$2(this, colorFromCSS, map));
            this.contentLayout.addView(linearLayout);
            colorFromCSS++;
        }
        viewGroup.addView(this.tabLayout);
    }

    boolean checkCanClick(int i) {
        int i2 = this.lastSelectIndex;
        if (i2 == i) {
            return false;
        }
        LinearLayout linearLayout = (LinearLayout) this.contentLayout.getChildAt(i2);
        if (linearLayout == null || ((DotView) linearLayout.getChildAt(0)) == null) {
            return false;
        }
        LinearLayout linearLayout2 = (LinearLayout) this.contentLayout.getChildAt(i);
        if (linearLayout2 == null || ((DotView) linearLayout2.getChildAt(0)) == null) {
            return false;
        }
        return true;
    }

    public boolean setTabBarSelectPosition(int i, int i2) {
        if (i == i2) {
            return false;
        }
        final DotView dotView = (DotView) ((LinearLayout) this.contentLayout.getChildAt(i)).getChildAt(0);
        String str = "http://";
        if (!(this.color == 0 || this.selectedColor == 0)) {
            Map map = (Map) this.dataList.get(i);
            ITabBarOperation iTabBarOperation = this.tabBarOperation;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(ResourcesLoader.WORK_HOST);
            stringBuilder.append(File.separator);
            stringBuilder.append(map.get("iconPath"));
            iTabBarOperation.loadIcon(stringBuilder.toString(), new ImageCallBack<Drawable>() {
                public void onFailure(Exception exception) {
                }

                public void onResult(Drawable drawable) {
                    dotView.setImageDrawable(drawable);
                }
            });
            dotView.setTextColor(this.color);
        }
        final DotView dotView2 = (DotView) ((LinearLayout) this.contentLayout.getChildAt(i2)).getChildAt(0);
        if (!(this.color == 0 || this.selectedColor == 0)) {
            Map map2 = (Map) this.dataList.get(i2);
            ITabBarOperation iTabBarOperation2 = this.tabBarOperation;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(ResourcesLoader.WORK_HOST);
            stringBuilder2.append(File.separator);
            stringBuilder2.append(map2.get("selectedIconPath"));
            iTabBarOperation2.loadIcon(stringBuilder2.toString(), new ImageCallBack<Drawable>() {
                public void onFailure(Exception exception) {
                }

                public void onResult(Drawable drawable) {
                    dotView2.setImageDrawable(drawable);
                }
            });
            dotView2.setTextColor(this.selectedColor);
        }
        return true;
    }

    public void setOperation(ITabBarOperation iTabBarOperation) {
        if (iTabBarOperation != null) {
            this.tabBarOperation = iTabBarOperation;
        }
    }

    public void showTabBarRedDot(boolean z, int i) {
        if (this.contentLayout.getChildCount() > i) {
            Logger.e("showTabBarRedDot", Integer.valueOf(i));
            ((DotView) ((LinearLayout) this.contentLayout.getChildAt(i)).getChildAt(0)).setBadgeText(z ? "" : false);
        }
    }

    public void setTabBarBadge(boolean z, int i, String str) {
        if (this.contentLayout.getChildCount() > i) {
            DotView dotView = (DotView) ((LinearLayout) this.contentLayout.getChildAt(i)).getChildAt(0);
            if (!z) {
                str = "";
            }
            dotView.setBadgeText(str);
        }
    }
}
