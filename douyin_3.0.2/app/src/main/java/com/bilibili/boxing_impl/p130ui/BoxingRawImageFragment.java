package com.bilibili.boxing_impl.p130ui;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.bilibili.boxing.AbsBoxingViewActivity;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.p124a.IBoxingCallback;
import com.bilibili.boxing.utils.BoxingLog;
import com.bilibili.boxing_impl.C1612R;
import java.lang.ref.WeakReference;
import uk.p334co.senab.photoview.PhotoView;
import uk.p334co.senab.photoview.View$OnTouchListenerC6619e;

/* renamed from: com.bilibili.boxing_impl.ui.c */
/* loaded from: classes.dex */
public class BoxingRawImageFragment extends BoxingBaseFragment {

    /* renamed from: a */
    private static final String f10652a = "com.bilibili.boxing_impl.ui.BoxingRawImageFragment.image";

    /* renamed from: b */
    private static final int f10653b = 15;

    /* renamed from: c */
    private static final long f10654c = 1048576;

    /* renamed from: d */
    private static final long f10655d = 4194304;

    /* renamed from: e */
    private PhotoView f10656e;

    /* renamed from: f */
    private ProgressBar f10657f;

    /* renamed from: g */
    private ImageMedia f10658g;

    /* renamed from: h */
    private View$OnTouchListenerC6619e f10659h;

    /* renamed from: a */
    public static BoxingRawImageFragment m27760a(@NonNull ImageMedia imageMedia) {
        BoxingRawImageFragment cVar = new BoxingRawImageFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(f10652a, imageMedia);
        cVar.setArguments(bundle);
        return cVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f10658g = (ImageMedia) getArguments().getParcelable(f10652a);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(C1612R.C1615layout.fragment_boxing_raw_image, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f10657f = (ProgressBar) view.findViewById(C1612R.C1614id.loading);
        this.f10656e = (PhotoView) view.findViewById(C1612R.C1614id.photo_view);
        this.f10659h = new View$OnTouchListenerC6619e(this.f10656e);
        this.f10659h.m47a(true);
        this.f10659h.m41b(true);
    }

    @Override // com.bilibili.boxing_impl.p130ui.BoxingBaseFragment
    /* renamed from: a */
    void mo27758a(boolean z) {
        if (z) {
            Point a = m27761a(this.f10658g.m27946c());
            ((AbsBoxingViewActivity) getActivity()).m28095a(this.f10656e, this.f10658g.m27944d(), a.x, a.y, new C1635a(this));
        }
    }

    /* renamed from: a */
    private Point m27761a(long j) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        if (j >= f10655d) {
            point.x >>= 2;
            point.y >>= 2;
        } else if (j >= 1048576) {
            point.x >>= 1;
            point.y >>= 1;
        } else if (j > 0) {
            point.x = 0;
            point.y = 0;
        }
        return point;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27762a() {
        ProgressBar progressBar = this.f10657f;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        BoxingViewActivity b = m27757b();
        if (b != null && b.f10616f != null) {
            b.f10616f.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public BoxingViewActivity m27757b() {
        FragmentActivity activity = getActivity();
        if (activity instanceof BoxingViewActivity) {
            return (BoxingViewActivity) activity;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        View$OnTouchListenerC6619e eVar = this.f10659h;
        if (eVar != null) {
            eVar.m46b();
            this.f10659h = null;
            this.f10656e = null;
        }
    }

    /* compiled from: BoxingRawImageFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.c$a */
    /* loaded from: classes.dex */
    private static class C1635a implements IBoxingCallback {

        /* renamed from: a */
        private WeakReference<BoxingRawImageFragment> f10660a;

        C1635a(BoxingRawImageFragment cVar) {
            this.f10660a = new WeakReference<>(cVar);
        }

        @Override // com.bilibili.boxing.p124a.IBoxingCallback
        /* renamed from: a */
        public void mo27753a() {
            if (this.f10660a.get() != null && this.f10660a.get().f10656e != null) {
                this.f10660a.get().m27762a();
                Drawable drawable = this.f10660a.get().f10656e.getDrawable();
                View$OnTouchListenerC6619e eVar = this.f10660a.get().f10659h;
                if (eVar != null) {
                    if (drawable.getIntrinsicHeight() > (drawable.getIntrinsicWidth() << 2)) {
                        float min = Math.min(15, drawable.getIntrinsicHeight() / drawable.getIntrinsicWidth());
                        eVar.setMaximumScale(min);
                        eVar.mo58a(min, true);
                    }
                    eVar.m31e();
                }
                BoxingViewActivity b = this.f10660a.get().m27757b();
                if (b != null && b.f10615e != null) {
                    b.f10615e.setVisibility(0);
                }
            }
        }

        @Override // com.bilibili.boxing.p124a.IBoxingCallback
        /* renamed from: a */
        public void mo27752a(Throwable th) {
            if (this.f10660a.get() != null) {
                BoxingLog.m27842a(th != null ? th.getMessage() : "load raw image error.");
                this.f10660a.get().m27762a();
                this.f10660a.get().f10656e.setImageResource(C1612R.C1613drawable.ic_boxing_broken_image);
                if (this.f10660a.get().f10659h != null) {
                    this.f10660a.get().f10659h.m31e();
                }
            }
        }
    }
}
