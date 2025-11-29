package com.gen.mh.webapps.listener;

import java.util.HashMap;

/* loaded from: classes6.dex */
public interface IWebDataOperation {
    boolean isCloseButtonHidden();

    boolean isLocalDefaults();

    void setAppID(String str);

    void setCloseButtonHidden(boolean z);

    void setInitParams(HashMap<String, Object> hashMap);

    void setLocalDefaults(boolean z);
}
