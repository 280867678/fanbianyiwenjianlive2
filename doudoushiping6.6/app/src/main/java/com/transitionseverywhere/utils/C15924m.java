package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;

/* renamed from: com.transitionseverywhere.utils.m */
/* loaded from: classes5.dex */
public class C15924m {

    /* renamed from: a */
    private static final C15925a f49453a;

    /* renamed from: com.transitionseverywhere.utils.m$a */
    /* loaded from: classes5.dex */
    static class C15925a {
        C15925a() {
        }

        /* renamed from: a */
        public void mo24816a(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.m24888a(viewGroup).m24890a(drawable);
        }

        /* renamed from: b */
        public void mo24815b(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.m24888a(viewGroup).m24887b(drawable);
        }
    }

    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.m$b */
    /* loaded from: classes5.dex */
    static class C15926b extends C15925a {
        C15926b() {
        }

        @Override // com.transitionseverywhere.utils.C15924m.C15925a
        /* renamed from: a */
        public void mo24816a(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().add(drawable);
        }

        @Override // com.transitionseverywhere.utils.C15924m.C15925a
        /* renamed from: b */
        public void mo24815b(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().remove(drawable);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f49453a = new C15926b();
        } else {
            f49453a = new C15925a();
        }
    }

    /* renamed from: a */
    public static void m24818a(ViewGroup viewGroup, Drawable drawable) {
        f49453a.mo24816a(viewGroup, drawable);
    }

    /* renamed from: b */
    public static void m24817b(ViewGroup viewGroup, Drawable drawable) {
        f49453a.mo24815b(viewGroup, drawable);
    }
}
