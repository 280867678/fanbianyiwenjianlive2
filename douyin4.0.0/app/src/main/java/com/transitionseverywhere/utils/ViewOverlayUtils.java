package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;

/* renamed from: com.transitionseverywhere.utils.m */
/* loaded from: classes2.dex */
public class ViewOverlayUtils {

    /* renamed from: a */
    private static final C6910a f34782a;

    /* compiled from: ViewOverlayUtils.java */
    /* renamed from: com.transitionseverywhere.utils.m$a */
    /* loaded from: classes2.dex */
    static class C6910a {
        C6910a() {
        }

        /* renamed from: a */
        public void mo4414a(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.m4486a(viewGroup).m4488a(drawable);
        }

        /* renamed from: b */
        public void mo4413b(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.m4486a(viewGroup).m4485b(drawable);
        }
    }

    /* compiled from: ViewOverlayUtils.java */
    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.m$b */
    /* loaded from: classes2.dex */
    static class C6911b extends C6910a {
        C6911b() {
        }

        @Override // com.transitionseverywhere.utils.ViewOverlayUtils.C6910a
        /* renamed from: a */
        public void mo4414a(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().add(drawable);
        }

        @Override // com.transitionseverywhere.utils.ViewOverlayUtils.C6910a
        /* renamed from: b */
        public void mo4413b(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().remove(drawable);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f34782a = new C6911b();
        } else {
            f34782a = new C6910a();
        }
    }

    /* renamed from: a */
    public static void m4416a(ViewGroup viewGroup, Drawable drawable) {
        f34782a.mo4414a(viewGroup, drawable);
    }

    /* renamed from: b */
    public static void m4415b(ViewGroup viewGroup, Drawable drawable) {
        f34782a.mo4413b(viewGroup, drawable);
    }
}
