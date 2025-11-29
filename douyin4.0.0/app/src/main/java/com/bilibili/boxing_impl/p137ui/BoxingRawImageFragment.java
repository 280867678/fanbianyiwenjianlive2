package com.bilibili.boxing_impl.p137ui;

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
import com.bilibili.boxing.p131a.IBoxingCallback;
import com.bilibili.boxing.utils.BoxingLog;
import com.bilibili.boxing_impl.C1824R;
import java.lang.ref.WeakReference;
import uk.p361co.senab.photoview.PhotoView;
import uk.p361co.senab.photoview.View$OnTouchListenerC7687e;

/* renamed from: com.bilibili.boxing_impl.ui.c */
/* loaded from: classes.dex */
public class BoxingRawImageFragment extends BoxingBaseFragment {

    /* renamed from: a */
    private static final String f12170a = "com.bilibili.boxing_impl.ui.BoxingRawImageFragment.image";

    /* renamed from: b */
    private static final int f12171b = 15;

    /* renamed from: c */
    private static final long f12172c = 1048576;

    /* renamed from: d */
    private static final long f12173d = 4194304;

    /* renamed from: e */
    private PhotoView f12174e;

    /* renamed from: f */
    private ProgressBar f12175f;

    /* renamed from: g */
    private ImageMedia f12176g;

    /* renamed from: h */
    private View$OnTouchListenerC7687e f12177h;

    /* renamed from: a */
    public static BoxingRawImageFragment m31639a(@NonNull ImageMedia imageMedia) {
        BoxingRawImageFragment cVar = new BoxingRawImageFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(f12170a, imageMedia);
        cVar.setArguments(bundle);
        return cVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f12176g = (ImageMedia) getArguments().getParcelable(f12170a);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(C1824R.C1827layout.fragment_boxing_raw_image, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f12175f = (ProgressBar) view.findViewById(C1824R.C1826id.loading);
        this.f12174e = (PhotoView) view.findViewById(C1824R.C1826id.photo_view);
        this.f12177h = new View$OnTouchListenerC7687e(this.f12174e);
        this.f12177h.m47a(true);
        this.f12177h.m41b(true);
    }

    @Override // com.bilibili.boxing_impl.p137ui.BoxingBaseFragment
    /* renamed from: a */
    void mo31637a(boolean z) {
        if (z) {
            Point a = m31640a(this.f12176g.getSize());
            ((AbsBoxingViewActivity) getActivity()).m31945a(this.f12174e, this.f12176g.getPath(), a.x, a.y, new C1847a(this));
        }
    }

    /* renamed from: a */
    private Point m31640a(long j) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        if (j >= f12173d) {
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
    public void m31641a() {
        ProgressBar progressBar = this.f12175f;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        BoxingViewActivity b = m31636b();
        if (b != null && b.f12134f != null) {
            b.f12134f.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public BoxingViewActivity m31636b() {
        FragmentActivity activity = getActivity();
        if (activity instanceof BoxingViewActivity) {
            return (BoxingViewActivity) activity;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        View$OnTouchListenerC7687e eVar = this.f12177h;
        if (eVar != null) {
            eVar.m46b();
            this.f12177h = null;
            this.f12174e = null;
        }
    }

    /* compiled from: BoxingRawImageFragment.java */
    /* renamed from: com.bilibili.boxing_impl.ui.c$a */
    /* loaded from: classes.dex */
    private static class C1847a implements IBoxingCallback {

        /* renamed from: a */
        private WeakReference<BoxingRawImageFragment> f12178a;

        C1847a(BoxingRawImageFragment cVar) {
            this.f12178a = new WeakReference<>(cVar);
        }

        @Override // com.bilibili.boxing.p131a.IBoxingCallback
        /* renamed from: a */
        public void mo31632a() {
            if (this.f12178a.get() != null && this.f12178a.get().f12174e != null) {
                this.f12178a.get().m31641a();
                Drawable drawable = this.f12178a.get().f12174e.getDrawable();
                View$OnTouchListenerC7687e eVar = this.f12178a.get().f12177h;
                if (eVar != null) {
                    if (drawable.getIntrinsicHeight() > (drawable.getIntrinsicWidth() << 2)) {
                        float min = Math.min(15, drawable.getIntrinsicHeight() / drawable.getIntrinsicWidth());
                        eVar.setMaximumScale(min);
                        eVar.mo58a(min, true);
                    }
                    eVar.m31e();
                }
                BoxingViewActivity b = this.f12178a.get().m31636b();
                if (b != null && b.f12133e != null) {
                    b.f12133e.setVisibility(0);
                }
            }
        }

        @Override // com.bilibili.boxing.p131a.IBoxingCallback
        /* renamed from: a */
        public void mo31631a(Throwable th) {
            if (this.f12178a.get() != null) {
                BoxingLog.m31721a(th != null ? th.getMessage() : "load raw image error.");
                this.f12178a.get().m31641a();
                this.f12178a.get().f12174e.setImageResource(C1824R.C1825drawable.ic_boxing_broken_image);
                if (this.f12178a.get().f12177h != null) {
                    this.f12178a.get().f12177h.m31e();
                }
            }
        }
    }
}
