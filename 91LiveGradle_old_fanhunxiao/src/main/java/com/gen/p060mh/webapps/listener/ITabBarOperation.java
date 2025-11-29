package com.gen.p060mh.webapps.listener;

import android.graphics.drawable.Drawable;

/* renamed from: com.gen.mh.webapps.listener.ITabBarOperation */
public interface ITabBarOperation {
    void loadIcon(String str, ImageCallBack<Drawable> imageCallBack);

    void onClick(int i, String str);
}
