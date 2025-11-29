package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;

/* renamed from: com.transitionseverywhere.utils.m */
/* loaded from: classes2.dex */
public class ViewOverlayUtils {

    /* renamed from: a */
    private static final C5838a f31149a;

    /* compiled from: ViewOverlayUtils.java */
    /* renamed from: com.transitionseverywhere.utils.m$a */
    /* loaded from: classes2.dex */
    static class C5838a {
        C5838a() {
        }

        /* renamed from: a */
        public void mo4498a(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.m4570a(viewGroup).m4572a(drawable);
        }

        /* renamed from: b */
        public void mo4497b(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.m4570a(viewGroup).m4569b(drawable);
        }
    }

    /* compiled from: ViewOverlayUtils.java */
    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.m$b */
    /* loaded from: classes2.dex */
    static class C5839b extends C5838a {
        C5839b() {
        }

        @Override // com.transitionseverywhere.utils.ViewOverlayUtils.C5838a
        /* renamed from: a */
        public void mo4498a(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().add(drawable);
        }

        @Override // com.transitionseverywhere.utils.ViewOverlayUtils.C5838a
        /* renamed from: b */
        public void mo4497b(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().remove(drawable);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f31149a = new C5839b();
        } else {
            f31149a = new C5838a();
        }
    }

    /* renamed from: a */
    public static void m4500a(ViewGroup viewGroup, Drawable drawable) {
        f31149a.mo4498a(viewGroup, drawable);
    }

    /* renamed from: b */
    public static void m4499b(ViewGroup viewGroup, Drawable drawable) {
        f31149a.mo4497b(viewGroup, drawable);
    }
}
