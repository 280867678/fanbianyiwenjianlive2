package com.gen.p172mh.webapps.listener;

import android.graphics.drawable.Drawable;

/* renamed from: com.gen.mh.webapps.listener.ITabBarOperation */
/* loaded from: classes4.dex */
public interface ITabBarOperation {
    void loadIcon(String str, ImageCallBack<Drawable> imageCallBack);

    void onClick(int i, String str);
}
