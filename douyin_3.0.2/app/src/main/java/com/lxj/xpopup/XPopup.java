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
import com.lxj.xpopup.core.PopupInfo;
import com.lxj.xpopup.core.PositionPopupView;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.enums.PopupType;
import com.lxj.xpopup.impl.AttachListPopupView;
import com.lxj.xpopup.impl.BottomListPopupView;
import com.lxj.xpopup.impl.CenterListPopupView;
import com.lxj.xpopup.impl.ConfirmPopupView;
import com.lxj.xpopup.impl.InputConfirmPopupView;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.lxj.xpopup.p251a.PopupAnimator;
import com.lxj.xpopup.p252b.OnCancelListener;
import com.lxj.xpopup.p252b.OnConfirmListener;
import com.lxj.xpopup.p252b.OnInputConfirmListener;
import com.lxj.xpopup.p252b.OnPrivateOptionListener;
import com.lxj.xpopup.p252b.OnSelectListener;
import com.lxj.xpopup.p252b.OnSrcViewUpdateListener;
import com.lxj.xpopup.p252b.XPopupCallback;
import com.lxj.xpopup.p252b.XPopupImageLoader;
import java.util.List;

/* renamed from: com.lxj.xpopup.b */
/* loaded from: classes2.dex */
public class XPopup {

    /* renamed from: b */
    private static int f25604b = Color.parseColor("#121212");

    /* renamed from: c */
    private static int f25605c = 360;

    /* renamed from: a */
    public static int f25603a = Color.parseColor("#55000000");

    /* renamed from: d */
    private static int f25606d = Color.parseColor("#9F000000");

    private XPopup() {
    }

    /* renamed from: a */
    public static void m10785a(int i) {
        f25606d = i;
    }

    /* renamed from: a */
    public static int m10786a() {
        return f25606d;
    }

    /* renamed from: b */
    public static void m10783b(int i) {
        f25604b = i;
    }

    /* renamed from: b */
    public static int m10784b() {
        return f25604b;
    }

    /* renamed from: c */
    public static void m10781c(int i) {
        if (i >= 0) {
            f25605c = i;
        }
    }

    /* renamed from: c */
    public static int m10782c() {
        return f25605c;
    }

    /* compiled from: XPopup.java */
    /* renamed from: com.lxj.xpopup.b$a */
    /* loaded from: classes2.dex */
    public static class C4511a {

        /* renamed from: a */
        private final PopupInfo f25607a = new PopupInfo();

        /* renamed from: b */
        private Context f25608b;

        public C4511a(Context context) {
            this.f25608b = context;
        }

        /* renamed from: a */
        public C4511a m10764a(PopupType popupType) {
            this.f25607a.f25783a = popupType;
            return this;
        }

        /* renamed from: a */
        public C4511a m10763a(Boolean bool) {
            this.f25607a.f25784b = bool;
            return this;
        }

        /* renamed from: b */
        public C4511a m10744b(Boolean bool) {
            this.f25607a.f25785c = bool;
            return this;
        }

        /* renamed from: c */
        public C4511a m10738c(Boolean bool) {
            this.f25607a.f25786d = bool;
            return this;
        }

        /* renamed from: d */
        public C4511a m10735d(Boolean bool) {
            this.f25607a.f25787e = bool;
            return this;
        }

        /* renamed from: a */
        public C4511a m10777a(View view) {
            this.f25607a.f25788f = view;
            return this;
        }

        /* renamed from: b */
        public C4511a m10745b(View view) {
            PopupInfo aVar = this.f25607a;
            aVar.f25789g = view;
            aVar.f25789g.setOnTouchListener(new View.OnTouchListener() { // from class: com.lxj.xpopup.b.a.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (C4511a.this.f25607a.f25792j != null && motionEvent.getAction() != 0) {
                        return false;
                    }
                    C4511a.this.f25607a.f25792j = new PointF(motionEvent.getRawX(), motionEvent.getRawY());
                    return false;
                }
            });
            return this;
        }

        /* renamed from: a */
        public C4511a m10766a(PopupAnimation popupAnimation) {
            this.f25607a.f25790h = popupAnimation;
            return this;
        }

        /* renamed from: a */
        public C4511a m10770a(PopupAnimator bVar) {
            this.f25607a.f25791i = bVar;
            return this;
        }

        /* renamed from: a */
        public C4511a m10778a(int i) {
            this.f25607a.f25793k = i;
            return this;
        }

        /* renamed from: b */
        public C4511a m10746b(int i) {
            this.f25607a.f25794l = i;
            return this;
        }

        /* renamed from: e */
        public C4511a m10733e(Boolean bool) {
            this.f25607a.f25795m = bool;
            return this;
        }

        /* renamed from: f */
        public C4511a m10731f(Boolean bool) {
            this.f25607a.f25798p = bool;
            return this;
        }

        /* renamed from: a */
        public C4511a m10765a(PopupPosition popupPosition) {
            this.f25607a.f25799q = popupPosition;
            return this;
        }

        /* renamed from: a */
        public C4511a m10749a(boolean z) {
            this.f25607a.f25800r = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: c */
        public C4511a m10739c(int i) {
            this.f25607a.f25801s = i;
            return this;
        }

        /* renamed from: d */
        public C4511a m10736d(int i) {
            this.f25607a.f25802t = i;
            return this;
        }

        /* renamed from: b */
        public C4511a m10740b(boolean z) {
            this.f25607a.f25803u = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: c */
        public C4511a m10737c(boolean z) {
            this.f25607a.f25804v = z;
            return this;
        }

        /* renamed from: d */
        public C4511a m10734d(boolean z) {
            this.f25607a.f25805w = z;
            return this;
        }

        /* renamed from: e */
        public C4511a m10732e(boolean z) {
            this.f25607a.f25806x = z;
            return this;
        }

        /* renamed from: a */
        public C4511a m10768a(XPopupCallback jVar) {
            this.f25607a.f25796n = jVar;
            return this;
        }

        /* renamed from: a */
        public ConfirmPopupView m10757a(String str, String str2, String str3, String str4, OnConfirmListener cVar, OnCancelListener aVar, boolean z) {
            m10764a(PopupType.Center);
            ConfirmPopupView confirmPopupView = new ConfirmPopupView(this.f25608b);
            confirmPopupView.m10552a(str, str2, null);
            confirmPopupView.m10553a(str3);
            confirmPopupView.m10550b(str4);
            confirmPopupView.m10554a(cVar, aVar);
            if (z) {
                confirmPopupView.m10549c();
            }
            confirmPopupView.f25667k = this.f25607a;
            return confirmPopupView;
        }

        /* renamed from: a */
        public ConfirmPopupView m10760a(String str, String str2, OnConfirmListener cVar, OnCancelListener aVar) {
            return m10757a(str, str2, null, null, cVar, aVar, false);
        }

        /* renamed from: a */
        public ConfirmPopupView m10761a(String str, String str2, OnConfirmListener cVar) {
            return m10757a(str, str2, null, null, cVar, null, false);
        }

        /* renamed from: a */
        public InputConfirmPopupView m10755a(String str, String str2, String str3, String str4, OnInputConfirmListener eVar, OnCancelListener aVar) {
            m10764a(PopupType.Center);
            InputConfirmPopupView inputConfirmPopupView = new InputConfirmPopupView(this.f25608b);
            inputConfirmPopupView.m10552a(str, str2, str4);
            inputConfirmPopupView.f25860v = str3;
            inputConfirmPopupView.m10546a(eVar, aVar);
            inputConfirmPopupView.f25667k = this.f25607a;
            return inputConfirmPopupView;
        }

        /* renamed from: a */
        public InputConfirmPopupView m10756a(String str, String str2, String str3, String str4, OnInputConfirmListener eVar) {
            return m10755a(str, str2, str3, str4, eVar, (OnCancelListener) null);
        }

        /* renamed from: a */
        public InputConfirmPopupView m10758a(String str, String str2, String str3, OnInputConfirmListener eVar) {
            return m10755a(str, str2, (String) null, str3, eVar, (OnCancelListener) null);
        }

        /* renamed from: a */
        public InputConfirmPopupView m10759a(String str, String str2, OnInputConfirmListener eVar) {
            return m10755a(str, str2, (String) null, (String) null, eVar, (OnCancelListener) null);
        }

        /* renamed from: a */
        public CenterListPopupView m10753a(String str, String[] strArr, int[] iArr, int i, OnSelectListener gVar) {
            m10764a(PopupType.Center);
            CenterListPopupView a = new CenterListPopupView(this.f25608b).m10560a(str, strArr, iArr).m10558c(i).m10562a(gVar);
            a.f25667k = this.f25607a;
            return a;
        }

        /* renamed from: a */
        public CenterListPopupView m10754a(String str, String[] strArr, OnSelectListener gVar) {
            return m10753a(str, strArr, (int[]) null, -1, gVar);
        }

        /* renamed from: a */
        public CenterListPopupView m10751a(String str, String[] strArr, int[] iArr, OnSelectListener gVar) {
            return m10753a(str, strArr, iArr, -1, gVar);
        }

        /* renamed from: a */
        public LoadingPopupView m10762a(String str) {
            m10764a(PopupType.Center);
            LoadingPopupView a = new LoadingPopupView(this.f25608b).m10542a(str);
            a.f25667k = this.f25607a;
            return a;
        }

        /* renamed from: a */
        public LoadingPopupView m10780a() {
            return m10762a((String) null);
        }

        /* renamed from: a */
        public BottomListPopupView m10752a(String str, String[] strArr, int[] iArr, int i, boolean z, OnSelectListener gVar) {
            m10764a(PopupType.Bottom);
            BottomListPopupView a = new BottomListPopupView(this.f25608b).m10567a(str, strArr, iArr).m10565c(i).m10569a(gVar);
            a.f25667k = this.f25607a;
            return a;
        }

        /* renamed from: b */
        public BottomListPopupView m10743b(String str, String[] strArr, OnSelectListener gVar) {
            return m10752a(str, strArr, (int[]) null, -1, true, gVar);
        }

        /* renamed from: b */
        public BottomListPopupView m10741b(String str, String[] strArr, int[] iArr, OnSelectListener gVar) {
            return m10752a(str, strArr, iArr, -1, true, gVar);
        }

        /* renamed from: b */
        public BottomListPopupView m10742b(String str, String[] strArr, int[] iArr, int i, OnSelectListener gVar) {
            return m10752a(str, strArr, iArr, i, true, gVar);
        }

        /* renamed from: a */
        public BottomListPopupView m10750a(String str, String[] strArr, int[] iArr, boolean z, OnSelectListener gVar) {
            return m10752a(str, strArr, iArr, -1, z, gVar);
        }

        /* renamed from: a */
        public AttachListPopupView m10748a(String[] strArr, int[] iArr, int i, int i2, OnSelectListener gVar) {
            m10764a(PopupType.AttachView);
            AttachListPopupView a = new AttachListPopupView(this.f25608b).m10573a(strArr, iArr).m10576a(i, i2).m10575a(gVar);
            a.f25667k = this.f25607a;
            return a;
        }

        /* renamed from: a */
        public AttachListPopupView m10747a(String[] strArr, int[] iArr, OnSelectListener gVar) {
            return m10748a(strArr, iArr, 0, 0, gVar);
        }

        /* renamed from: a */
        public ImageViewerPopupView m10772a(ImageView imageView, Object obj, XPopupImageLoader kVar) {
            m10764a(PopupType.ImageViewer);
            ImageViewerPopupView a = new ImageViewerPopupView(this.f25608b).m10638a(imageView, obj).m10636a(kVar);
            a.f25667k = this.f25607a;
            return a;
        }

        /* renamed from: a */
        public ImageViewerPopupView m10771a(ImageView imageView, Object obj, boolean z, int i, int i2, int i3, boolean z2, XPopupImageLoader kVar) {
            m10764a(PopupType.ImageViewer);
            ImageViewerPopupView a = new ImageViewerPopupView(this.f25608b).m10638a(imageView, obj).m10623f(z).m10641a(i).m10629c(i2).m10632b(i3).m10624e(z2).m10636a(kVar);
            a.f25667k = this.f25607a;
            return a;
        }

        /* renamed from: a */
        public ImageViewerPopupView m10774a(ImageView imageView, int i, List<Object> list, OnSrcViewUpdateListener hVar, XPopupImageLoader kVar) {
            return m10773a(imageView, i, list, false, false, -1, -1, -1, true, hVar, kVar);
        }

        /* renamed from: a */
        public ImageViewerPopupView m10773a(ImageView imageView, int i, List<Object> list, boolean z, boolean z2, int i2, int i3, int i4, boolean z3, OnSrcViewUpdateListener hVar, XPopupImageLoader kVar) {
            m10764a(PopupType.ImageViewer);
            ImageViewerPopupView a = new ImageViewerPopupView(this.f25608b).m10639a(imageView, i).m10633a(list).m10623f(z).m10627c(z2).m10641a(i2).m10629c(i3).m10632b(i4).m10624e(z3).m10637a(hVar).m10636a(kVar);
            a.f25667k = this.f25607a;
            return a;
        }

        /* renamed from: a */
        public ImageViewerPopupView m10775a(ImageView imageView, int i, List<Object> list) {
            m10764a(PopupType.ImageViewer);
            ImageViewerPopupView a = new ImageViewerPopupView(this.f25608b).m10639a(imageView, i).m10633a(list).m10623f(false).m10627c(false).m10641a(-1).m10629c(-1).m10632b(-1).m10624e(false).m10637a((OnSrcViewUpdateListener) null);
            a.f25667k = this.f25607a;
            return a;
        }

        /* renamed from: a */
        public PrivatePhotoPopupView m10776a(ImageView imageView, int i, OnPrivateOptionListener fVar, PhotosInfoModel photosInfoModel) {
            m10764a(PopupType.ImageViewer);
            PrivatePhotoPopupView a = new PrivatePhotoPopupView(this.f25608b).m10614a(imageView, i).m10613a(photosInfoModel).m10595f(false).m10601c(false).m10606b(-1).m10600d(-1).m10603c(-1).m10596e(false).m10612a(fVar);
            a.f25667k = this.f25607a;
            return a;
        }

        /* renamed from: a */
        public BasePopupView m10767a(BasePopupView basePopupView) {
            if (basePopupView instanceof CenterPopupView) {
                m10764a(PopupType.Center);
            } else if (basePopupView instanceof BottomPopupView) {
                m10764a(PopupType.Bottom);
            } else if (basePopupView instanceof AttachPopupView) {
                m10764a(PopupType.AttachView);
            } else if (basePopupView instanceof ImageViewerPopupView) {
                m10764a(PopupType.ImageViewer);
            } else if (basePopupView instanceof PositionPopupView) {
                m10764a(PopupType.Position);
            }
            basePopupView.f25667k = this.f25607a;
            return basePopupView;
        }
    }
}
