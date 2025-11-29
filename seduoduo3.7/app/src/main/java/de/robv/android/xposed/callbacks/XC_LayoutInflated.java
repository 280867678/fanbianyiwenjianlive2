package de.robv.android.xposed.callbacks;

import de.robv.android.xposed.callbacks.XCallback;

/* loaded from: classes2.dex */
public abstract class XC_LayoutInflated extends XCallback {

    /* loaded from: classes2.dex */
    public static final class LayoutInflatedParam extends XCallback.Param {
    }

    /* loaded from: classes2.dex */
    public class Unhook implements IXUnhook<XC_LayoutInflated> {
    }

    /* renamed from: a */
    public abstract void m6068a(LayoutInflatedParam layoutInflatedParam) throws Throwable;

    @Override // de.robv.android.xposed.callbacks.XCallback
    public void call(XCallback.Param param) throws Throwable {
        if (param instanceof LayoutInflatedParam) {
            m6068a((LayoutInflatedParam) param);
        }
    }
}
