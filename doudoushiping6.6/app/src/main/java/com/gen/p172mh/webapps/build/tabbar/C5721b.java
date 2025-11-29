package com.gen.p172mh.webapps.build.tabbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.gen.p172mh.webapps.listener.ITabBarOperation;
import com.gen.p172mh.webapps.listener.ImageCallBack;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.io.File;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.build.tabbar.b */
/* loaded from: classes4.dex */
public class C5721b implements AbstractC5720a {

    /* renamed from: a */
    LinearLayout f16697a;

    /* renamed from: b */
    ITabBarOperation f16698b;

    /* renamed from: c */
    int f16699c = 0;

    /* renamed from: d */
    LinearLayout f16700d;

    /* renamed from: e */
    int f16701e;

    /* renamed from: f */
    int f16702f;

    /* renamed from: g */
    List<Map> f16703g;

    @Override // com.gen.p172mh.webapps.build.tabbar.AbstractC5720a
    /* renamed from: a */
    public void mo51588a() {
    }

    @Override // com.gen.p172mh.webapps.build.tabbar.AbstractC5720a
    /* renamed from: a */
    public void mo51585a(ViewGroup viewGroup, Map map) {
        Context context = viewGroup.getContext();
        viewGroup.removeAllViews();
        this.f16701e = Utils.colorFromCSS(map.get(C6639b.f21530z).toString());
        this.f16702f = Utils.colorFromCSS(map.get("selectedColor").toString());
        int colorFromCSS = Utils.colorFromCSS(map.get("borderStyle").toString());
        int colorFromCSS2 = map.containsKey(C6639b.f21525u) ? Utils.colorFromCSS(map.get(C6639b.f21525u).toString()) : -1;
        View view = new View(context);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) Utils.d2p(context, 1)));
        view.setBackgroundColor(colorFromCSS);
        this.f16697a = new LinearLayout(context);
        this.f16697a.setOrientation(1);
        this.f16697a.setBackgroundColor(colorFromCSS2);
        this.f16697a.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Utils.d2p(context, 60)));
        this.f16697a.addView(view);
        this.f16703g = (List) map.get("list");
        this.f16700d = new LinearLayout(context);
        this.f16700d.setOrientation(0);
        this.f16700d.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Utils.d2p(context, 59)));
        this.f16697a.addView(this.f16700d);
        for (final int i = 0; i < this.f16703g.size(); i++) {
            final Map map2 = this.f16703g.get(i);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setGravity(17);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            linearLayout.setOrientation(1);
            final DotView dotView = new DotView(context);
            dotView.setText(map2.get("text").toString());
            linearLayout.addView(dotView);
            StringBuilder sb = new StringBuilder();
            sb.append(ResourcesLoader.WORK_HOST);
            sb.append(File.separator);
            String str = "iconPath";
            sb.append(map2.get(str).toString());
            Logger.m51441i(sb.toString());
            ITabBarOperation iTabBarOperation = this.f16698b;
            if (iTabBarOperation != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("http://");
                sb2.append(ResourcesLoader.WORK_HOST);
                sb2.append(File.separator);
                if (i == 0) {
                    str = "selectedIconPath";
                }
                sb2.append(map2.get(str).toString());
                iTabBarOperation.loadIcon(sb2.toString(), new ImageCallBack<Drawable>() { // from class: com.gen.mh.webapps.build.tabbar.b.1
                    /* renamed from: a */
                    public void onResult(Drawable drawable) {
                        if (i == 0) {
                            dotView.setTextColor(C5721b.this.f16702f);
                            dotView.setImageDrawable(drawable);
                            return;
                        }
                        dotView.setTextColor(C5721b.this.f16701e);
                        dotView.setImageDrawable(drawable);
                    }

                    @Override // com.gen.p172mh.webapps.listener.ImageCallBack
                    public void onFailure(Exception exc) {
                        exc.printStackTrace();
                    }
                });
            }
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapps.build.tabbar.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (C5721b.this.m51587a(i)) {
                        C5721b bVar = C5721b.this;
                        bVar.m51586a(bVar.f16699c, i);
                        C5721b bVar2 = C5721b.this;
                        bVar2.f16699c = i;
                        if (bVar2.f16698b != null) {
                            ITabBarOperation iTabBarOperation2 = C5721b.this.f16698b;
                            int i2 = i;
                            iTabBarOperation2.onClick(i2, File.separator + map2.get("pagePath").toString());
                        }
                    }
                }
            });
            this.f16700d.addView(linearLayout);
        }
        viewGroup.addView(this.f16697a);
    }

    /* renamed from: a */
    boolean m51587a(int i) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        int i2 = this.f16699c;
        return (i2 == i || (linearLayout = (LinearLayout) this.f16700d.getChildAt(i2)) == null || ((DotView) linearLayout.getChildAt(0)) == null || (linearLayout2 = (LinearLayout) this.f16700d.getChildAt(i)) == null || ((DotView) linearLayout2.getChildAt(0)) == null) ? false : true;
    }

    /* renamed from: a */
    public boolean m51586a(int i, int i2) {
        if (i == i2) {
            return false;
        }
        final DotView dotView = (DotView) ((LinearLayout) this.f16700d.getChildAt(i)).getChildAt(0);
        if (!(this.f16701e == 0 || this.f16702f == 0)) {
            ITabBarOperation iTabBarOperation = this.f16698b;
            iTabBarOperation.loadIcon("http://" + ResourcesLoader.WORK_HOST + File.separator + this.f16703g.get(i).get("iconPath"), new ImageCallBack<Drawable>() { // from class: com.gen.mh.webapps.build.tabbar.b.3
                @Override // com.gen.p172mh.webapps.listener.ImageCallBack
                public void onFailure(Exception exc) {
                }

                /* renamed from: a */
                public void onResult(Drawable drawable) {
                    dotView.setImageDrawable(drawable);
                }
            });
            dotView.setTextColor(this.f16701e);
        }
        final DotView dotView2 = (DotView) ((LinearLayout) this.f16700d.getChildAt(i2)).getChildAt(0);
        if (this.f16701e == 0 || this.f16702f == 0) {
            return true;
        }
        ITabBarOperation iTabBarOperation2 = this.f16698b;
        iTabBarOperation2.loadIcon("http://" + ResourcesLoader.WORK_HOST + File.separator + this.f16703g.get(i2).get("selectedIconPath"), new ImageCallBack<Drawable>() { // from class: com.gen.mh.webapps.build.tabbar.b.4
            @Override // com.gen.p172mh.webapps.listener.ImageCallBack
            public void onFailure(Exception exc) {
            }

            /* renamed from: a */
            public void onResult(Drawable drawable) {
                dotView2.setImageDrawable(drawable);
            }
        });
        dotView2.setTextColor(this.f16702f);
        return true;
    }

    @Override // com.gen.p172mh.webapps.build.tabbar.AbstractC5720a
    /* renamed from: a */
    public void mo51584a(ITabBarOperation iTabBarOperation) {
        if (iTabBarOperation != null) {
            this.f16698b = iTabBarOperation;
        }
    }

    @Override // com.gen.p172mh.webapps.build.tabbar.AbstractC5720a
    /* renamed from: a */
    public void mo51583a(boolean z, int i) {
        if (this.f16700d.getChildCount() > i) {
            Logger.m51442e("showTabBarRedDot", Integer.valueOf(i));
            ((DotView) ((LinearLayout) this.f16700d.getChildAt(i)).getChildAt(0)).setBadgeText(z ? "" : null);
        }
    }

    @Override // com.gen.p172mh.webapps.build.tabbar.AbstractC5720a
    /* renamed from: a */
    public void mo51582a(boolean z, int i, String str) {
        if (this.f16700d.getChildCount() > i) {
            DotView dotView = (DotView) ((LinearLayout) this.f16700d.getChildAt(i)).getChildAt(0);
            if (!z) {
                str = "";
            }
            dotView.setBadgeText(str);
        }
    }
}
