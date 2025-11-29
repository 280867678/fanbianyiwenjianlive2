package com.bilibili.boxing_impl.ui;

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
import com.bilibili.boxing.utils.d;
import com.bilibili.boxing_impl.R;
import com.bilibili.boxing_impl.view.HackyViewPager;
import java.lang.ref.WeakReference;
import uk.co.senab.photoview.PhotoView;
import uk.co.senab.photoview.e;

/* compiled from: BoxingRawImageFragment.java */
/* loaded from: classes.dex */
public class c extends com.bilibili.boxing_impl.ui.a {
    private static final String u0 = "com.bilibili.boxing_impl.ui.BoxingRawImageFragment.image";
    private static final int v0 = 15;
    private static final long w0 = 1048576;
    private static final long x0 = 4194304;
    private PhotoView q0;
    private ProgressBar r0;
    private ImageMedia s0;
    private e t0;

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        ProgressBar progressBar;
        ProgressBar progressBar2 = this.r0;
        if (progressBar2 != null) {
            progressBar2.setVisibility(8);
        }
        BoxingViewActivity i = i();
        if (i != null && (progressBar = i.t0) != null) {
            progressBar.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BoxingViewActivity i() {
        FragmentActivity activity = getActivity();
        if (activity instanceof BoxingViewActivity) {
            return (BoxingViewActivity) activity;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.s0 = (ImageMedia) getArguments().getParcelable(u0);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_boxing_raw_image, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        e eVar = this.t0;
        if (eVar != null) {
            eVar.b();
            this.t0 = null;
            this.q0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.r0 = (ProgressBar) view.findViewById(R.id.loading);
        this.q0 = (PhotoView) view.findViewById(R.id.photo_view);
        this.t0 = new e(this.q0);
        this.t0.a(true);
        this.t0.b(true);
    }

    public static c a(@NonNull ImageMedia imageMedia) {
        c cVar = new c();
        Bundle bundle = new Bundle();
        bundle.putParcelable(u0, imageMedia);
        cVar.setArguments(bundle);
        return cVar;
    }

    @Override // com.bilibili.boxing_impl.ui.a
    void c(boolean z) {
        if (z) {
            Point a2 = a(this.s0.getSize());
            ((AbsBoxingViewActivity) getActivity()).a(this.q0, this.s0.getPath(), a2.x, a2.y, new a(this));
        }
    }

    private Point a(long j) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        if (j >= x0) {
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

    /* compiled from: BoxingRawImageFragment.java */
    /* loaded from: classes.dex */
    private static class a implements com.bilibili.boxing.f.a {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<c> f3421a;

        a(c cVar) {
            this.f3421a = new WeakReference<>(cVar);
        }

        @Override // com.bilibili.boxing.f.a
        public void a() {
            HackyViewPager hackyViewPager;
            if (this.f3421a.get() != null && this.f3421a.get().q0 != null) {
                this.f3421a.get().h();
                Drawable drawable = this.f3421a.get().q0.getDrawable();
                e eVar = this.f3421a.get().t0;
                if (eVar != null) {
                    if (drawable.getIntrinsicHeight() > (drawable.getIntrinsicWidth() << 2)) {
                        float min = Math.min(15, drawable.getIntrinsicHeight() / drawable.getIntrinsicWidth());
                        eVar.setMaximumScale(min);
                        eVar.a(min, true);
                    }
                    eVar.f();
                }
                BoxingViewActivity i = this.f3421a.get().i();
                if (i != null && (hackyViewPager = i.s0) != null) {
                    hackyViewPager.setVisibility(0);
                }
            }
        }

        @Override // com.bilibili.boxing.f.a
        public void a(Throwable th) {
            if (this.f3421a.get() != null) {
                d.a(th != null ? th.getMessage() : "load raw image error.");
                this.f3421a.get().h();
                this.f3421a.get().q0.setImageResource(R.drawable.ic_boxing_broken_image);
                if (this.f3421a.get().t0 != null) {
                    this.f3421a.get().t0.f();
                }
            }
        }
    }
}
