package com;

import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: ۢۖۖۖۖۢۖۢۢۖۖۢۖۖۢۢۖۖۖۢۖۢۢۖۖۖۖۢۖۖ */
/* renamed from: com.jh */
/* loaded from: classes6.dex */
public class C7958jh {

    /* renamed from: b */
    public static final C7958jh f26013b = new C7958jh(1, null);

    /* renamed from: c */
    public static final C7958jh f26014c = new C7958jh(2, null);

    /* renamed from: a */
    public final Object f26015a;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
        new C7958jh(4, null);
        new C7958jh(8, null);
        new C7958jh(16, null);
        new C7958jh(32, null);
        new C7958jh(64, null);
        new C7958jh(128, null);
        new C7958jh(256, null);
        new C7958jh(512, null);
        new C7958jh(1024, null);
        new C7958jh(2048, null);
        new C7958jh(4096, null);
        new C7958jh(8192, null);
        new C7958jh(16384, null);
        new C7958jh(32768, null);
        new C7958jh(65536, null);
        new C7958jh(131072, null);
        new C7958jh(262144, null);
        new C7958jh(524288, null);
        new C7958jh(1048576, null);
        new C7958jh(2097152, null);
        new C7958jh(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null);
        new C7958jh(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null);
        new C7958jh(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null);
        new C7958jh(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null);
        new C7958jh(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null);
        new C7958jh(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null);
        new C7958jh(Build.VERSION.SDK_INT >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null);
        new C7958jh(Build.VERSION.SDK_INT >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null);
        new C7958jh(Build.VERSION.SDK_INT >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null);
        new C7958jh(Build.VERSION.SDK_INT >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null);
        if (Build.VERSION.SDK_INT >= 28) {
            accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
        }
        new C7958jh(accessibilityAction);
    }

    public C7958jh(int i, CharSequence charSequence) {
        this.f26015a = Build.VERSION.SDK_INT >= 21 ? new AccessibilityNodeInfo.AccessibilityAction(i, charSequence) : null;
    }

    public C7958jh(Object obj) {
        this.f26015a = obj;
    }
}
