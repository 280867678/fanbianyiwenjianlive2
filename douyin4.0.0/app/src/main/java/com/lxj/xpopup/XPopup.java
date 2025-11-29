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
import com.lxj.xpopup.p275a.PopupAnimator;
import com.lxj.xpopup.p276b.OnCancelListener;
import com.lxj.xpopup.p276b.OnConfirmListener;
import com.lxj.xpopup.p276b.OnInputConfirmListener;
import com.lxj.xpopup.p276b.OnPrivateOptionListener;
import com.lxj.xpopup.p276b.OnSelectListener;
import com.lxj.xpopup.p276b.OnSrcViewUpdateListener;
import com.lxj.xpopup.p276b.XPopupCallback;
import com.lxj.xpopup.p276b.XPopupImageLoader;
import java.util.List;

/* renamed from: com.lxj.xpopup.b */
/* loaded from: classes2.dex */
public class XPopup {

    /* renamed from: b */
    private static int f27788b = Color.parseColor("#121212");

    /* renamed from: c */
    private static int f27789c = 360;

    /* renamed from: a */
    public static int f27787a = Color.parseColor("#55000000");

    /* renamed from: d */
    private static int f27790d = Color.parseColor("#9F000000");

    /* renamed from: a */
    public static void m13187a(int i) {
        f27790d = i;
    }

    /* renamed from: a */
    public static int m13188a() {
        return f27790d;
    }

    /* renamed from: b */
    public static void m13185b(int i) {
        f27788b = i;
    }

    /* renamed from: b */
    public static int m13186b() {
        return f27788b;
    }

    /* renamed from: c */
    public static void m13183c(int i) {
        if (i >= 0) {
            f27789c = i;
        }
    }

    /* renamed from: c */
    public static int m13184c() {
        return f27789c;
    }

    /* compiled from: XPopup.java */
    /* renamed from: com.lxj.xpopup.b$a */
    /* loaded from: classes2.dex */
    public static class C4900a {

        /* renamed from: a */
        private final PopupInfo f27791a = new PopupInfo();

        /* renamed from: b */
        private Context f27792b;

        public C4900a(Context context) {
            this.f27792b = context;
        }

        /* renamed from: a */
        public C4900a m13166a(PopupType popupType) {
            this.f27791a.f27967a = popupType;
            return this;
        }

        /* renamed from: a */
        public C4900a m13165a(Boolean bool) {
            this.f27791a.f27968b = bool;
            return this;
        }

        /* renamed from: b */
        public C4900a m13146b(Boolean bool) {
            this.f27791a.f27969c = bool;
            return this;
        }

        /* renamed from: c */
        public C4900a m13140c(Boolean bool) {
            this.f27791a.f27970d = bool;
            return this;
        }

        /* renamed from: d */
        public C4900a m13137d(Boolean bool) {
            this.f27791a.f27971e = bool;
            return this;
        }

        /* renamed from: a */
        public C4900a m13179a(View view) {
            this.f27791a.f27972f = view;
            return this;
        }

        /* renamed from: b */
        public C4900a m13147b(View view) {
            PopupInfo aVar = this.f27791a;
            aVar.f27973g = view;
            aVar.f27973g.setOnTouchListener(new View.OnTouchListener() { // from class: com.lxj.xpopup.b.a.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (C4900a.this.f27791a.f27976j != null && motionEvent.getAction() != 0) {
                        return false;
                    }
                    C4900a.this.f27791a.f27976j = new PointF(motionEvent.getRawX(), motionEvent.getRawY());
                    return false;
                }
            });
            return this;
        }

        /* renamed from: a */
        public C4900a m13168a(PopupAnimation popupAnimation) {
            this.f27791a.f27974h = popupAnimation;
            return this;
        }

        /* renamed from: a */
        public C4900a m13172a(PopupAnimator bVar) {
            this.f27791a.f27975i = bVar;
            return this;
        }

        /* renamed from: a */
        public C4900a m13180a(int i) {
            this.f27791a.f27977k = i;
            return this;
        }

        /* renamed from: b */
        public C4900a m13148b(int i) {
            this.f27791a.f27978l = i;
            return this;
        }

        /* renamed from: e */
        public C4900a m13135e(Boolean bool) {
            this.f27791a.f27979m = bool;
            return this;
        }

        /* renamed from: f */
        public C4900a m13133f(Boolean bool) {
            this.f27791a.f27982p = bool;
            return this;
        }

        /* renamed from: a */
        public C4900a m13167a(PopupPosition popupPosition) {
            this.f27791a.f27983q = popupPosition;
            return this;
        }

        /* renamed from: a */
        public C4900a m13151a(boolean z) {
            this.f27791a.f27984r = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: c */
        public C4900a m13141c(int i) {
            this.f27791a.f27985s = i;
            return this;
        }

        /* renamed from: d */
        public C4900a m13138d(int i) {
            this.f27791a.f27986t = i;
            return this;
        }

        /* renamed from: b */
        public C4900a m13142b(boolean z) {
            this.f27791a.f27987u = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: c */
        public C4900a m13139c(boolean z) {
            this.f27791a.f27988v = z;
            return this;
        }

        /* renamed from: d */
        public C4900a m13136d(boolean z) {
            this.f27791a.f27989w = z;
            return this;
        }

        /* renamed from: e */
        public C4900a m13134e(boolean z) {
            this.f27791a.f27990x = z;
            return this;
        }

        /* renamed from: a */
        public C4900a m13170a(XPopupCallback jVar) {
            this.f27791a.f27980n = jVar;
            return this;
        }

        /* renamed from: a */
        public ConfirmPopupView m13159a(String str, String str2, String str3, String str4, OnConfirmListener cVar, OnCancelListener aVar, boolean z) {
            m13166a(PopupType.Center);
            ConfirmPopupView confirmPopupView = new ConfirmPopupView(this.f27792b);
            confirmPopupView.m12964a(str, str2, null);
            confirmPopupView.m12965a(str3);
            confirmPopupView.m12962b(str4);
            confirmPopupView.m12966a(cVar, aVar);
            if (z) {
                confirmPopupView.m12961c();
            }
            confirmPopupView.f27851k = this.f27791a;
            return confirmPopupView;
        }

        /* renamed from: a */
        public ConfirmPopupView m13162a(String str, String str2, OnConfirmListener cVar, OnCancelListener aVar) {
            return m13159a(str, str2, null, null, cVar, aVar, false);
        }

        /* renamed from: a */
        public ConfirmPopupView m13163a(String str, String str2, OnConfirmListener cVar) {
            return m13159a(str, str2, null, null, cVar, null, false);
        }

        /* renamed from: a */
        public InputConfirmPopupView m13157a(String str, String str2, String str3, String str4, OnInputConfirmListener eVar, OnCancelListener aVar) {
            m13166a(PopupType.Center);
            InputConfirmPopupView inputConfirmPopupView = new InputConfirmPopupView(this.f27792b);
            inputConfirmPopupView.m12964a(str, str2, str4);
            inputConfirmPopupView.f28044v = str3;
            inputConfirmPopupView.m12958a(eVar, aVar);
            inputConfirmPopupView.f27851k = this.f27791a;
            return inputConfirmPopupView;
        }

        /* renamed from: a */
        public InputConfirmPopupView m13158a(String str, String str2, String str3, String str4, OnInputConfirmListener eVar) {
            return m13157a(str, str2, str3, str4, eVar, (OnCancelListener) null);
        }

        /* renamed from: a */
        public InputConfirmPopupView m13160a(String str, String str2, String str3, OnInputConfirmListener eVar) {
            return m13157a(str, str2, (String) null, str3, eVar, (OnCancelListener) null);
        }

        /* renamed from: a */
        public InputConfirmPopupView m13161a(String str, String str2, OnInputConfirmListener eVar) {
            return m13157a(str, str2, (String) null, (String) null, eVar, (OnCancelListener) null);
        }

        /* renamed from: a */
        public CenterListPopupView m13155a(String str, String[] strArr, int[] iArr, int i, OnSelectListener gVar) {
            m13166a(PopupType.Center);
            CenterListPopupView a = new CenterListPopupView(this.f27792b).m12972a(str, strArr, iArr).m12970c(i).m12974a(gVar);
            a.f27851k = this.f27791a;
            return a;
        }

        /* renamed from: a */
        public CenterListPopupView m13156a(String str, String[] strArr, OnSelectListener gVar) {
            return m13155a(str, strArr, (int[]) null, -1, gVar);
        }

        /* renamed from: a */
        public CenterListPopupView m13153a(String str, String[] strArr, int[] iArr, OnSelectListener gVar) {
            return m13155a(str, strArr, iArr, -1, gVar);
        }

        /* renamed from: a */
        public LoadingPopupView m13164a(String str) {
            m13166a(PopupType.Center);
            LoadingPopupView a = new LoadingPopupView(this.f27792b).m12954a(str);
            a.f27851k = this.f27791a;
            return a;
        }

        /* renamed from: a */
        public LoadingPopupView m13182a() {
            return m13164a((String) null);
        }

        /* renamed from: a */
        public BottomListPopupView m13154a(String str, String[] strArr, int[] iArr, int i, boolean z, OnSelectListener gVar) {
            m13166a(PopupType.Bottom);
            BottomListPopupView a = new BottomListPopupView(this.f27792b).m12979a(str, strArr, iArr).m12977c(i).m12981a(gVar);
            a.f27851k = this.f27791a;
            return a;
        }

        /* renamed from: b */
        public BottomListPopupView m13145b(String str, String[] strArr, OnSelectListener gVar) {
            return m13154a(str, strArr, (int[]) null, -1, true, gVar);
        }

        /* renamed from: b */
        public BottomListPopupView m13143b(String str, String[] strArr, int[] iArr, OnSelectListener gVar) {
            return m13154a(str, strArr, iArr, -1, true, gVar);
        }

        /* renamed from: b */
        public BottomListPopupView m13144b(String str, String[] strArr, int[] iArr, int i, OnSelectListener gVar) {
            return m13154a(str, strArr, iArr, i, true, gVar);
        }

        /* renamed from: a */
        public BottomListPopupView m13152a(String str, String[] strArr, int[] iArr, boolean z, OnSelectListener gVar) {
            return m13154a(str, strArr, iArr, -1, z, gVar);
        }

        /* renamed from: a */
        public AttachListPopupView m13150a(String[] strArr, int[] iArr, int i, int i2, OnSelectListener gVar) {
            m13166a(PopupType.AttachView);
            AttachListPopupView a = new AttachListPopupView(this.f27792b).m12985a(strArr, iArr).m12988a(i, i2).m12987a(gVar);
            a.f27851k = this.f27791a;
            return a;
        }

        /* renamed from: a */
        public AttachListPopupView m13149a(String[] strArr, int[] iArr, OnSelectListener gVar) {
            return m13150a(strArr, iArr, 0, 0, gVar);
        }

        /* renamed from: a */
        public ImageViewerPopupView m13174a(ImageView imageView, Object obj, XPopupImageLoader kVar) {
            m13166a(PopupType.ImageViewer);
            ImageViewerPopupView a = new ImageViewerPopupView(this.f27792b).m13041a(imageView, obj).m13039a(kVar);
            a.f27851k = this.f27791a;
            return a;
        }

        /* renamed from: a */
        public ImageViewerPopupView m13173a(ImageView imageView, Object obj, boolean z, int i, int i2, int i3, boolean z2, XPopupImageLoader kVar) {
            m13166a(PopupType.ImageViewer);
            ImageViewerPopupView a = new ImageViewerPopupView(this.f27792b).m13041a(imageView, obj).m13026f(z).m13044a(i).m13032c(i2).m13035b(i3).m13027e(z2).m13039a(kVar);
            a.f27851k = this.f27791a;
            return a;
        }

        /* renamed from: a */
        public ImageViewerPopupView m13176a(ImageView imageView, int i, List<Object> list, OnSrcViewUpdateListener hVar, XPopupImageLoader kVar) {
            return m13175a(imageView, i, list, false, false, -1, -1, -1, true, hVar, kVar);
        }

        /* renamed from: a */
        public ImageViewerPopupView m13175a(ImageView imageView, int i, List<Object> list, boolean z, boolean z2, int i2, int i3, int i4, boolean z3, OnSrcViewUpdateListener hVar, XPopupImageLoader kVar) {
            m13166a(PopupType.ImageViewer);
            ImageViewerPopupView a = new ImageViewerPopupView(this.f27792b).m13042a(imageView, i).m13036a(list).m13026f(z).m13030c(z2).m13044a(i2).m13032c(i3).m13035b(i4).m13027e(z3).m13040a(hVar).m13039a(kVar);
            a.f27851k = this.f27791a;
            return a;
        }

        /* renamed from: a */
        public ImageViewerPopupView m13177a(ImageView imageView, int i, List<Object> list) {
            m13166a(PopupType.ImageViewer);
            ImageViewerPopupView a = new ImageViewerPopupView(this.f27792b).m13042a(imageView, i).m13036a(list).m13026f(false).m13030c(false).m13044a(-1).m13032c(-1).m13035b(-1).m13027e(false).m13040a((OnSrcViewUpdateListener) null);
            a.f27851k = this.f27791a;
            return a;
        }

        /* renamed from: a */
        public PrivatePhotoPopupView m13178a(ImageView imageView, int i, OnPrivateOptionListener fVar, PhotosInfoModel photosInfoModel) {
            m13166a(PopupType.ImageViewer);
            PrivatePhotoPopupView a = new PrivatePhotoPopupView(this.f27792b).m13018a(imageView, i).m13017a(photosInfoModel).m13000f(false).m13006c(false).m13011b(-1).m13005d(-1).m13008c(-1).m13001e(false).m13016a(fVar);
            a.f27851k = this.f27791a;
            return a;
        }

        /* renamed from: a */
        public BasePopupView m13169a(BasePopupView basePopupView) {
            if (basePopupView instanceof CenterPopupView) {
                m13166a(PopupType.Center);
            } else if (basePopupView instanceof BottomPopupView) {
                m13166a(PopupType.Bottom);
            } else if (basePopupView instanceof AttachPopupView) {
                m13166a(PopupType.AttachView);
            } else if (basePopupView instanceof ImageViewerPopupView) {
                m13166a(PopupType.ImageViewer);
            } else if (basePopupView instanceof PositionPopupView) {
                m13166a(PopupType.Position);
            }
            basePopupView.f27851k = this.f27791a;
            return basePopupView;
        }
    }
}
