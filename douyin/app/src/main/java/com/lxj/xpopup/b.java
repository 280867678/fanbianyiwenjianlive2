package com.lxj.xpopup;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.core.PositionPopupView;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.lxj.xpopup.d.c;
import com.lxj.xpopup.d.e;
import com.lxj.xpopup.d.f;
import com.lxj.xpopup.d.g;
import com.lxj.xpopup.d.h;
import com.lxj.xpopup.d.j;
import com.lxj.xpopup.d.k;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.enums.PopupType;
import com.lxj.xpopup.impl.AttachListPopupView;
import com.lxj.xpopup.impl.BottomListPopupView;
import com.lxj.xpopup.impl.CenterListPopupView;
import com.lxj.xpopup.impl.ConfirmPopupView;
import com.lxj.xpopup.impl.InputConfirmPopupView;
import com.lxj.xpopup.impl.LoadingPopupView;
import java.util.List;

/* compiled from: XPopup.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static int f8055a = Color.parseColor("#121212");

    /* renamed from: b  reason: collision with root package name */
    private static int f8056b = 360;

    /* renamed from: c  reason: collision with root package name */
    public static int f8057c = Color.parseColor("#55000000");

    /* renamed from: d  reason: collision with root package name */
    private static int f8058d = Color.parseColor("#9F000000");

    /* compiled from: XPopup.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final com.lxj.xpopup.core.a f8059a = new com.lxj.xpopup.core.a();

        /* renamed from: b  reason: collision with root package name */
        private Context f8060b;

        /* compiled from: XPopup.java */
        /* renamed from: com.lxj.xpopup.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class View$OnTouchListenerC0271a implements View.OnTouchListener {
            View$OnTouchListenerC0271a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (a.this.f8059a.j != null && motionEvent.getAction() != 0) {
                    return false;
                }
                a.this.f8059a.j = new PointF(motionEvent.getRawX(), motionEvent.getRawY());
                return false;
            }
        }

        public a(Context context) {
            this.f8060b = context;
        }

        public a b(View view) {
            com.lxj.xpopup.core.a aVar = this.f8059a;
            aVar.g = view;
            aVar.g.setOnTouchListener(new View$OnTouchListenerC0271a());
            return this;
        }

        public a c(Boolean bool) {
            this.f8059a.f8082b = bool;
            return this;
        }

        public a d(Boolean bool) {
            this.f8059a.f8083c = bool;
            return this;
        }

        public a e(Boolean bool) {
            this.f8059a.e = bool;
            return this;
        }

        public a f(Boolean bool) {
            this.f8059a.p = bool;
            return this;
        }

        public a a(PopupType popupType) {
            this.f8059a.f8081a = popupType;
            return this;
        }

        public a c(boolean z) {
            this.f8059a.r = Boolean.valueOf(z);
            return this;
        }

        public a d(int i) {
            this.f8059a.t = i;
            return this;
        }

        public a e(boolean z) {
            this.f8059a.w = z;
            return this;
        }

        public a a(Boolean bool) {
            this.f8059a.f8084d = bool;
            return this;
        }

        public a b(int i) {
            this.f8059a.k = i;
            return this;
        }

        public a c(int i) {
            this.f8059a.s = i;
            return this;
        }

        public a d(boolean z) {
            this.f8059a.v = z;
            return this;
        }

        public a a(View view) {
            this.f8059a.f = view;
            return this;
        }

        public a b(Boolean bool) {
            this.f8059a.m = bool;
            return this;
        }

        public a a(PopupAnimation popupAnimation) {
            this.f8059a.h = popupAnimation;
            return this;
        }

        public a b(boolean z) {
            this.f8059a.u = Boolean.valueOf(z);
            return this;
        }

        public a a(com.lxj.xpopup.c.b bVar) {
            this.f8059a.i = bVar;
            return this;
        }

        public CenterListPopupView b(String str, String[] strArr, int[] iArr, int i, g gVar) {
            a(PopupType.Center);
            CenterListPopupView a2 = new CenterListPopupView(this.f8060b).a(str, strArr, iArr).c(i).a(gVar);
            a2.o0 = this.f8059a;
            return a2;
        }

        public a a(int i) {
            this.f8059a.l = i;
            return this;
        }

        public a a(PopupPosition popupPosition) {
            this.f8059a.q = popupPosition;
            return this;
        }

        public a a(boolean z) {
            this.f8059a.x = z;
            return this;
        }

        public a a(j jVar) {
            this.f8059a.n = jVar;
            return this;
        }

        public ConfirmPopupView a(String str, String str2, String str3, String str4, c cVar, com.lxj.xpopup.d.a aVar, boolean z) {
            a(PopupType.Center);
            ConfirmPopupView confirmPopupView = new ConfirmPopupView(this.f8060b);
            confirmPopupView.a(str, str2, null);
            confirmPopupView.a(str3);
            confirmPopupView.b(str4);
            confirmPopupView.a(cVar, aVar);
            if (z) {
                confirmPopupView.v();
            }
            confirmPopupView.o0 = this.f8059a;
            return confirmPopupView;
        }

        public CenterListPopupView b(String str, String[] strArr, g gVar) {
            return b(str, strArr, null, -1, gVar);
        }

        public CenterListPopupView b(String str, String[] strArr, int[] iArr, g gVar) {
            return b(str, strArr, iArr, -1, gVar);
        }

        public ConfirmPopupView a(String str, String str2, c cVar, com.lxj.xpopup.d.a aVar) {
            return a(str, str2, null, null, cVar, aVar, false);
        }

        public ConfirmPopupView a(String str, String str2, c cVar) {
            return a(str, str2, null, null, cVar, null, false);
        }

        public InputConfirmPopupView a(String str, String str2, String str3, String str4, e eVar, com.lxj.xpopup.d.a aVar) {
            a(PopupType.Center);
            InputConfirmPopupView inputConfirmPopupView = new InputConfirmPopupView(this.f8060b);
            inputConfirmPopupView.a(str, str2, str4);
            inputConfirmPopupView.S0 = str3;
            inputConfirmPopupView.a(eVar, aVar);
            inputConfirmPopupView.o0 = this.f8059a;
            return inputConfirmPopupView;
        }

        public InputConfirmPopupView a(String str, String str2, String str3, String str4, e eVar) {
            return a(str, str2, str3, str4, eVar, (com.lxj.xpopup.d.a) null);
        }

        public InputConfirmPopupView a(String str, String str2, String str3, e eVar) {
            return a(str, str2, (String) null, str3, eVar, (com.lxj.xpopup.d.a) null);
        }

        public InputConfirmPopupView a(String str, String str2, e eVar) {
            return a(str, str2, (String) null, (String) null, eVar, (com.lxj.xpopup.d.a) null);
        }

        public LoadingPopupView a(String str) {
            a(PopupType.Center);
            LoadingPopupView a2 = new LoadingPopupView(this.f8060b).a(str);
            a2.o0 = this.f8059a;
            return a2;
        }

        public LoadingPopupView a() {
            return a((String) null);
        }

        public BottomListPopupView a(String str, String[] strArr, int[] iArr, int i, boolean z, g gVar) {
            a(PopupType.Bottom);
            BottomListPopupView a2 = new BottomListPopupView(this.f8060b).a(str, strArr, iArr).c(i).a(gVar);
            a2.o0 = this.f8059a;
            return a2;
        }

        public BottomListPopupView a(String str, String[] strArr, g gVar) {
            return a(str, strArr, (int[]) null, -1, true, gVar);
        }

        public BottomListPopupView a(String str, String[] strArr, int[] iArr, g gVar) {
            return a(str, strArr, iArr, -1, true, gVar);
        }

        public BottomListPopupView a(String str, String[] strArr, int[] iArr, int i, g gVar) {
            return a(str, strArr, iArr, i, true, gVar);
        }

        public BottomListPopupView a(String str, String[] strArr, int[] iArr, boolean z, g gVar) {
            return a(str, strArr, iArr, -1, z, gVar);
        }

        public AttachListPopupView a(String[] strArr, int[] iArr, int i, int i2, g gVar) {
            a(PopupType.AttachView);
            AttachListPopupView a2 = new AttachListPopupView(this.f8060b).a(strArr, iArr).a(i, i2).a(gVar);
            a2.o0 = this.f8059a;
            return a2;
        }

        public AttachListPopupView a(String[] strArr, int[] iArr, g gVar) {
            return a(strArr, iArr, 0, 0, gVar);
        }

        public ImageViewerPopupView a(ImageView imageView, Object obj, k kVar) {
            a(PopupType.ImageViewer);
            ImageViewerPopupView a2 = new ImageViewerPopupView(this.f8060b).a(imageView, obj).a(kVar);
            a2.o0 = this.f8059a;
            return a2;
        }

        public ImageViewerPopupView a(ImageView imageView, Object obj, boolean z, int i, int i2, int i3, boolean z2, k kVar) {
            a(PopupType.ImageViewer);
            ImageViewerPopupView a2 = new ImageViewerPopupView(this.f8060b).a(imageView, obj).d(z).setPlaceholderColor(i).setPlaceholderStrokeColor(i2).setPlaceholderRadius(i3).g(z2).a(kVar);
            a2.o0 = this.f8059a;
            return a2;
        }

        public ImageViewerPopupView a(ImageView imageView, int i, List<Object> list, h hVar, k kVar) {
            return a(imageView, i, list, false, false, -1, -1, -1, true, hVar, kVar);
        }

        public ImageViewerPopupView a(ImageView imageView, int i, List<Object> list, boolean z, boolean z2, int i2, int i3, int i4, boolean z3, h hVar, k kVar) {
            a(PopupType.ImageViewer);
            ImageViewerPopupView a2 = new ImageViewerPopupView(this.f8060b).a(imageView, i).a(list).d(z).f(z2).setPlaceholderColor(i2).setPlaceholderStrokeColor(i3).setPlaceholderRadius(i4).g(z3).setSrcViewUpdateListener(hVar).a(kVar);
            a2.o0 = this.f8059a;
            return a2;
        }

        public ImageViewerPopupView a(ImageView imageView, int i, List<Object> list) {
            a(PopupType.ImageViewer);
            ImageViewerPopupView srcViewUpdateListener = new ImageViewerPopupView(this.f8060b).a(imageView, i).a(list).d(false).f(false).setPlaceholderColor(-1).setPlaceholderStrokeColor(-1).setPlaceholderRadius(-1).g(false).setSrcViewUpdateListener(null);
            srcViewUpdateListener.o0 = this.f8059a;
            return srcViewUpdateListener;
        }

        public PrivatePhotoPopupView a(ImageView imageView, int i, f fVar, PhotosInfoModel photosInfoModel) {
            a(PopupType.ImageViewer);
            PrivatePhotoPopupView a2 = new PrivatePhotoPopupView(this.f8060b).a(imageView, i).a(photosInfoModel).e(false).g(false).setPlaceholderColor(-1).setPlaceholderStrokeColor(-1).setPlaceholderRadius(-1).h(false).a(fVar);
            a2.o0 = this.f8059a;
            return a2;
        }

        public BasePopupView a(BasePopupView basePopupView) {
            if (basePopupView instanceof CenterPopupView) {
                a(PopupType.Center);
            } else if (basePopupView instanceof BottomPopupView) {
                a(PopupType.Bottom);
            } else if (basePopupView instanceof AttachPopupView) {
                a(PopupType.AttachView);
            } else if (basePopupView instanceof ImageViewerPopupView) {
                a(PopupType.ImageViewer);
            } else if (basePopupView instanceof PositionPopupView) {
                a(PopupType.Position);
            }
            basePopupView.o0 = this.f8059a;
            return basePopupView;
        }
    }

    public static void a(int i) {
        if (i >= 0) {
            f8056b = i;
        }
    }

    public static void b(int i) {
        f8055a = i;
    }

    public static void c(int i) {
        f8058d = i;
    }

    public static int a() {
        return f8056b;
    }

    public static int b() {
        return f8055a;
    }

    public static int c() {
        return f8058d;
    }
}
