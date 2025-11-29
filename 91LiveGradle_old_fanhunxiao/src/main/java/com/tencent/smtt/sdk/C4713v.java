package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.tencent.smtt.export.external.DexLoader;
import dalvik.system.DexClassLoader;

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.v */
public class C4713v {

    /* renamed from: a */
    protected DexLoader f2694a = null;

    public C4713v(DexLoader dexLoader) {
        this.f2694a = dexLoader;
    }

    /* renamed from: a */
    public Object mo52493a(Context context) {
        DexLoader dexLoader = this.f2694a;
        return dexLoader.newInstance("com.tencent.tbs.player.TbsPlayerProxy", new Class[]{Context.class, DexClassLoader.class}, context, dexLoader.getClassLoader());
    }

    /* renamed from: a */
    public void mo52494a(Object obj) {
        this.f2694a.invokeMethod(obj, "com.tencent.tbs.player.TbsPlayerProxy", "onUserStateChanged", new Class[0], new Object[0]);
    }

    /* renamed from: a */
    public void mo52495a(Object obj, Activity activity, int i) {
        this.f2694a.invokeMethod(obj, "com.tencent.tbs.player.TbsPlayerProxy", "onActivity", new Class[]{Activity.class, Integer.TYPE}, activity, Integer.valueOf(i));
    }

    /* renamed from: a */
    public boolean mo52496a(Object obj, Bundle bundle, FrameLayout frameLayout, Object obj2) {
        Object obj3;
        DexLoader dexLoader = this.f2694a;
        if (obj2 != null) {
            obj3 = dexLoader.invokeMethod(obj, "com.tencent.tbs.player.TbsPlayerProxy", "play", new Class[]{Bundle.class, FrameLayout.class, Object.class}, bundle, frameLayout, obj2);
        } else {
            obj3 = dexLoader.invokeMethod(obj, "com.tencent.tbs.player.TbsPlayerProxy", "play", new Class[]{Bundle.class, FrameLayout.class}, bundle, frameLayout);
        }
        if (obj3 instanceof Boolean) {
            return ((Boolean) obj3).booleanValue();
        }
        return false;
    }
}
